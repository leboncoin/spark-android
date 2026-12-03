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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adevinta.spark.ExperimentalSparkApi
import com.adevinta.spark.PreviewTheme
import com.adevinta.spark.SparkTheme
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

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

    /**
     * DotsIndicator Auto is the [Default] indicator with a timer. After each [interval], it calls
     * [onPageChange] with the next page. The indicator does not scroll anything itself. The caller
     * scrolls its pager in [onPageChange], and the new page comes back through [selectedPage].
     *
     * The timer restarts on every change of [selectedPage], so a manual page change gives the user a
     * full interval on the new page. The timer runs only while the lifecycle is resumed, [enabled]
     * is true, and [paused] is false.
     *
     * With a pager, follow these rules:
     * - Pass `pagerState.settledPage` as [selectedPage], not `currentPage`. The timer then restarts
     * only when a scroll ends.
     * - Set [paused] while the user drags or presses the pager. Collect
     * `pagerState.interactionSource.collectIsDraggedAsState()` and `collectIsPressedAsState()`. Do
     * not use `isScrollInProgress`, because the automatic scroll also sets it.
     * - Show a visible control that lets the user pause and resume the automatic change, and pass
     * its state to [paused]. WCAG 2.2.2 (Pause, Stop, Hide) requires this control for content that
     * moves for more than five seconds.
     *
     * The timer also stops while touch exploration is on, such as when TalkBack runs. This stop is
     * a safety net only. It does not replace the visible pause control.
     *
     * The indicator is purely visual, so screen readers skip it. The pages that it indicates must
     * carry the spoken position, such as "Photo 3 of 5" in the state description of each page.
     *
     * @param pageCount the number of pages, which is the number of dots. The indicator draws nothing
     * when it is 0 or less.
     * @param selectedPage the index of the selected page, from 0. The indicator clamps it into
     * `0 until pageCount`.
     * @param interval the time that each page stays selected before the indicator calls
     * [onPageChange]. It must be positive, or the function throws an [IllegalArgumentException].
     * @param onPageChange called with the next page when the interval ends. The caller must move to
     * this page and pass it back as [selectedPage].
     * @param modifier the [Modifier] to be applied to the indicator.
     * @param paused whether the timer is paused. Set it from the visible pause control and from the
     * drag and press state of the pager.
     * @param loop the [DotsIndicatorLoop] that sets the page after the last page. The default,
     * [DotsIndicatorLoop.Stop], stops on the last page.
     * @param intent the [DotsIndicatorIntent] that sets the colour of the dots. Use
     * [DotsIndicatorIntent.Surface] on dark or coloured backgrounds, such as images.
     * @param size the [DotsIndicatorSize] that sets the size of every dot and the gap between two
     * dots.
     * @param enabled whether the indicator is enabled. A disabled indicator draws with the disabled
     * emphasis, and its timer does not run.
     */
    @Composable
    public fun Auto(
        pageCount: Int,
        selectedPage: Int,
        interval: Duration,
        onPageChange: (Int) -> Unit,
        modifier: Modifier = Modifier,
        paused: Boolean = false,
        loop: DotsIndicatorLoop = DotsIndicatorLoop.Stop,
        intent: DotsIndicatorIntent = DotsIndicatorIntent.Support,
        size: DotsIndicatorSize = DotsIndicatorSize.Medium,
        enabled: Boolean = true,
    ) {
        AutoDotsIndicator(
            pageCount = pageCount,
            selectedPage = selectedPage,
            interval = interval,
            onPageChange = onPageChange,
            touchExplorationEnabled = rememberTouchExplorationEnabled(),
            modifier = modifier,
            paused = paused,
            loop = loop,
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

@Preview(
    group = "DotsIndicator",
    name = "DotsIndicator auto",
)
@Composable
internal fun DotsIndicatorAutoPreview() {
    PreviewTheme {
        var selectedPage by remember { mutableIntStateOf(0) }
        DotsIndicator.Auto(
            pageCount = 5,
            selectedPage = selectedPage,
            interval = 1.seconds,
            onPageChange = { selectedPage = it },
            loop = DotsIndicatorLoop.Restart,
        )
    }
}
