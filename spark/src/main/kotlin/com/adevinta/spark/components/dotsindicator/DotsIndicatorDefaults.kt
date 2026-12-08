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
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.tween
import com.adevinta.spark.ExperimentalSparkApi

/**
 * Default values of [DotsIndicator]. The design values are in [DotsIndicatorTokens].
 */
@ExperimentalSparkApi
public object DotsIndicatorDefaults {

    /** The default [DotsIndicatorIntent] of every [DotsIndicator] variant. */
    public val Intent: DotsIndicatorIntent = DotsIndicatorIntent.Support

    /** The default [DotsIndicatorSize] of every [DotsIndicator] variant. */
    public val Size: DotsIndicatorSize = DotsIndicatorSize.Medium

    /** The default [DotsIndicatorLoop] of [DotsIndicator.Auto]. */
    public val Loop: DotsIndicatorLoop = DotsIndicatorLoop.Stop

    /**
     * The default `maxVisibleDots` of every [DotsIndicator] variant, that is the number of dots in
     * the window. It is an odd number of at least 3.
     */
    public val MaxVisibleDots: Int = DotsIndicatorTokens.DefaultMaxVisibleDots

    /**
     * The default `animationSpec` of [DotsIndicator.Default] with a `selectedPage` index and of
     * [DotsIndicator.Auto]. It animates the position when the selected page changes. It does not
     * overshoot.
     *
     * A custom spec must be a [FiniteAnimationSpec], so the type rejects `infiniteRepeatable`.
     *
     * Use it when you animate the position yourself and pass it to the overload of
     * [DotsIndicator.Default] that takes a `position` lambda, for example for a programmatic jump
     * to a page. The duration and the easing then match a `selectedPage` index.
     *
     * The overload with a `selectedPage` index wraps across the end of the row by itself when the
     * indicator is windowed. A `position` caller gets the same fade by passing the unwrapped
     * position, such as `pageCount` for page 0, because the indicator applies the floor modulo in
     * the draw phase.
     */
    public val PositionAnimationSpec: FiniteAnimationSpec<Float> = tween(
        durationMillis = DotsIndicatorTokens.PositionAnimationDurationMillis,
        easing = FastOutSlowInEasing,
    )
}
