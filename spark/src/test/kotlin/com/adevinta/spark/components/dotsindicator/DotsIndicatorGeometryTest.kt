/*
 * Copyright (c) 2026 Adevinta
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package com.adevinta.spark.components.dotsindicator

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Unit tests of the geometry of the dots, without Compose, with every page visible. The dot size
 * is 8, so the active dot is 4 times wider at 32. The extra active width is 24, and the dots share
 * it by their progress toward the active state.
 */
class DotsIndicatorGeometryTest {

    private val pageCount = 5
    private val dotSize = 8f

    // The gap differs from the dot size, so that a layout that swaps them fails.
    private val gap = 4f
    private val activeColor = Color(0xFF4F4F4F)
    private val inactiveColor = activeColor.copy(alpha = 0.32f)
    private val halfwayColor = lerp(inactiveColor, activeColor, 0.5f)

    private data class Dot(val left: Float, val width: Float, val color: Color)

    /** Returns the dots of [forEachVisibleDot] in index order. Every page is visible, so no window applies. */
    private fun dots(position: Float, isRtl: Boolean = false, pageCount: Int = this.pageCount): List<Dot> {
        val result = mutableListOf<Dot>()
        forEachVisibleDot(
            pageCount = pageCount,
            maxVisibleDots = pageCount,
            position = position,
            dotSize = dotSize,
            gap = gap,
            activeColor = activeColor,
            inactiveColor = inactiveColor,
            isRtl = isRtl,
        ) { index, left, _, width, _, color ->
            assertEquals(result.size, index)
            result += Dot(left = left, width = width, color = color)
        }
        return result
    }

    // One step of an 8-bit colour channel, so that float rounding in the blend passes.
    private fun assertColor(expected: Color, actual: Color) {
        val tolerance = 1f / 255f
        assertEquals(expected.red, actual.red, tolerance)
        assertEquals(expected.green, actual.green, tolerance)
        assertEquals(expected.blue, actual.blue, tolerance)
        assertEquals(expected.alpha, actual.alpha, tolerance)
    }

    private fun assertLayout(dots: List<Dot>) {
        val totalWidth = dotsIndicatorWidth(pageCount = pageCount, dotSize = dotSize, gap = gap)
        assertEquals(0f, dots.first().left)
        assertEquals(totalWidth, dots.last().left + dots.last().width)
        dots.zipWithNext().forEach { (previous, next) ->
            assertEquals(gap, next.left - (previous.left + previous.width))
        }
    }

    @Test
    fun positionZero_firstDotIsActive() {
        val dots = dots(position = 0f)

        assertEquals(pageCount, dots.size)
        assertEquals(32f, dots[0].width)
        assertColor(activeColor, dots[0].color)
        dots.drop(1).forEach { dot ->
            assertEquals(8f, dot.width)
            assertColor(inactiveColor, dot.color)
        }
        assertLayout(dots)
    }

    @Test
    fun positionHalf_firstTwoDotsShareTheActiveWidth() {
        val dots = dots(position = 0.5f)

        assertEquals(20f, dots[0].width)
        assertEquals(20f, dots[1].width)
        assertColor(halfwayColor, dots[0].color)
        assertColor(halfwayColor, dots[1].color)
        dots.drop(2).forEach { dot ->
            assertEquals(8f, dot.width)
            assertColor(inactiveColor, dot.color)
        }
        assertLayout(dots)
    }

    @Test
    fun positionOne_secondDotIsActive() {
        val dots = dots(position = 1f)

        assertEquals(8f, dots[0].width)
        assertEquals(32f, dots[1].width)
        assertColor(activeColor, dots[1].color)
        assertColor(inactiveColor, dots[0].color)
        assertLayout(dots)
    }

    @Test
    fun totalWidthIsConstant() {
        // One active dot of 4 dot sizes and pageCount - 1 inactive dots, which makes pageCount + 3
        // dot sizes, plus the gaps.
        val expected = (pageCount + 3) * dotSize + (pageCount - 1) * gap
        assertEquals(expected, dotsIndicatorWidth(pageCount = pageCount, dotSize = dotSize, gap = gap))
        listOf(0f, 0.5f, 1f, 4.5f, -0.25f).forEach { position ->
            val dots = dots(position = position)
            assertEquals(expected, dots.sumOf { it.width.toDouble() }.toFloat() + (pageCount - 1) * gap)
        }
    }

