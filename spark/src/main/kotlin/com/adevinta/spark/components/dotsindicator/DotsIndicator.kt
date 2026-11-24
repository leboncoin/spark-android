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
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adevinta.spark.ExperimentalSparkApi
import com.adevinta.spark.PreviewTheme
import com.adevinta.spark.SparkTheme

/**
 * DotsIndicator groups the variants of the Spark dots indicator, which shows the selected page of a
 * short sequence of pages.
 *
 * The indicator is hidden from screen readers. The pages that it indicates must carry the spoken
 * position.
 */
@ExperimentalSparkApi
public object DotsIndicator {

    /**
     * DotsIndicator shows which page of a short sequence is visible, such as the slides of a
     * carousel. One dot stands for one page. The dot of the selected page is wider than the others
     * and has the full intent colour. The dots animate when [selectedPage] changes.
     *
     * The indicator is display-only. It does not react to taps. The consumer changes the page
     * through its own controls, such as a pager, and passes the new page as [selectedPage].
     *
     * In a right-to-left layout, the first dot sits on the right side.
     *
     * The indicator is purely visual, so screen readers skip it. The pages that it indicates must
     * carry the spoken position, such as "Photo 3 of 5" in the state description of each page.
     *
     * @param pageCount the number of pages, which is the number of dots. The indicator draws nothing
     * when it is 0 or less.
     * @param selectedPage the index of the selected page, from 0. The indicator clamps it into
     * `0 until pageCount`.
     * @param modifier the [Modifier] to be applied to the indicator.
     * @param intent the [DotsIndicatorIntent] that sets the colour of the dots. Use
     * [DotsIndicatorIntent.Surface] on dark or coloured backgrounds, such as images.
     * @param size the [DotsIndicatorSize] that sets the size of every dot and the gap between two
     * dots.
     * @param enabled whether the indicator is enabled. A disabled indicator draws with the disabled
     * emphasis.
     */
    @Composable
    public fun Default(
        pageCount: Int,
        selectedPage: Int,
        modifier: Modifier = Modifier,
        intent: DotsIndicatorIntent = DotsIndicatorIntent.Support,
        size: DotsIndicatorSize = DotsIndicatorSize.Medium,
        enabled: Boolean = true,
    ) {
        SparkDotsIndicator(
            pageCount = pageCount,
            selectedPage = selectedPage,
            modifier = modifier,
            intent = intent,
            size = size,
            enabled = enabled,
        )
    }
}

@Preview(
    group = "DotsIndicator",
    name = "DotsIndicator sizes",
)
@Composable
internal fun DotsIndicatorSizesPreview() {
    PreviewTheme {
        DotsIndicatorSize.entries.forEach { size ->
            DotsIndicator.Default(pageCount = 5, selectedPage = 1, size = size)
        }
    }
}

@Preview(
    group = "DotsIndicator",
    name = "DotsIndicator intents and states",
)
@Composable
internal fun DotsIndicatorIntentsPreview() {
    PreviewTheme {
        DotsIndicator.Default(pageCount = 5, selectedPage = 0)
        DotsIndicator.Default(pageCount = 5, selectedPage = 0, enabled = false)
        Box(modifier = Modifier.background(SparkTheme.colors.support).padding(8.dp)) {
            DotsIndicator.Default(pageCount = 5, selectedPage = 4, intent = DotsIndicatorIntent.Surface)
        }
        Box(modifier = Modifier.background(SparkTheme.colors.support).padding(8.dp)) {
            DotsIndicator.Default(
                pageCount = 5,
                selectedPage = 4,
                intent = DotsIndicatorIntent.Surface,
                enabled = false,
            )
        }
    }
}
