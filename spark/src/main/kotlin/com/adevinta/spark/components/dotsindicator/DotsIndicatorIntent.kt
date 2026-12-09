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
import androidx.compose.ui.graphics.Color
import com.adevinta.spark.ExperimentalSparkApi

/**
 * Intent of the dots indicator. It sets the colour of the dots. The active dot has the colour of the
 * intent, and the inactive dots reuse it at a reduced alpha, see [DotsIndicatorTokens.inactiveColor].
 * Use [Surface] on dark or coloured backgrounds, such as images.
 *
 * ![Dots indicator intents](https://leboncoin.github.io/spark-android/images/com.adevinta.spark.components.dotsindicator_DotsIndicatorDocumentationScreenshots_intents.png)
 */
@ExperimentalSparkApi
public enum class DotsIndicatorIntent {

    /** The default intent. */
    Support {
        @Composable
        override fun color(): Color = DotsIndicatorTokens.SupportColor
    },

    /** Use this intent on dark or coloured backgrounds. */
    Surface {
        @Composable
        override fun color(): Color = DotsIndicatorTokens.SurfaceColor
    },
    ;

    @Composable
    internal abstract fun color(): Color
}