    @Test
    fun rtlPositionZero_activeDotSitsAtTheRightEdge() {
        val totalWidth = dotsIndicatorWidth(pageCount = pageCount, dotSize = dotSize, gap = gap)
        val dots = dots(position = 0f, isRtl = true)

        assertEquals(32f, dots[0].width)
        assertColor(activeColor, dots[0].color)
        assertEquals(totalWidth, dots[0].left + dots[0].width)
        assertEquals(0f, dots[4].left)
        dots.zipWithNext().forEach { (previous, next) ->
            assertTrue(next.left < previous.left)
            assertEquals(gap, previous.left - (next.left + next.width))
        }
    }

    @Test
    fun positionQuarter_firstDotKeepsThreeQuartersOfTheExtraWidth() {
        val dots = dots(position = 0.25f)

        assertEquals(26f, dots[0].width, Tolerance)
        assertEquals(14f, dots[1].width, Tolerance)
        dots.drop(2).forEach { dot -> assertEquals(8f, dot.width) }
        assertLayout(dots)
    }

    @Test
    fun positionOutOfRange_wrapsAroundThePageCount() {
        assertEquals(dots(position = 0f), dots(position = 5f))
        assertEquals(dots(position = 0f), dots(position = -5f))
        assertEquals(dots(position = 2f), dots(position = 7f))
        assertEquals(dots(position = 4f), dots(position = -1f))
    }

    @Test
    fun positionBetweenLastAndFirstPage_lastAndFirstDotsShareTheActiveWidth() {
        listOf(4.5f, -0.5f).forEach { position ->
            val dots = dots(position = position)

            assertEquals(20f, dots[0].width, Tolerance, "dot 0 at $position")
            assertEquals(20f, dots[4].width, Tolerance, "dot 4 at $position")
            dots.subList(1, 4).forEach { dot -> assertEquals(8f, dot.width, "inner dot at $position") }
            assertLayout(dots)
        }
    }

    @Test
    fun positionPastLastPage_firstDotGrowsTowardTheActiveWidth() {
        // Position 4.7 is 0.7 of the way from page 4 to page 0. Dot 0 has progress 0.7
        // (8 + 0.7 * 24) and dot 4 has progress 0.3 (8 + 0.3 * 24).
        listOf(4.7f, -0.3f).forEach { position ->
            val dots = dots(position = position)

            assertEquals(24.8f, dots[0].width, Tolerance, "dot 0 at $position")
            assertEquals(15.2f, dots[4].width, Tolerance, "dot 4 at $position")
        }
        assertEquals(0.7f, dotsIndicatorDotProgress(position = 4.7f, index = 0, pageCount = pageCount), Tolerance)
        assertEquals(0.7f, dotsIndicatorDotProgress(position = -0.3f, index = 0, pageCount = pageCount), Tolerance)
        assertEquals(0.3f, dotsIndicatorDotProgress(position = -0.3f, index = 4, pageCount = pageCount), Tolerance)
    }

    @Test
    fun positionNotFinite_drawsLikePositionZero() {
        val expected = dots(position = 0f)

        assertEquals(expected, dots(position = Float.NaN))
        assertEquals(expected, dots(position = Float.POSITIVE_INFINITY))
        assertEquals(expected, dots(position = Float.NEGATIVE_INFINITY))
    }

    @Test
    fun singlePage_fractionalPositionKeepsTheActiveWidth() {
        val dots = dots(position = 0.5f, pageCount = 1)

        assertEquals(1, dots.size)
        assertEquals(32f, dots[0].width)
        assertColor(activeColor, dots[0].color)
    }

    @Test
    fun noPage_drawsNothing() {
        assertEquals(emptyList(), dots(position = 0f, pageCount = 0))
        assertEquals(0f, dotsIndicatorWidth(pageCount = 0, dotSize = dotSize, gap = gap))
    }

    private companion object {
        /** The tolerance for widths that interpolate with a float. */
        const val Tolerance = 0.001f
    }
}
