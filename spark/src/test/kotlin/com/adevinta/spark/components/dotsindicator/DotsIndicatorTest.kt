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

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.height
import androidx.compose.ui.unit.width
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.shadows.ShadowPixelCopy

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(
    instrumentedPackages = [
        "androidx.loader.content",
    ],
    shadows = [ShadowPixelCopy::class],
    sdk = [36],
    qualifiers = "xhdpi",
)
class DotsIndicatorTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private var size by mutableStateOf(DotsIndicatorSize.Medium)
    private var selectedPage by mutableIntStateOf(0)

    private val colors = ReferenceColors()

    @Test
    fun indicator_and_dots_have_the_size_of_each_size() {
        setIndicator()

        DotsIndicatorSize.entries.forEach { dotsSize ->
            size = dotsSize
            composeTestRule.waitForIdle()

            val dot = dotsSize.dotSize
            val bounds = composeTestRule.onNodeWithTag(IndicatorTag).getBoundsInRoot()
            assertEquals("$dotsSize width", expectedWidth(dotsSize), bounds.width.value, Delta)
            assertEquals("$dotsSize height", dot.value, bounds.height.value, Delta)

            val pixels = composeTestRule.capture()
            val dotPx = dot.toPx()
            val dots = pixels.dots(colors)
            assertEquals("$dotsSize dot count", PageCount, dots.size)
            assertEquals("$dotsSize active dot", Run(Kind.Active, 0, 4 * dotPx), dots.first())
            dots.drop(1).forEach { run ->
                assertEquals("$dotsSize inactive dot kind", Kind.Inactive, run.kind)
                assertEquals("$dotsSize inactive dot width", dotPx, run.length)
            }
            assertEquals(
                "$dotsSize active dot height",
                listOf(Run(Kind.Active, 0, dotPx)),
                pixels.column(dots.first().centre, colors),
            )
            assertEquals(
                "$dotsSize inactive dot height",
                listOf(Run(Kind.Inactive, 0, dotPx)),
                pixels.column(dots[1].centre, colors),
            )
        }
    }

    @Test
    fun selected_dot_reaches_the_active_width_when_the_animation_ends() {
        setIndicator()
        composeTestRule.mainClock.autoAdvance = false
        val dotPx = size.dotSize.toPx()

        selectedPage = 2
        composeTestRule.waitForIdle()
        // The first frame recomposes with the new page. The second frame starts the animation.
        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule.mainClock.advanceTimeByFrame()

        composeTestRule.mainClock.advanceTimeBy(125)
        composeTestRule.waitForIdle()
        val midway = dots()
        assertTrue("dot 0 has started to shrink midway", midway[0].length < 4 * dotPx)
        assertTrue("dot 2 has not reached the active width midway", midway[2].length < 4 * dotPx)

        composeTestRule.mainClock.advanceTimeBy(125)
        composeTestRule.waitForIdle()
        assertOnlyDotIsActive(index = 2)
    }

    @Test
    fun interrupted_animation_settles_on_the_new_page() {
        setIndicator()
        composeTestRule.mainClock.autoAdvance = false
        val dotPx = size.dotSize.toPx()
        val width = composeTestRule.onNodeWithTag(IndicatorTag).getBoundsInRoot().width

        selectedPage = 4
        composeTestRule.waitForIdle()
        // The first frame recomposes with the new page. The second frame starts the animation.
        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule.mainClock.advanceTimeByFrame()

        composeTestRule.mainClock.advanceTimeBy(125)
        composeTestRule.waitForIdle()
        val midway = dots()
        assertTrue("dot 0 has started to shrink midway", midway[0].length < 4 * dotPx)

        selectedPage = 1
        composeTestRule.mainClock.autoAdvance = true
        composeTestRule.waitForIdle()

        val bounds = composeTestRule.onNodeWithTag(IndicatorTag).getBoundsInRoot()
        assertEquals("total width", width.value, bounds.width.value, Delta)
        assertOnlyDotIsActive(index = 1)
    }

    @Test
    fun indicator_is_hidden_from_accessibility() {
        selectedPage = 2
        setIndicator()

        composeTestRule.assertIndicatorIsHiddenFromAccessibility()
    }

    @Test
    fun disabled_indicator_is_hidden_from_accessibility() {
        setIndicator(enabled = false)

        composeTestRule.assertIndicatorIsHiddenFromAccessibility()
    }

    @Test
    fun selected_page_above_the_page_count_wraps_to_its_dot() {
        selectedPage = 7
        setIndicator()

        assertOnlyDotIsActive(index = 2)
    }

    @Test
    fun negative_selected_page_wraps_to_the_last_dot() {
        selectedPage = -1
        setIndicator()

        assertOnlyDotIsActive(index = PageCount - 1)
    }

    @Test
    fun no_page_draws_nothing_for_any_selected_page() {
        selectedPage = 3
        setIndicator(pageCount = 0)

        val bounds = composeTestRule.onNodeWithTag(IndicatorTag).getBoundsInRoot()
        assertEquals("total width", 0f, bounds.width.value, Delta)
    }

    @Test
    fun position_half_gives_the_selected_dot_and_its_neighbour_the_same_width() {
        setPosition { 0.5f }
        val dotPx = size.dotSize.toPx()
        // Each of the two dots keeps half of the extra active width: 16 + 48 / 2 = 40 px.
        val halfWidth = dotPx + (4 * dotPx - dotPx) / 2

        assertEquals(listOf(halfWidth, halfWidth, dotPx, dotPx, dotPx), dotWidths())
    }

    @Test
    fun positions_on_both_sides_of_page_zero_draw_the_same_dots() {
        var position by mutableStateOf(PageCount - 0.5f)
        setPosition { position }
        val beforeLastPage = dotWidths()

        position = -0.5f
        composeTestRule.waitForIdle()

        assertEquals(beforeLastPage, dotWidths())
        val dotPx = size.dotSize.toPx()
        val halfWidth = dotPx + (4 * dotPx - dotPx) / 2
        assertEquals(listOf(halfWidth, dotPx, dotPx, dotPx, halfWidth), beforeLastPage)
    }

    @Test
    fun position_past_the_last_page_widens_the_first_dot() {
        setPosition { PageCount - 0.75f }
        val dotPx = size.dotSize.toPx()
        val extraWidth = 4 * dotPx - dotPx

        // Dot 0 has progress 0.25 (16 + 12 = 28 px) and dot 4 has progress 0.75 (16 + 36 = 52 px).
        assertEquals(
            listOf(dotPx + extraWidth / 4, dotPx, dotPx, dotPx, dotPx + 3 * extraWidth / 4),
            dotWidths(),
        )
    }

    @Test
    fun position_nan_draws_like_position_zero() {
        var position by mutableStateOf(0f)
        setPosition { position }
        val atZero = dotWidths()

        position = Float.NaN
        composeTestRule.waitForIdle()

        assertEquals(atZero, dotWidths())
        assertOnlyDotIsActive(index = 0)
    }

    @Test
    fun position_overload_is_hidden_from_accessibility() {
        setPosition { 2.5f }

        composeTestRule.assertIndicatorIsHiddenFromAccessibility()
    }

    @Test
    fun no_page_draws_nothing_for_any_position() {
        setPosition(pageCount = 0) { 0.5f }

        val bounds = composeTestRule.onNodeWithTag(IndicatorTag).getBoundsInRoot()
        assertEquals("total width", 0f, bounds.width.value, Delta)
    }

    private fun dots(): List<Run> = composeTestRule.capture().dots(colors)

    /** Returns the width in pixels of each dot, from left to right. */
    private fun dotWidths(): List<Int> = dots().map { it.length }

    private fun assertOnlyDotIsActive(index: Int) {
        val dotPx = size.dotSize.toPx()
        val dots = dots()
        assertEquals("dot count", PageCount, dots.size)
        dots.forEachIndexed { i, run ->
            if (i == index) {
                assertEquals("dot $i kind", Kind.Active, run.kind)
                assertEquals("dot $i width", 4 * dotPx, run.length)
            } else {
                assertEquals("dot $i kind", Kind.Inactive, run.kind)
                assertEquals("dot $i width", dotPx, run.length)
            }
        }
    }

    private fun setIndicator(enabled: Boolean = true, pageCount: Int = PageCount) {
        composeTestRule.setContent {
            DotsIndicatorTestContent(colors) {
                DotsIndicator.Default(
                    pageCount = pageCount,
                    selectedPage = selectedPage,
                    modifier = Modifier.testTag(IndicatorTag),
                    size = size,
                    enabled = enabled,
                )
            }
        }
    }

    private fun setPosition(pageCount: Int = PageCount, position: () -> Float) {
        composeTestRule.setContent {
            DotsIndicatorTestContent(colors) {
                DotsIndicator.Default(
                    pageCount = pageCount,
                    position = position,
                    modifier = Modifier.testTag(IndicatorTag),
                    size = size,
                )
            }
        }
    }

    /**
     * Returns the width in dp from the spec: the inactive dots, one active dot of 4 dot sizes, and
     * a gap between two dots.
     */
    private fun expectedWidth(dotsSize: DotsIndicatorSize): Float =
        (PageCount - 1 + 4) * dotsSize.dotSize.value + (PageCount - 1) * dotsSize.gap.value

    private fun Dp.toPx(): Int = composeTestRule.toPx(this)

    private companion object {
        const val PageCount = 5
    }
}
