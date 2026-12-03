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

import com.adevinta.spark.components.dotsindicator.DotsIndicatorTokens.DefaultMaxVisibleDots
import com.adevinta.spark.components.dotsindicator.DotsIndicatorTokens.EdgeDotScale
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class DotsIndicatorWindowTest {

    private val pageCount = 20
    private val maxVisibleDots = DefaultMaxVisibleDots
    private val epsilon = 0.001f
    private val tolerance = 0.01f

    private fun start(position: Float, pageCount: Int = this.pageCount): Float =
        dotsIndicatorWindowStart(position = position, pageCount = pageCount, maxVisibleDots = maxVisibleDots)

    private fun scales(position: Float, pageCount: Int = this.pageCount): List<Float> = List(pageCount) { index ->
        dotsIndicatorDotScale(
            index = index,
            position = position,
            pageCount = pageCount,
            maxVisibleDots = maxVisibleDots,
        )
    }

    private fun assertScales(expected: List<Float>, actual: List<Float>) {
        assertEquals(expected.size, actual.size)
        expected.zip(actual).forEachIndexed { index, (expectedScale, actualScale) ->
            assertEquals(expectedScale, actualScale, tolerance, "scale of dot $index")
        }
    }

    private fun expectedScales(vararg visible: Pair<Int, Float>): List<Float> =
        List(pageCount) { index -> visible.firstOrNull { it.first == index }?.second ?: 0f }

    @Test
    fun windowStart_isContinuousAcrossEveryPageChange() {
        // The wrap segment centre, pageCount - 0.5, is the only discontinuity of the start. It is
        // not a page change, and the scale fades every dot to 0 there.
        for (page in 0 until pageCount) {
            val before = start((page - epsilon).mod(pageCount.toFloat()))
            val after = start(page + epsilon)
            assertEquals(before, after, 2 * epsilon + tolerance, "start around page $page")
        }
    }

    @Test
    fun dotScale_isContinuousAcrossEveryPageChange() {
        for (page in 0 until pageCount) {
            assertScales(
                expected = scales((page - epsilon).mod(pageCount.toFloat())),
                actual = scales(page + epsilon),
            )
        }
    }

    @Test
    fun windowStart_startMiddleAndEnd() {
        assertEquals(0f, start(0f))
        assertEquals(0f, start(1f))
        assertEquals(0f, start(2f))
        assertEquals(1f, start(3f))
        assertEquals(8f, start(10f))
        assertEquals(8.5f, start(10.5f))
        assertEquals(15f, start(17f))
        assertEquals(15f, start(18f))
        assertEquals(15f, start(19f))
    }

    @Test
    fun dotScale_firstPage_shrinksOnlyTheEndOuterDot() {
        assertScales(
            expected = expectedScales(0 to 1f, 1 to 1f, 2 to 1f, 3 to 1f, 4 to EdgeDotScale),
            actual = scales(0f),
        )
    }

    @Test
    fun dotScale_middlePage_shrinksBothOuterDotsWithActiveDotInCentreSlot() {
        assertEquals(2f, 10 - start(10f))
        assertScales(
            expected = expectedScales(8 to EdgeDotScale, 9 to 1f, 10 to 1f, 11 to 1f, 12 to EdgeDotScale),
            actual = scales(10f),
        )
    }

    @Test
    fun dotScale_lastPage_shrinksOnlyTheStartOuterDot() {
        assertScales(
            expected = expectedScales(15 to EdgeDotScale, 16 to 1f, 17 to 1f, 18 to 1f, 19 to 1f),
            actual = scales(19f),
        )
    }

    @Test
    fun dotScale_halfwaySlide_entersAndLeavesInProportion() {
        assertScales(
            expected = expectedScales(8 to 0.25f, 9 to 0.75f, 10 to 1f, 11 to 1f, 12 to 0.75f, 13 to 0.25f),
            actual = scales(10.5f),
        )
    }

    @Test
    fun dotScale_pageCountEqualToMaxVisibleDots_shrinksNoDot() {
        for (position in listOf(0f, 2f, 4f, 4.5f)) {
            assertEquals(0f, start(position, pageCount = 5))
            assertScales(expected = List(5) { 1f }, actual = scales(position, pageCount = 5))
        }
    }

    @Test
    fun requireValidMaxVisibleDots_rejectsLessThanThreeAndEven() {
        assertFailsWith<IllegalArgumentException> { requireValidMaxVisibleDots(2) }
        assertFailsWith<IllegalArgumentException> { requireValidMaxVisibleDots(4) }
        requireValidMaxVisibleDots(3)
        requireValidMaxVisibleDots(5)
        requireValidMaxVisibleDots(7)
    }

    @Test
    fun wrapSegment_firstHalf_fadesTheEndWindowOut() {
        assertEquals(15f, start(19.25f))
        assertScales(
            expected = expectedScales(15 to 0.25f, 16 to 0.5f, 17 to 0.5f, 18 to 0.5f, 19 to 0.5f),
            actual = scales(19.25f),
        )
    }

    @Test
    fun wrapSegment_middle_hidesEveryDot() {
        assertScales(expected = List(pageCount) { 0f }, actual = scales(19.5f))
    }

    @Test
    fun wrapSegment_secondHalf_fadesTheStartWindowIn() {
        assertEquals(0f, start(19.75f))
        assertScales(
            expected = expectedScales(0 to 0.5f, 1 to 0.5f, 2 to 0.5f, 3 to 0.5f, 4 to 0.25f),
            actual = scales(19.75f),
        )
    }
}
