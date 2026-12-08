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

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.TweenSpec
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import com.adevinta.spark.PreviewTheme
import com.adevinta.spark.tokens.dim2
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertEquals
import kotlin.test.assertIs

class DotsIndicatorDefaultsTest {

    @Test
    fun each_size_has_its_dot_size_and_gap() {
        assertEquals(4.dp, DotsIndicatorSize.Small.dotSize)
        assertEquals(4.dp, DotsIndicatorSize.Small.gap)
        assertEquals(8.dp, DotsIndicatorSize.Medium.dotSize)
        assertEquals(8.dp, DotsIndicatorSize.Medium.gap)
        assertEquals(16.dp, DotsIndicatorSize.Large.dotSize)
        assertEquals(16.dp, DotsIndicatorSize.Large.gap)
    }

    @Test
    fun defaults_are_support_medium_and_stop() {
        assertEquals(DotsIndicatorIntent.Support, DotsIndicatorDefaults.Intent)
        assertEquals(DotsIndicatorSize.Medium, DotsIndicatorDefaults.Size)
        assertEquals(DotsIndicatorLoop.Stop, DotsIndicatorDefaults.Loop)
    }

    @Test
    fun max_visible_dots_is_the_token_value_of_five() {
        assertEquals(5, DotsIndicatorDefaults.MaxVisibleDots)
        assertEquals(DotsIndicatorTokens.DefaultMaxVisibleDots, DotsIndicatorDefaults.MaxVisibleDots)
        requireValidMaxVisibleDots(DotsIndicatorDefaults.MaxVisibleDots)
    }

    @Test
    fun position_animation_spec_is_a_tween_of_the_token_duration() {
        val spec = assertIs<TweenSpec<Float>>(DotsIndicatorDefaults.PositionAnimationSpec)
        assertEquals(DotsIndicatorTokens.PositionAnimationDurationMillis, spec.durationMillis)
        assertEquals(FastOutSlowInEasing, spec.easing)
    }
}

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class DotsIndicatorTokensColorTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun inactive_color_is_the_active_color_with_dim2_alpha() {
        val activeColor = Color.Red
        var expected = Color.Unspecified
        var actual = Color.Unspecified
        composeTestRule.setContent {
            PreviewTheme {
                expected = activeColor.dim2
                actual = DotsIndicatorTokens.inactiveColor(activeColor)
            }
        }
        composeTestRule.waitForIdle()

        assertEquals(expected, actual)
    }
}
