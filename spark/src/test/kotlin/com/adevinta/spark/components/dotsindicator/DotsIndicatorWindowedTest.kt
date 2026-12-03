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

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PixelMap
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.width
import com.adevinta.spark.PreviewTheme
import com.adevinta.spark.tokens.dim2
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.shadows.ShadowPixelCopy
import kotlin.math.roundToInt
import kotlin.test.assertFailsWith
import kotlin.time.Duration.Companion.seconds

/**
 * Compose tests of the window that [DotsIndicator] draws when the page count is larger than
 * `maxVisibleDots`. The expected sizes come from the ticket: an inner dot is `dotSize` wide and
 * high, the active dot is 4 `dotSize` wide, and an outer dot of the window that hides pages is
 * half the `dotSize`. The density is `xhdpi`, so the 2 dp edge dot of Small is 4 px.
 */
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
class DotsIndicatorWindowedTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private var size by mutableStateOf(DotsIndicatorSize.Medium)
    private var selectedPage by mutableIntStateOf(0)

    private var activeColor = Color.Unspecified
    private var inactiveColor = Color.Unspecified

    @Test
    fun twenty_pages_with_five_visible_dots_draw_five_dots() {
        selectedPage = 10
        setIndicator()

        val dot = size.dotSize
        // The width of 5 dots: 4 inactive dots, one active dot of 4 dot sizes, and 4 gaps.
        val expectedWidth = 8 * dot.value + 4 * size.gap.value
        val bounds = composeTestRule.onNodeWithTag(IndicatorTag).getBoundsInRoot()
        assertEquals("total width", expectedWidth, bounds.width.value, Delta)
        assertEquals("dot count", 5, dots().size)
    }

    @Test
    fun first_page_shrinks_only_the_right_outer_dot() {
        selectedPage = 0
        setIndicator()
        val dot = size.dotSize.toPx()

        assertEquals("widths", listOf(4 * dot, dot, dot, dot, dot / 2), dotWidths())
        assertEquals("heights", listOf(dot, dot, dot, dot, dot / 2), dotHeights())
        assertEquals("active dot", Kind.Active, dots().first().kind)
    }

    @Test
    fun first_page_in_rtl_draws_the_active_dot_on_the_right_and_shrinks_the_left_outer_dot() {
        selectedPage = 0
        setIndicator(layoutDirection = LayoutDirection.Rtl)
        val dot = size.dotSize.toPx()

        assertEquals("widths", listOf(dot / 2, dot, dot, dot, 4 * dot), dotWidths())
        assertEquals("heights", listOf(dot / 2, dot, dot, dot, dot), dotHeights())
        assertEquals("active dot", Kind.Active, dots().last().kind)
    }

    @Test
    fun middle_page_shrinks_both_outer_dots_and_centres_the_active_dot() {
        selectedPage = 10
        setIndicator()
        val dot = size.dotSize.toPx()

        assertEquals("widths", listOf(dot / 2, dot, 4 * dot, dot, dot / 2), dotWidths())
        assertEquals("heights", listOf(dot / 2, dot, dot, dot, dot / 2), dotHeights())
        val pixels = capture()
        val active = pixels.centreRow().filter { it.kind != Kind.Background }[2]
        assertEquals("active dot kind", Kind.Active, active.kind)
        assertEquals("active dot in the centre slot", pixels.width / 2, active.centre)
    }

    @Test
    fun last_page_shrinks_only_the_left_outer_dot() {
        selectedPage = 19
        setIndicator()
        val dot = size.dotSize.toPx()

        assertEquals("widths", listOf(dot / 2, dot, dot, dot, 4 * dot), dotWidths())
        assertEquals("heights", listOf(dot / 2, dot, dot, dot, dot), dotHeights())
        assertEquals("active dot", Kind.Active, dots().last().kind)
    }

    @Test
    fun edge_dot_is_half_the_inner_dot_for_every_size() {
        selectedPage = 0
        setIndicator()

        // Large, Medium and Small give an edge dot of 8, 4 and 2 dp.
        listOf(
            DotsIndicatorSize.Large to 8.dp,
            DotsIndicatorSize.Medium to 4.dp,
            DotsIndicatorSize.Small to 2.dp,
        ).forEach { (dotsSize, edge) ->
            size = dotsSize
            composeTestRule.waitForIdle()

            val inner = dotsSize.dotSize.toPx()
            val edgePx = edge.toPx()
            assertEquals("$dotsSize inner width", inner, dotWidths()[1])
            assertEquals("$dotsSize inner height", inner, dotHeights()[1])
            assertEquals("$dotsSize edge width", edgePx, dotWidths().last())
            assertEquals("$dotsSize edge height", edgePx, dotHeights().last())
        }
    }

    @Test
    fun five_pages_with_five_visible_dots_shrink_no_dot() {
        selectedPage = 0
        setIndicator(pageCount = 5)
        val dot = size.dotSize.toPx()

        assertEquals("widths", listOf(4 * dot, dot, dot, dot, dot), dotWidths())
        assertEquals("heights", listOf(dot, dot, dot, dot, dot), dotHeights())
    }

    @Test
    fun max_visible_dots_2_throws_for_selected_page() {
        assertThrowsForMaxVisibleDots { DotsIndicator.Default(pageCount = 20, selectedPage = 0, maxVisibleDots = 2) }
    }

    @Test
    fun max_visible_dots_4_throws_for_selected_page() {
        assertThrowsForMaxVisibleDots { DotsIndicator.Default(pageCount = 20, selectedPage = 0, maxVisibleDots = 4) }
    }

    @Test
    fun max_visible_dots_2_throws_for_position() {
        assertThrowsForMaxVisibleDots { DotsIndicator.Default(pageCount = 20, position = { 0f }, maxVisibleDots = 2) }
    }

    @Test
    fun max_visible_dots_4_throws_for_position() {
        assertThrowsForMaxVisibleDots { DotsIndicator.Default(pageCount = 20, position = { 0f }, maxVisibleDots = 4) }
    }

    @Test
    fun max_visible_dots_2_throws_for_auto() {
        assertThrowsForMaxVisibleDots { AutoIndicator(maxVisibleDots = 2) }
    }

    @Test
    fun max_visible_dots_4_throws_for_auto() {
        assertThrowsForMaxVisibleDots { AutoIndicator(maxVisibleDots = 4) }
    }

    @Test
    fun windowed_indicator_is_hidden_from_accessibility() {
        selectedPage = 10
        setIndicator()

        val indicator = composeTestRule.onNodeWithTag(IndicatorTag, useUnmergedTree = true)
        indicator.assert(SemanticsMatcher.keyIsDefined(SemanticsProperties.HideFromAccessibility))
        assertEquals("indicator children", 0, indicator.fetchSemanticsNode().children.size)
        composeTestRule
            .onAllNodes(
                SemanticsMatcher.keyIsDefined(SemanticsProperties.StateDescription) or
                    SemanticsMatcher.keyIsDefined(SemanticsProperties.ContentDescription) or
                    SemanticsMatcher.keyIsDefined(SemanticsProperties.Disabled),
                useUnmergedTree = true,
            )
            .assertCountEquals(0)
    }

    @Test
    fun wrap_from_the_last_page_ends_on_the_start_window_without_sliding_back() {
        selectedPage = 19
        setIndicator()
        composeTestRule.mainClock.autoAdvance = false
        val dot = size.dotSize.toPx()

        selectedPage = 0
        composeTestRule.waitForIdle()
        // The first frame recomposes with the new page. The second frame starts the animation.
        composeTestRule.mainClock.advanceTimeByFrame()
        composeTestRule.mainClock.advanceTimeByFrame()

        // A slide back across the row draws the widest dot in the middle third. The end window has
        // it in the right slot and the start window in the left slot.
        var elapsed = 0L
        while (elapsed < 250) {
            composeTestRule.mainClock.advanceTimeByFrame()
            elapsed += FrameMillis
            composeTestRule.waitForIdle()
            val pixels = capture()
            val widest = pixels.centreRow().filter { it.kind != Kind.Background }.maxByOrNull { it.length }
            if (widest != null && widest.length >= MinMeasurableRun) {
                val third = pixels.width / 3
                assertTrue(
                    "widest dot at x ${widest.centre} after $elapsed ms is in the middle third",
                    widest.centre < third || widest.centre > pixels.width - third,
                )
            }
        }

        assertEquals("widths", listOf(4 * dot, dot, dot, dot, dot / 2), dotWidths())
        assertEquals("active dot", Kind.Active, dots().first().kind)
    }

    @Test
    fun position_overload_follows_a_fractional_position() {
        setPosition { 10.5f }
        val dot = size.dotSize.toPx()

        // At 10.5 the window starts at 8.5. Dots 10 and 11 share the active width, 2.5 dot sizes
        // each. The dots that leave and enter the window are at a quarter of the dot size, and
        // their neighbours are halfway between the edge scale and the full size.
        val quarter = dot / 4
        val threeQuarters = 3 * dot / 4
        val shared = (2.5f * dot).roundToInt()
        assertEquals("widths", listOf(quarter, threeQuarters, shared, shared, threeQuarters, quarter), dotWidths())
        assertEquals("heights", listOf(quarter, threeQuarters, dot, dot, threeQuarters, quarter), dotHeights())
    }

    @Test
    fun sliding_window_draws_no_pixel_outside_the_indicator_bounds() {
        var position by mutableFloatStateOf(10.5f)
        composeTestRule.setContent {
            PreviewTheme {
                val intentColor = DotsIndicatorIntent.Support.color()
                activeColor = intentColor.compositeOver(Background)
                inactiveColor = intentColor.dim2.compositeOver(Background)
                Box(
                    modifier = Modifier
                        .testTag(ContainerTag)
                        .background(Background)
                        .padding(ContainerPadding),
                ) {
                    DotsIndicator.Default(
                        pageCount = WindowedPageCount,
                        position = { position },
                        modifier = Modifier.testTag(IndicatorTag),
                        size = size,
                    )
                }
            }
        }
        val padding = ContainerPadding.toPx()

        listOf(10.5f, 0.5f, 1.5f, 17.5f, 18.5f).forEach { value ->
            position = value
            composeTestRule.waitForIdle()
            val indicator = composeTestRule.onNodeWithTag(IndicatorTag).captureToImage()
            val container = composeTestRule.onNodeWithTag(ContainerTag).captureToImage().toPixelMap()
            val inside = padding until padding + indicator.width
            val insideRows = padding until padding + indicator.height
            for (x in 0 until container.width) {
                for (y in 0 until container.height) {
                    if (x in inside && y in insideRows) continue
                    assertEquals(
                        "pixel ($x, $y) outside the bounds at position $value",
                        Kind.Background,
                        classify(container[x, y]),
                    )
                }
            }
        }
    }

    private fun assertThrowsForMaxVisibleDots(content: @Composable () -> Unit) {
        composeTestRule.mainClock.autoAdvance = false
        assertFailsWith<IllegalArgumentException> {
            composeTestRule.setContent { PreviewTheme { content() } }
            composeTestRule.waitForIdle()
        }
    }

    @Composable
    private fun AutoIndicator(maxVisibleDots: Int) {
        DotsIndicator.Auto(
            pageCount = WindowedPageCount,
            selectedPage = 0,
            interval = 1.seconds,
            onPageChange = {},
            maxVisibleDots = maxVisibleDots,
        )
    }

    private fun dots(): List<Run> = capture().centreRow().filter { it.kind != Kind.Background }

    /** Returns the width in pixels of each dot, from left to right. */
    private fun dotWidths(): List<Int> = dots().map { it.length }

    /** Returns the height in pixels of each dot, measured in its centre column, from left to right. */
    private fun dotHeights(): List<Int> {
        val pixels = capture()
        return pixels.centreRow()
            .filter { it.kind != Kind.Background }
            .map { run -> pixels.column(run.centre).filter { it.kind != Kind.Background }.sumOf { it.length } }
    }

    private fun setIndicator(
        pageCount: Int = WindowedPageCount,
        layoutDirection: LayoutDirection = LayoutDirection.Ltr,
    ) {
        composeTestRule.setContent {
            PreviewTheme {
                val intentColor = DotsIndicatorIntent.Support.color()
                activeColor = intentColor.compositeOver(Background)
                inactiveColor = intentColor.dim2.compositeOver(Background)
                CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                    Box(modifier = Modifier.background(Background)) {
                        DotsIndicator.Default(
                            pageCount = pageCount,
                            selectedPage = selectedPage,
                            modifier = Modifier.testTag(IndicatorTag),
                            size = size,
                        )
                    }
                }
            }
        }
    }

    private fun setPosition(position: () -> Float) {
        composeTestRule.setContent {
            PreviewTheme {
                val intentColor = DotsIndicatorIntent.Support.color()
                activeColor = intentColor.compositeOver(Background)
                inactiveColor = intentColor.dim2.compositeOver(Background)
                Box(modifier = Modifier.background(Background)) {
                    DotsIndicator.Default(
                        pageCount = WindowedPageCount,
                        position = position,
                        modifier = Modifier.testTag(IndicatorTag),
                        size = size,
                    )
                }
            }
        }
    }

    private fun capture(): PixelMap = composeTestRule.onNodeWithTag(IndicatorTag).captureToImage().toPixelMap()

    private fun Dp.toPx(): Int = with(composeTestRule.density) { roundToPx() }

    /** Groups the pixels of the centre row into runs of the same kind, from left to right. */
    private fun PixelMap.centreRow(): List<Run> = runs(count = width) { x -> this[x, height / 2] }

    /** Groups the pixels of column [x] into runs of the same kind, from top to bottom. */
    private fun PixelMap.column(x: Int): List<Run> = runs(count = height) { y -> this[x, y] }

    private inline fun runs(count: Int, pixel: (Int) -> Color): List<Run> {
        val runs = mutableListOf<Run>()
        for (i in 0 until count) {
            val kind = classify(pixel(i))
            val last = runs.lastOrNull()
            if (last != null && last.kind == kind) {
                runs[runs.lastIndex] = last.copy(length = last.length + 1)
            } else {
                runs += Run(kind = kind, start = i, length = 1)
            }
        }
        return runs
    }

    /** Returns the kind whose reference colour is the nearest to [color]. */
    private fun classify(color: Color): Kind = mapOf(
        Kind.Background to Background,
        Kind.Active to activeColor,
        Kind.Inactive to inactiveColor,
    ).minBy { (_, reference) -> distance(reference, color) }.key

    private fun distance(a: Color, b: Color): Float {
        val red = a.red - b.red
        val green = a.green - b.green
        val blue = a.blue - b.blue
        return red * red + green * green + blue * blue
    }

    private enum class Kind { Background, Active, Inactive }

    private data class Run(val kind: Kind, val start: Int, val length: Int) {
        val centre: Int get() = start + length / 2
    }

    private companion object {
        const val WindowedPageCount = 20
        const val IndicatorTag = "DotsIndicator"
        const val ContainerTag = "Container"
        const val Delta = 0.5f
        const val FrameMillis = 16L

        /** A run shorter than this is too small to tell which dot it is. */
        const val MinMeasurableRun = 3
        val ContainerPadding = 8.dp
        val Background = Color.White
    }
}
