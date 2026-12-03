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

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.FastOutSlowInEasing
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

    /**
     * The default [DotsIndicatorLoop] of [DotsIndicator.Auto]. It stops the timer on the last page.
     */
    public val Loop: DotsIndicatorLoop = DotsIndicatorLoop.Stop

    /**
     * [AnimationSpec] that the indicator uses when the selected page changes. It lasts
     * [DotsIndicatorTokens.PositionAnimationDurationMillis] with [FastOutSlowInEasing].
     *
     * Use it when you animate the position yourself and pass it to the overload of
     * [DotsIndicator.Default] that takes a `position` lambda, for example for a programmatic jump
     * to a page. The dots then move as they do with a `selectedPage` index.
     */
    public val PositionAnimationSpec: AnimationSpec<Float> = tween(
        durationMillis = DotsIndicatorTokens.PositionAnimationDurationMillis,
        easing = FastOutSlowInEasing,
    )
}
