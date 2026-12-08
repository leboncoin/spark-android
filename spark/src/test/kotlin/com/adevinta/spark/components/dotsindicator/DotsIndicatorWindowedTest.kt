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

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.TestMonotonicFrameClock
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.width
import com.adevinta.spark.PreviewTheme
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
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
 * `maxVisibleDots`. Most tests use 20 pages and the default of 5 visible dots. The expected sizes
 * follow the design: an inner dot is `dotSize` wide and high, the active dot is 4 `dotSize` wide,
 * and an outer dot of the window that hides pages is half the `dotSize`. The density is `xhdpi`,
 * so the 2 dp edge dot of Small is 4 px, which is long enough to measure.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(shadows = [ShadowPixelCopy::class], sdk = [36], qualifiers = "xhdpi")
class DotsIndicatorWindowedTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private var size by mutableStateOf(DotsIndicatorSize.Medium)
    private var selectedPage by mutableIntStateOf(0)

    private val colors = ReferenceColors()

    @Test
    fun twenty_pages_with_five_visible_dots_draw_five_dots() {
        selectedPage = 10
        setIndicator()

        val dot = size.dotSize
        // The width of 5 dots: 4 inactive dots, one active dot of 4 dot sizes, and 4 gaps.
        val expectedWidth = 8 * dot.value + 4 * size.gap.value
        val bounds = composeTestRule.onNodeWithTag(IndicatorTag).getBoundsInRoot()
        assertEquals("total width", expectedWidth, bounds.width.value, Delta)
        assertEquals("dot count", 5, composeTestRule.dots(colors).size)
    }

    @Test
    fun first_page_shrinks_only_the_right_outer_dot() {
        selectedPage = 0
        setIndicator()
        val dot = size.dotSize.toPx()

        assertEquals("widths", listOf(4 * dot, dot, dot, dot, dot / 2), composeTestRule.dotWidths(colors))
        assertEquals("heights", listOf(dot, dot, dot, dot, dot / 2), dotHeights())
        assertEquals("active dot", Kind.Active, composeTestRule.dots(colors).first().kind)
    }

    @Test
    fun first_page_in_rtl_draws_the_active_dot_on_the_right_and_shrinks_the_left_outer_dot() {
        selectedPage = 0
        setIndicator(layoutDirection = LayoutDirection.Rtl)
        val dot = size.dotSize.toPx()

        assertEquals("widths", listOf(dot / 2, dot, dot, dot, 4 * dot), composeTestRule.dotWidths(colors))
        assertEquals("heights", listOf(dot / 2, dot, dot, dot, dot), dotHeights())
        assertEquals("active dot", Kind.Active, composeTestRule.dots(colors).last().kind)
    }

    @Test
    fun middle_page_shrinks_both_outer_dots_and_centres_the_active_dot() {
        selectedPage = 10
        setIndicator()
        val dot = size.dotSize.toPx()

        assertEquals("widths", listOf(dot / 2, dot, 4 * dot, dot, dot / 2), composeTestRule.dotWidths(colors))
        assertEquals("heights", listOf(dot / 2, dot, dot, dot, dot / 2), dotHeights())
        val pixels = composeTestRule.capture()
        val active = pixels.dots(colors)[2]
        assertEquals("active dot kind", Kind.Active, active.kind)
        assertEquals("active dot in the centre slot", pixels.width / 2, active.centre)
    }

    @Test
    fun last_page_shrinks_only_the_left_outer_dot() {
        selectedPage = 19
        setIndicator()
        val dot = size.dotSize.toPx()

        assertEquals("widths", listOf(dot / 2, dot, dot, dot, 4 * dot), composeTestRule.dotWidths(colors))
        assertEquals("heights", listOf(dot / 2, dot, dot, dot, dot), dotHeights())
        assertEquals("active dot", Kind.Active, composeTestRule.dots(colors).last().kind)
    }

    @Test
    fun edge_dot_is_half_the_inner_dot_for_every_size() {
        selectedPage = 0
        setIndicator()

        listOf(
            DotsIndicatorSize.Large to 8.dp,
            DotsIndicatorSize.Medium to 4.dp,
            DotsIndicatorSize.Small to 2.dp,
        ).forEach { (dotsSize, edge) ->
            size = dotsSize
            composeTestRule.waitForIdle()

            val inner = dotsSize.dotSize.toPx()
            val edgePx = edge.toPx()
            assertEquals("$dotsSize inner width", inner, composeTestRule.dotWidths(colors)[1])
            assertEquals("$dotsSize inner height", inner, dotHeights()[1])
            assertEquals("$dotsSize edge width", edgePx, composeTestRule.dotWidths(colors).last())
            assertEquals("$dotsSize edge height", edgePx, dotHeights().last())
        }
    }

    @Test
    fun five_pages_with_five_visible_dots_shrink_no_dot() {
        selectedPage = 0
        setIndicator(pageCount = 5)
        val dot = size.dotSize.toPx()

        assertEquals("widths", listOf(4 * dot, dot, dot, dot, dot), composeTestRule.dotWidths(colors))
        assertEquals("heights", listOf(dot, dot, dot, dot, dot), dotHeights())
    }

    @Test
    fun max_visible_dots_2_throws_for_selected_page() {
        assertThrowsForMaxVisibleDots { DotsIndicator.Default(pageCount = 20, selectedPage = 0, maxVisibleDots = 2) }
    }

    @Test
    fun max_visible_dots_2_throws_for_position() {
        assertThrowsForMaxVisibleDots { DotsIndicator.Default(pageCount = 20, position = { 0f }, maxVisibleDots = 2) }
    }

    @Test
    fun max_visible_dots_2_throws_for_auto() {
        assertThrowsForMaxVisibleDots { AutoIndicator(maxVisibleDots = 2) }
    }

    @Test
    fun windowed_indicator_is_hidden_from_accessibility() {
        selectedPage = 10
        setIndicator()

        composeTestRule.assertIndicatorIsHiddenFromAccessibility()
    }

    @Test
    fun wrap_from_the_last_page_ends_on_the_start_window_without_sliding_back() {
        selectedPage = 19
        setIndicator()
        val dot = size.dotSize.toPx()

        composeTestRule.startPageChange { selectedPage = 0 }

        assertNoFrameDrawsTheWidestDotInTheMiddleThird(durationMillis = 250)

        assertEquals("widths", listOf(4 * dot, dot, dot, dot, dot / 2), composeTestRule.dotWidths(colors))
        assertEquals("active dot", Kind.Active, composeTestRule.dots(colors).first().kind)
    }

    @Test
    fun wrap_with_a_spring_spec_settles_on_the_start_window() {
        selectedPage = 19
        setIndicator(animationSpec = spring())
        val dot = size.dotSize.toPx()

        composeTestRule.startPageChange { selectedPage = 0 }

        assertNoFrameDrawsTheWidestDotInTheMiddleThird(durationMillis = 1000)

        assertEquals("widths", listOf(4 * dot, dot, dot, dot, dot / 2), composeTestRule.dotWidths(colors))
        assertEquals("active dot", Kind.Active, composeTestRule.dots(colors).first().kind)
    }

    @Test
    fun custom_animation_spec_is_used() {
        var animationSpec by mutableStateOf<FiniteAnimationSpec<Float>>(snap())
        selectedPage = 0
        composeTestRule.setContent {
            DotsIndicatorTestContent(colors) {
                DotsIndicator.Default(
                    pageCount = WindowedPageCount,
                    selectedPage = selectedPage,
                    modifier = Modifier.testTag(IndicatorTag),
                    size = size,
                    animationSpec = animationSpec,
                )
            }
        }
        val dot = size.dotSize.toPx()

        // With snap, the dots reach page 1 on the frame that starts the animation. The default spec
        // is still at its start on that frame.
        composeTestRule.startPageChange { selectedPage = 1 }
        composeTestRule.waitForIdle()
        assertEquals("widths with snap", listOf(dot, 4 * dot, dot, dot, dot / 2), composeTestRule.dotWidths(colors))

        // The new spec applies to the next page change.
        composeTestRule.startPageChange {
            animationSpec = tween(durationMillis = 1000)
            selectedPage = 0
        }
        // A quarter of the 1000 ms tween, so that dot 0 is still shrinking.
        composeTestRule.mainClock.advanceTimeBy(250)
        composeTestRule.waitForIdle()
        assertTrue("dot 0 is not active after 250 ms", composeTestRule.dotWidths(colors)[0] < 4 * dot)

        // The rest of the tween, plus one frame that draws the end value.
        composeTestRule.mainClock.advanceTimeBy(750 + FrameMillis)
        composeTestRule.waitForIdle()
        assertEquals("widths after 1000 ms", listOf(4 * dot, dot, dot, dot, dot / 2), composeTestRule.dotWidths(colors))
    }

    @OptIn(ExperimentalTestApi::class, ExperimentalCoroutinesApi::class)
    @Test
    fun animate_to_page_with_snap_wraps_both_ways() = runTest {
        withContext(TestMonotonicFrameClock(this)) {
            val position = Animatable(19f)

            position.animateToDotsIndicatorPage(page = 0, pageCount = 20, windowed = true, animationSpec = snap())
            assertEquals("last page to page 0", 0f, position.value)

            position.animateToDotsIndicatorPage(page = 19, pageCount = 20, windowed = true, animationSpec = snap())
            assertEquals("page 0 to the last page", 19f, position.value)
        }
    }

    @Test
    fun page_count_drop_to_unwindowed_does_not_spin_the_dot() {
        var pageCount by mutableIntStateOf(WindowedPageCount)
        selectedPage = 15
        composeTestRule.setContent {
            DotsIndicatorTestContent(colors) {
                DotsIndicator.Default(
                    pageCount = pageCount,
                    selectedPage = selectedPage,
                    modifier = Modifier.testTag(IndicatorTag),
                    size = size,
                )
            }
        }
        composeTestRule.mainClock.autoAdvance = false
        val dot = size.dotSize.toPx()

        pageCount = 5
        selectedPage = 2
        composeTestRule.waitForIdle()

        // The position 15 wraps to 0 for 5 pages, so the active dot moves from dot 0 to dot 2. A
        // linear animation from 15 to 2 loops the row and draws dot 3 or dot 4 as the widest or
        // active dot. The loop runs past the 250 ms animation, so that the final frames also count.
        var elapsed = 0L
        while (elapsed < 500) {
            composeTestRule.mainClock.advanceTimeByFrame()
            elapsed += FrameMillis
            composeTestRule.waitForIdle()
            val dots = composeTestRule.dots(colors)
            if (dots.size != 5) continue
            val widest = dots.indices.maxBy { dots[it].length }
            assertTrue("widest dot $widest after $elapsed ms", widest < 3)
            assertTrue(
                "active dot 3 or 4 after $elapsed ms",
                dots[3].kind != Kind.Active && dots[4].kind != Kind.Active,
            )
        }

        assertEquals("widths", listOf(dot, dot, 4 * dot, dot, dot), composeTestRule.dotWidths(colors))
        assertEquals("active dot", Kind.Active, composeTestRule.dots(colors)[2].kind)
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
        assertEquals(
            "widths",
            listOf(quarter, threeQuarters, shared, shared, threeQuarters, quarter),
            composeTestRule.dotWidths(colors),
        )
        assertEquals("heights", listOf(quarter, threeQuarters, dot, dot, threeQuarters, quarter), dotHeights())
    }

    @Test
    fun sliding_window_draws_no_pixel_outside_the_indicator_bounds() {
        var position by mutableFloatStateOf(10.5f)
        composeTestRule.setContent {
            DotsIndicatorTestContent(
                colors = colors,
                modifier = Modifier.testTag(ContainerTag).padding(ContainerPadding),
            ) {
                DotsIndicator.Default(
                    pageCount = WindowedPageCount,
                    position = { position },
                    modifier = Modifier.testTag(IndicatorTag),
                    size = size,
                )
            }
        }
        val padding = ContainerPadding.toPx()

        // The positions are in the middle of the row and near both ends, where outer dots enter and
        // leave the window. The container is larger than the indicator, so that the capture shows a
        // dot that draws outside the bounds of the indicator.
        listOf(10.5f, 0.5f, 1.5f, 17.5f, 18.5f).forEach { value ->
            position = value
            composeTestRule.waitForIdle()
            val indicator = composeTestRule.onNodeWithTag(IndicatorTag).captureToImage()
            val container = composeTestRule.capture(tag = ContainerTag)
            val inside = padding until padding + indicator.width
            val insideRows = padding until padding + indicator.height
            for (x in 0 until container.width) {
                for (y in 0 until container.height) {
                    if (x in inside && y in insideRows) continue
                    assertEquals(
                        "pixel ($x, $y) outside the bounds at position $value",
                        Kind.Background,
                        colors.classify(container[x, y]),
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

    /**
     * Runs frames for [durationMillis] and fails when a frame draws the widest dot in the middle
     * third. A slide back across the row draws it there. The end window has it in the right slot
     * and the start window in the left slot. The test checks every frame, because a slide that ends
     * before the animation does is not visible in the final frame.
     */
    private fun assertNoFrameDrawsTheWidestDotInTheMiddleThird(durationMillis: Long) {
        var elapsed = 0L
        while (elapsed < durationMillis) {
            composeTestRule.mainClock.advanceTimeByFrame()
            elapsed += FrameMillis
            composeTestRule.waitForIdle()
            val pixels = composeTestRule.capture()
            val widest = pixels.dots(colors).maxByOrNull { it.length }
            if (widest != null && widest.length >= MinMeasurableRun) {
                val third = pixels.width / 3
                assertTrue(
                    "widest dot at x ${widest.centre} after $elapsed ms is in the middle third",
                    widest.centre < third || widest.centre > pixels.width - third,
                )
            }
        }
    }

    /**
     * Returns the height in pixels of each dot, measured in its centre column, from left to right.
     * A rounded dot has its full height in the centre column.
     */
    private fun dotHeights(): List<Int> {
        val pixels = composeTestRule.capture()
        return pixels.dots(colors)
            .map { run -> pixels.column(run.centre, colors).filter { it.kind != Kind.Background }.sumOf { it.length } }
    }

    private fun setIndicator(
        pageCount: Int = WindowedPageCount,
        layoutDirection: LayoutDirection = LayoutDirection.Ltr,
        animationSpec: FiniteAnimationSpec<Float> = DotsIndicatorDefaults.PositionAnimationSpec,
    ) {
        composeTestRule.setContent {
            DotsIndicatorTestContent(colors) {
                CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                    DotsIndicator.Default(
                        pageCount = pageCount,
                        selectedPage = selectedPage,
                        modifier = Modifier.testTag(IndicatorTag),
                        size = size,
                        animationSpec = animationSpec,
                    )
                }
            }
        }
    }

    private fun setPosition(position: () -> Float) {
        composeTestRule.setContent {
            DotsIndicatorTestContent(colors) {
                DotsIndicator.Default(
                    pageCount = WindowedPageCount,
                    position = position,
                    modifier = Modifier.testTag(IndicatorTag),
                    size = size,
                )
            }
        }
    }

    private fun Dp.toPx(): Int = composeTestRule.toPx(this)

    private companion object {
        const val WindowedPageCount = 20
        const val ContainerTag = "Container"

        /** The length of one frame of the test clock, in milliseconds. */
        const val FrameMillis = 16L

        /** A run shorter than this is too small to tell which dot it is. */
        const val MinMeasurableRun = 3
        val ContainerPadding = 8.dp
    }
}
