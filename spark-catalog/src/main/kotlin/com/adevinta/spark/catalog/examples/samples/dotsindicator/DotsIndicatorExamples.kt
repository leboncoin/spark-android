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
package com.adevinta.spark.catalog.examples.samples.dotsindicator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adevinta.spark.SparkTheme
import com.adevinta.spark.catalog.model.Example
import com.adevinta.spark.catalog.util.SampleSourceUrl
import com.adevinta.spark.components.buttons.Button
import com.adevinta.spark.components.buttons.Tertiary
import com.adevinta.spark.components.dotsindicator.DotsIndicator
import com.adevinta.spark.components.dotsindicator.DotsIndicatorIntent
import com.adevinta.spark.components.dotsindicator.DotsIndicatorSize
import com.adevinta.spark.components.spacer.VerticalSpacer
import com.adevinta.spark.components.text.Text
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

private const val DotsIndicatorExampleDescription = "DotsIndicator examples"
private const val DotsIndicatorExampleSourceUrl = "$SampleSourceUrl/DotsIndicatorSamples.kt"
private const val PageCount = 5

internal val DotsIndicatorExamples: ImmutableList<Example> = persistentListOf(
    Example(
        id = "sizes",
        name = "Sizes",
        description = DotsIndicatorExampleDescription,
        sourceUrl = DotsIndicatorExampleSourceUrl,
    ) {
        DotsIndicatorSizesExample()
    },
    Example(
        id = "intents",
        name = "Intents",
        description = DotsIndicatorExampleDescription,
        sourceUrl = DotsIndicatorExampleSourceUrl,
    ) {
        DotsIndicatorIntentsExample()
    },
)

@Composable
private fun ColumnScope.DotsIndicatorSizesExample() {
    var selectedPage by rememberSaveable { mutableIntStateOf(0) }
    DotsIndicatorSize.entries.forEach { size ->
        Text(text = size.name, style = SparkTheme.typography.headline2)
        VerticalSpacer(8.dp)
        DotsIndicator.Default(pageCount = PageCount, selectedPage = selectedPage, size = size)
        VerticalSpacer(16.dp)
    }
    Button.Tertiary(
        onClick = { selectedPage = (selectedPage + 1) % PageCount },
        text = "Next page",
    )
}

@Composable
private fun ColumnScope.DotsIndicatorIntentsExample() {
    Text(text = DotsIndicatorIntent.Support.name, style = SparkTheme.typography.headline2)
    VerticalSpacer(8.dp)
    DotsIndicator.Default(pageCount = PageCount, selectedPage = 1, intent = DotsIndicatorIntent.Support)
    VerticalSpacer(16.dp)
    Text(text = DotsIndicatorIntent.Surface.name, style = SparkTheme.typography.headline2)
    VerticalSpacer(8.dp)
    Box(
        modifier = Modifier
            .background(color = SparkTheme.colors.support, shape = SparkTheme.shapes.small)
            .padding(16.dp),
    ) {
        DotsIndicator.Default(pageCount = PageCount, selectedPage = 1, intent = DotsIndicatorIntent.Surface)
    }
}
