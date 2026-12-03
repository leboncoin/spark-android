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
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.adevinta.spark.ExperimentalSparkApi
import com.adevinta.spark.SparkTheme

/**
 * Component tokens for [DotsIndicator]. It is the single source of the design values, so the
 * component reads them from one place instead of inlining them at every call site.
 *
 * The sizes, the gaps and the colours come from the Figma node `16790-33522` (Spark Design System,
 * Dots indicator component set). The corner radius is not a token. The drawing computes it as half
 * the dot size.
 */
@ExperimentalSparkApi
public object DotsIndicatorTokens {

    /** The dot size of [DotsIndicatorSize.Small]: 4 dp, from the Figma node `16790-33522`. */
    public val SmallDotSize: Dp = 4.dp

    /** The dot size of [DotsIndicatorSize.Medium]: 8 dp, from the Figma node `16790-33522`. */
    public val MediumDotSize: Dp = 8.dp

    /** The dot size of [DotsIndicatorSize.Large]: 16 dp, from the Figma node `16790-33522`. */
    public val LargeDotSize: Dp = 16.dp

    /** The width of the active dot, as a multiple of [DotsIndicatorSize.dotSize]. */
    public const val ActiveDotWidthRatio: Float = 4f

    /**
     * The gap between two dots of [DotsIndicatorSize.Small]: 4 dp, the Figma `Spacing/sm` value of
     * the node `16790-33522`.
     */
    public val SmallGap: Dp = 4.dp

    /**
     * The gap between two dots of [DotsIndicatorSize.Medium]: 8 dp, the Figma `Spacing/md` value of
     * the node `16790-33522`.
     */
    public val MediumGap: Dp = 8.dp

    /**
     * The gap between two dots of [DotsIndicatorSize.Large]: 16 dp, the Figma `Spacing/lg` value of
     * the node `16790-33522`.
     */
    public val LargeGap: Dp = 16.dp

    /** The duration of the animation that moves the active dot to a new page, in milliseconds. */
    public const val PositionAnimationDurationMillis: Int = 250

    /**
     * The alpha that a disabled indicator applies to all its dots. It is the disabled emphasis of
     * the current theme, [com.adevinta.spark.tokens.SparkColors.dim3].
     */
    public val disabledAlpha: Float
        @Composable
        @ReadOnlyComposable
        get() = SparkTheme.colors.dim3
}
