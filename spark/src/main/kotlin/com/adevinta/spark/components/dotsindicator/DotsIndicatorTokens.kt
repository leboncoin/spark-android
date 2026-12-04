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

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import com.adevinta.spark.ExperimentalSparkApi
import com.adevinta.spark.SparkTheme

/**
 * Component tokens for [DotsIndicator].
 *
 * The dot sizes and the gaps are in [DotsIndicatorSize]. The corner radius is not a token. The
 * drawing computes it as half the height of each drawn dot.
 */
@ExperimentalSparkApi
public object DotsIndicatorTokens {

    /** The width of the active dot, as a multiple of [DotsIndicatorSize.dotSize]. */
    public const val ActiveDotWidthRatio: Float = 4f

    /** The colour of the active dot of [DotsIndicatorIntent.Support]. */
    public val SupportColor: Color
        @Composable
        @ReadOnlyComposable
        get() = SparkTheme.colors.support

    /** The colour of the active dot of [DotsIndicatorIntent.Surface]. */
    public val SurfaceColor: Color
        @Composable
        @ReadOnlyComposable
        get() = SparkTheme.colors.surface

    /**
     * Returns the colour of an inactive dot for the [activeColor] of the intent. It is [activeColor]
     * with the icon medium emphasis of the current theme, [com.adevinta.spark.tokens.SparkColors.dim2],
     * as its alpha.
     */
    @Composable
    @ReadOnlyComposable
    public fun inactiveColor(activeColor: Color): Color = activeColor.copy(alpha = SparkTheme.colors.dim2)

    /** The duration of the animation that moves the active dot to a new page. */
    public const val PositionAnimationDurationMillis: Int = 250

    /**
     * The scale of the dot in an outer slot of the window when pages are hidden beyond it, as a
     * multiple of [DotsIndicatorSize.dotSize]. A smaller outer dot shows that more pages continue
     * on that side.
     */
    public const val EdgeDotScale: Float = 0.5f

    /**
     * The design number of dots that the indicator shows at once. Beyond this page count, the
     * dots slide inside a window. The value is odd, so that the selected dot can sit in the centre
     * slot. The public default is [DotsIndicatorDefaults.MaxVisibleDots].
     */
    public const val DefaultMaxVisibleDots: Int = 5

    /**
     * The alpha that a disabled indicator applies to all its dots. It is the disabled emphasis of
     * the current theme, [com.adevinta.spark.tokens.SparkColors.dim3].
     */
    public val disabledAlpha: Float
        @Composable
        @ReadOnlyComposable
        get() = SparkTheme.colors.dim3
}
