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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adevinta.spark.DefaultTestDevices
import com.adevinta.spark.SparkTheme
import com.adevinta.spark.components.text.Text
import com.adevinta.spark.paparazziRule
import com.adevinta.spark.sparkDocSnapshot
import com.android.ide.common.rendering.api.SessionParams.RenderingMode.SHRINK
import org.junit.Rule
import org.junit.Test

internal class DotsIndicatorDocumentationScreenshots {

    @get:Rule
    val paparazzi = paparazziRule(
        renderingMode = SHRINK,
        deviceConfig = DefaultTestDevices.DocPhone,
    )

    @Test
    fun sizes() = paparazzi.sparkDocSnapshot {
        Rows {
            DotsIndicatorSize.entries.forEach { size ->
                LabelledRow(label = size.name) {
                    DotsIndicator.Default(pageCount = 5, selectedPage = 1, size = size)
                }
            }
        }
    }

    @Test
    fun intents() = paparazzi.sparkDocSnapshot {
        Rows {
            LabelledRow(label = DotsIndicatorIntent.Support.name) {
                DotsIndicator.Default(pageCount = 5, selectedPage = 1, intent = DotsIndicatorIntent.Support)
            }
            LabelledRow(label = DotsIndicatorIntent.Surface.name) {
                SurfaceContainer {
                    DotsIndicator.Default(pageCount = 5, selectedPage = 1, intent = DotsIndicatorIntent.Surface)
                }
            }
        }
    }

    @Test
    fun disabled() = paparazzi.sparkDocSnapshot {
        Rows {
            LabelledRow(label = DotsIndicatorIntent.Support.name) {
                DotsIndicator.Default(
                    pageCount = 5,
                    selectedPage = 1,
                    intent = DotsIndicatorIntent.Support,
                    enabled = false,
                )
            }
            LabelledRow(label = DotsIndicatorIntent.Surface.name) {
                SurfaceContainer {
                    DotsIndicator.Default(
                        pageCount = 5,
                        selectedPage = 1,
                        intent = DotsIndicatorIntent.Surface,
                        enabled = false,
                    )
                }
            }
        }
    }

    @Test
    fun windowed() = paparazzi.sparkDocSnapshot {
        Rows {
            listOf("Start" to 0, "Middle" to 10, "End" to 19).forEach { (label, page) ->
                LabelledRow(label = "$label (page ${page + 1} of 20)") {
                    DotsIndicator.Default(pageCount = 20, selectedPage = page)
                }
            }
        }
    }

    @Composable
    private fun Rows(content: @Composable () -> Unit) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            content()
        }
    }

    // The label inherits the content colour that the documentation snapshot sets for the theme.
    @Composable
    private fun LabelledRow(label: String, content: @Composable () -> Unit) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(text = label, style = SparkTheme.typography.caption)
            content()
        }
    }

    @Composable
    private fun SurfaceContainer(content: @Composable () -> Unit) {
        Box(
            modifier = Modifier
                .background(color = SparkTheme.colors.support, shape = SparkTheme.shapes.small)
                .padding(16.dp),
        ) {
            content()
        }
    }
}
