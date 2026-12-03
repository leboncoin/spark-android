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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.Dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.testing.TestLifecycleOwner
import com.adevinta.spark.PreviewTheme
import com.adevinta.spark.tokens.dim2
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.shadows.ShadowPixelCopy
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(shadows = [ShadowPixelCopy::class], sdk = [36], qualifiers = "xhdpi")
class AutoDotsIndicatorTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private var selectedPage by mutableIntStateOf(0)
    private var paused by mutableStateOf(false)
    private var enabled by mutableStateOf(true)
    private var touchExplorationEnabled by mutableStateOf(false)
    private val calls = mutableListOf<Int>()

    private var activeColor = Color.Unspecified
    private var inactiveColor = Color.Unspecified

    @Test
    fun calls_once_with_the_next_page_when_the_interval_ends() {
        setIndicator(writeBack = false)

        advanceBy(Interval - Frame)
        assertEquals(emptyList(), calls, "no call one frame before the interval")

        advanceBy(Frame)
        assertEquals(listOf(1), calls, "one call at the interval")

        // The caller ignored the call, so the timer must not fire again for the same page.
        advanceBy(Interval * 2)
        assertEquals(listOf(1), calls)
    }

    @Test
    fun restart_loops_back_to_the_first_page() {
        setIndicator(loop = DotsIndicatorLoop.Restart)

        repeat(3) { advanceOneStep() }

        assertEquals(listOf(1, 2, 0), calls)
    }

    @Test
    fun reverse_goes_back_and_forth() {
        setIndicator(loop = DotsIndicatorLoop.Reverse)

        repeat(5) { advanceOneStep() }

        assertEquals(listOf(1, 2, 1, 0, 1), calls)
    }

    @Test
    fun stop_requests_no_page_after_the_last_page() {
        setIndicator(loop = DotsIndicatorLoop.Stop)

        repeat(2) { advanceOneStep() }
        assertEquals(listOf(1, 2), calls)

        advanceBy(Interval * 2)
        assertEquals(listOf(1, 2), calls, "no call on the last page")
    }

    @Test
    fun paused_timer_does_not_call_until_resumed() {
        paused = true
        setIndicator()

        advanceBy(Interval * 2)
        assertEquals(emptyList(), calls, "no call while paused")

        paused = false
        recompose()
        advanceBy(Interval)
        assertEquals(listOf(1), calls, "call one interval after resume")
    }

    @Test
    fun disabled_timer_does_not_call_until_enabled() {
        enabled = false
        setIndicator()

        advanceBy(Interval * 2)
        assertEquals(emptyList(), calls, "no call while disabled")

        enabled = true
        recompose()
        advanceBy(Interval)
        assertEquals(listOf(1), calls, "call one interval after enable")
    }

    @Test
    fun timer_does_not_call_while_touch_exploration_is_on() {
        touchExplorationEnabled = true
        setIndicator()

        advanceBy(Interval * 2)
        assertEquals(emptyList(), calls, "no call while touch exploration is on")

        touchExplorationEnabled = false
        recompose()
        advanceBy(Interval)
        assertEquals(listOf(1), calls, "call one interval after touch exploration ends")
    }

    @Test
    fun timer_does_not_call_while_the_lifecycle_is_only_started() {
        val owner = TestLifecycleOwner(Lifecycle.State.STARTED)
        setIndicator(lifecycleOwner = owner)

        advanceBy(Interval * 2)
        assertEquals(emptyList(), calls, "no call while STARTED")

        composeTestRule.runOnIdle { owner.currentState = Lifecycle.State.RESUMED }
        advanceBy(Interval)
        assertEquals(listOf(1), calls, "call one interval after RESUMED")
    }

    @Test
    fun page_change_restarts_the_full_interval() {
        setIndicator(writeBack = false)

        // The change lands two frames before the first interval ends. In the last frame, the
        // test clock runs the ending delay before the recomposition, so one frame is too late.
        advanceBy(Interval - Frame * 2)
        selectedPage = 2
        recompose()
        assertEquals(emptyList(), calls, "no call before the first interval ends")

        advanceBy(Interval - Frame)
        assertEquals(
            emptyList(),
            calls,
            "no call at the end of the first interval or before a full interval on the new page",
        )

        advanceBy(Frame)
        assertEquals(listOf(0), calls, "one call a full interval after the page change")
    }

    @Test
    fun position_draws_the_dots_instead_of_the_selected_page() {
        paused = true
        setIndicator(position = { 0.5f })
        val dotPx = DotsIndicatorSize.Medium.dotSize.toPx()
        // Dots 0 and 1 each keep half of the extra active width. Dot 0 alone is active for page 0.
        val halfWidth = dotPx + (4 * dotPx - dotPx) / 2

        assertEquals(listOf(halfWidth, halfWidth, dotPx), dotWidths())
    }

    @Test
    fun without_position_the_dots_draw_the_selected_page() {
        paused = true
        selectedPage = 1
        setIndicator(position = null)
        val dotPx = DotsIndicatorSize.Medium.dotSize.toPx()

        assertEquals(listOf(dotPx, 4 * dotPx, dotPx), dotWidths())
    }

    @Test
    fun position_does_not_change_the_pages_that_the_timer_requests() {
        // The position stays on page 2, so a timer that read it would request page 0 first.
        setIndicator(loop = DotsIndicatorLoop.Restart, position = { 2f })

        advanceBy(Interval - Frame)
        assertEquals(emptyList(), calls, "no call one frame before the interval")

        advanceBy(Frame)
        recompose()
        repeat(2) { advanceOneStep() }

        assertEquals(listOf(1, 2, 0), calls)
    }

    @Test
    fun zero_interval_throws() {
        assertFailsWith<IllegalArgumentException> {
            setIndicator(interval = Duration.ZERO)
            composeTestRule.waitForIdle()
        }
    }

    @Test
    fun negative_interval_throws() {
        assertFailsWith<IllegalArgumentException> {
            setIndicator(interval = (-1).milliseconds)
            composeTestRule.waitForIdle()
        }
    }

    /**
     * Sets the indicator with 3 pages. With [writeBack], the callback writes the page back to
     * [selectedPage], as a caller does.
     */
    private fun setIndicator(
        loop: DotsIndicatorLoop = DotsIndicatorLoop.Restart,
        interval: Duration = Interval,
        writeBack: Boolean = true,
        lifecycleOwner: TestLifecycleOwner? = null,
        position: (() -> Float)? = null,
    ) {
        // Without this, idling runs the delay and a looping timer never becomes idle.
        composeTestRule.mainClock.autoAdvance = false
        composeTestRule.setContent {
            PreviewTheme {
                val intentColor = DotsIndicatorIntent.Support.color()
                activeColor = intentColor.compositeOver(Background)
                inactiveColor = intentColor.dim2.compositeOver(Background)
                val content = @Composable {
                    AutoDotsIndicator(
                        pageCount = PageCount,
                        selectedPage = selectedPage,
                        interval = interval,
                        onPageChange = { page ->
                            calls += page
                            if (writeBack) selectedPage = page
                        },
                        touchExplorationEnabled = touchExplorationEnabled,
                        modifier = Modifier.testTag(IndicatorTag),
                        position = position,
                        paused = paused,
                        loop = loop,
                        enabled = enabled,
                    )
                }
                Box(modifier = Modifier.background(Background)) {
                    if (lifecycleOwner != null) {
                        CompositionLocalProvider(LocalLifecycleOwner provides lifecycleOwner, content = content)
                    } else {
                        content()
                    }
                }
            }
        }
    }

    private fun advanceBy(duration: Duration) {
        composeTestRule.mainClock.advanceTimeBy(duration.inWholeMilliseconds)
    }

    /** Runs the frame that recomposes with the new state and starts a new timer. */
    private fun recompose() {
        // Idling applies the state write, so that the next frame recomposes with it.
        composeTestRule.waitForIdle()
        composeTestRule.mainClock.advanceTimeByFrame()
    }

    /** Ends one interval, then recomposes with the page that the callback wrote back. */
    private fun advanceOneStep() {
        advanceBy(Interval)
        recompose()
    }

    /** Returns the width in pixels of each dot on the centre row, from left to right. */
    private fun dotWidths(): List<Int> {
        composeTestRule.mainClock.advanceTimeByFrame()
        val pixels = composeTestRule.onNodeWithTag(IndicatorTag).captureToImage().toPixelMap()
        val widths = mutableListOf<Int>()
        var run = 0
        for (x in 0 until pixels.width) {
            if (isBackground(pixels[x, pixels.height / 2])) {
                if (run > 0) widths += run
                run = 0
            } else {
                run++
            }
        }
        if (run > 0) widths += run
        return widths
    }

    /** Returns whether [color] is nearer to the background than to both dot colours. */
    private fun isBackground(color: Color): Boolean {
        val toBackground = distance(Background, color)
        return toBackground < distance(activeColor, color) && toBackground < distance(inactiveColor, color)
    }

    private fun distance(a: Color, b: Color): Float {
        val red = a.red - b.red
        val green = a.green - b.green
        val blue = a.blue - b.blue
        return red * red + green * green + blue * blue
    }

    private fun Dp.toPx(): Int = with(composeTestRule.density) { roundToPx() }

    private companion object {
        const val PageCount = 3
        const val IndicatorTag = "AutoDotsIndicator"
        val Background = Color.White
        val Frame = 16.milliseconds

        // A whole number of frames, because the test clock advances by whole frames.
        val Interval = 1600.milliseconds
    }
}
