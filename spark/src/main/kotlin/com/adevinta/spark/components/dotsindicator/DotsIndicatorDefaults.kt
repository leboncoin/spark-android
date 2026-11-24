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
import androidx.compose.ui.unit.Dp
import com.adevinta.spark.ExperimentalSparkApi

/**
 * Default behaviours of [DotsIndicator]. The design values are in [DotsIndicatorTokens].
 */
@ExperimentalSparkApi
public object DotsIndicatorDefaults {

    /**
     * [AnimationSpec] used when the selected page changes. It lasts
     * [DotsIndicatorTokens.PositionAnimationDurationMillis].
     */
    internal val PositionAnimationSpec: AnimationSpec<Float> = tween(
        durationMillis = DotsIndicatorTokens.PositionAnimationDurationMillis,
        easing = FastOutSlowInEasing,
    )

    /** Gap between two dots of [size], read from the gap tokens of [DotsIndicatorTokens]. */
    internal fun gap(size: DotsIndicatorSize): Dp = when (size) {
        DotsIndicatorSize.Small -> DotsIndicatorTokens.SmallGap
        DotsIndicatorSize.Medium -> DotsIndicatorTokens.MediumGap
        DotsIndicatorSize.Large -> DotsIndicatorTokens.LargeGap
    }
}
