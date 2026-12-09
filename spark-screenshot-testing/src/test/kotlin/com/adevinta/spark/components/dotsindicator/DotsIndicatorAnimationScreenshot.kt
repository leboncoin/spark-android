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

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adevinta.spark.gifView
import com.adevinta.spark.paparazziRule
import kotlinx.coroutines.delay
import org.junit.Rule
import org.junit.Test

internal class DotsIndicatorAnimationScreenshot {

    @get:Rule
    val paparazzi = paparazziRule()

    @Test
    fun pageChange() = recordPageChange(pageCount = 5, fromPage = 0, toPage = 2)

    /** A windowed row slides from page 10 to page 13, so the edge dots grow and shrink as they move. */
    @Test
    fun windowedSlide() = recordPageChange(pageCount = 20, fromPage = 10, toPage = 13)

    /** A windowed row goes from the last page to page 0 and fades in place instead of sliding back. */
    @Test
    fun windowedWrap() = recordPageChange(pageCount = 20, fromPage = 19, toPage = 0)

    private fun recordPageChange(pageCount: Int, fromPage: Int, toPage: Int) {
        val view = paparazzi.gifView {
            var selectedPage by remember { mutableIntStateOf(fromPage) }
            LaunchedEffect(Unit) {
                delay(100)
                selectedPage = toPage
            }
            DotsIndicator.Default(
                pageCount = pageCount,
                selectedPage = selectedPage,
                modifier = Modifier.padding(8.dp),
                intent = DotsIndicatorIntent.Support,
                size = DotsIndicatorSize.Medium,
                maxVisibleDots = 5,
            )
        }

        paparazzi.gif(view, start = 0, end = 600, fps = 60)
    }
}
