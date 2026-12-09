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
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import app.cash.paparazzi.DeviceConfig
import com.adevinta.spark.SparkTheme
import com.adevinta.spark.paparazziRule
import com.adevinta.spark.sparkSnapshotNightMode
import com.android.ide.common.rendering.api.SessionParams.RenderingMode.SHRINK
import org.junit.Rule
import org.junit.Test

internal class DotsIndicatorScreenshot {

    @get:Rule
    val paparazzi = paparazziRule(
        renderingMode = SHRINK,
        deviceConfig = DeviceConfig.PIXEL_C,
    )

    @Test
    fun dotsIndicatorSizes() {
        paparazzi.sparkSnapshotNightMode {
            Column(verticalArrangement = spacedBy(8.dp)) {
                DotsIndicatorIntent.entries.forEach { intent ->
                    DotsIndicatorSize.entries.forEach { size ->
                        IntentContainer(intent) {
                            DotsIndicator.Default(pageCount = 5, selectedPage = 1, intent = intent, size = size)
                        }
                    }
                }
            }
        }
    }

    @Test
    fun dotsIndicatorStates() {
        paparazzi.sparkSnapshotNightMode {
            Column(verticalArrangement = spacedBy(8.dp)) {
                DotsIndicatorIntent.entries.forEach { intent ->
                    listOf(true, false).forEach { enabled ->
                        IntentContainer(intent) {
                            DotsIndicator.Default(pageCount = 5, selectedPage = 1, intent = intent, enabled = enabled)
                        }
                    }
                }
            }
        }
    }

    @Test
    fun dotsIndicatorPositionHalfway() {
        paparazzi.sparkSnapshotNightMode {
            Column(verticalArrangement = spacedBy(8.dp)) {
                DotsIndicatorSize.entries.forEach { size ->
                    DotsIndicator.Default(pageCount = 5, position = { 0.5f }, size = size)
                }
            }
        }
    }

    @Test
    fun dotsIndicatorWindowStart() = windowSnapshot(selectedPage = 0)

    @Test
    fun dotsIndicatorWindowMiddle() = windowSnapshot(selectedPage = 10)

    @Test
    fun dotsIndicatorWindowEnd() = windowSnapshot(selectedPage = 19)

    private fun windowSnapshot(selectedPage: Int) {
        paparazzi.sparkSnapshotNightMode {
            Column(verticalArrangement = spacedBy(8.dp)) {
                DotsIndicatorSize.entries.forEach { size ->
                    DotsIndicator.Default(pageCount = 20, selectedPage = selectedPage, size = size)
                }
            }
        }
    }

    @Test
    fun dotsIndicatorRtl() {
        paparazzi.sparkSnapshotNightMode {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                DotsIndicator.Default(pageCount = 5, selectedPage = 0)
            }
        }
    }
}

// The snapshot background is the surface colour, so a Surface indicator needs a contrasting container.
@Composable
internal fun IntentContainer(intent: DotsIndicatorIntent, content: @Composable () -> Unit) {
    if (intent == DotsIndicatorIntent.Surface) {
        Box(
            modifier = Modifier
                .background(color = SparkTheme.colors.support, shape = SparkTheme.shapes.small)
                .padding(16.dp),
        ) {
            content()
        }
    } else {
        content()
    }
}
