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

import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonRestartableComposable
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
 * sequence of pages. Up to `maxVisibleDots` pages, one dot stands for each page. Beyond it, the
 * dots slide inside a window of `maxVisibleDots` dots.
 *
 * The row is horizontal only, so use it with a horizontal pager. The indicator is hidden from
 * screen readers. The pages that it indicates must carry the spoken position.
 *
 * This API is experimental and may change in the future. Opt in with
 * `@OptIn(ExperimentalSparkApi::class)`. Without the opt-in, the compiler reports a warning.
 *
 * ![Dots indicator](https://leboncoin.github.io/spark-android/images/com.adevinta.spark.components.dotsindicator_DotsIndicatorDocumentationScreenshots_default.png)
 */
@ExperimentalSparkApi
public object DotsIndicator {

    /**
     * DotsIndicator shows which page of a sequence is visible, such as the slides of a carousel.
     * One dot stands for one page. The dot of the selected page is wider than the others and has
     * the full intent colour. The dots animate when [selectedPage] changes.
     *
     * When [pageCount] is larger than [maxVisibleDots], the indicator shows a window of
     * [maxVisibleDots] dots, and the width stays the same for every page. The window keeps the
     * selected dot in the centre slot, except near the first and the last page. An outer dot of the
     * window shrinks to [DotsIndicatorTokens.EdgeDotScale] when more pages are hidden on its side.
     * A change from the last page to page 0, or from page 0 to the last page, fades the window out
     * and in at the same place instead of sliding it across the row.
     *
     * The indicator is display-only. It does not react to taps. The consumer changes the page
     * through its own controls, such as a pager, and passes the new page as [selectedPage].
     *
     * To follow a pager while the user swipes, use the overload of [Default] that takes a
     * `position` lambda instead of [selectedPage].
     *
     * In a right-to-left layout, the first dot sits on the right side.
     *
     * The indicator is purely visual, so screen readers skip it. The pages that it indicates must
     * carry the spoken position, such as "Photo 3 of 5" in the state description of each page.
     *
     * @param pageCount the number of pages. The indicator draws nothing when it is 0 or less. With 1,
     * it draws one wide active dot. Hide it yourself if one page needs no indicator.
     * @param selectedPage the index of the selected page, from 0. The indicator maps it into
     * `0 until pageCount` with a floor modulo. With 5 pages, page 7 selects dot 2 and page -1 selects
     * the last dot.
     * @param intent the [DotsIndicatorIntent] that sets the colour of the dots. Use
     * [DotsIndicatorIntent.Surface] on dark or coloured backgrounds, such as images.
     * @param size the [DotsIndicatorSize] that sets the size of every dot and the gap between two
     * dots.
     * @param maxVisibleDots the largest number of dots that the indicator shows at once. It must be
     * an odd number of at least 3, or the function throws an [IllegalArgumentException].
     * @param animationSpec the [FiniteAnimationSpec] that animates the position when [selectedPage]
     * changes. A new spec applies to the next change of [selectedPage].
     * @param enabled when false, the indicator draws with the disabled emphasis.
     */
    @Composable
    public fun Default(
        pageCount: Int,
        selectedPage: Int,
        modifier: Modifier = Modifier,
        intent: DotsIndicatorIntent = DotsIndicatorDefaults.Intent,
        size: DotsIndicatorSize = DotsIndicatorDefaults.Size,
        maxVisibleDots: Int = DotsIndicatorDefaults.MaxVisibleDots,
        animationSpec: FiniteAnimationSpec<Float> = DotsIndicatorDefaults.PositionAnimationSpec,
        enabled: Boolean = true,
    ) {
        Default(
            pageCount = pageCount,
            position = rememberDotsIndicatorPosition(
                pageCount = pageCount,
                selectedPage = selectedPage,
                maxVisibleDots = maxVisibleDots,
                animationSpec = animationSpec,
            ),
            modifier = modifier,
            intent = intent,
            size = size,
            maxVisibleDots = maxVisibleDots,
            enabled = enabled,
        )
    }

    /**
     * DotsIndicator that draws the [position] that you pass, without an animation. Use it to follow
     * a pager while the user swipes. The active dot widens and narrows with the drag, so the
     * indicator moves with the pages and not after them.
     *
     * To select a page by its index and animate the change, use the overload of [Default] that takes
     * a `selectedPage` index instead of [position].
     *
     * Pass the page index plus the fraction of the swipe toward the next page:
     *
     * ```kotlin
     * DotsIndicator.Default(
     *     pageCount = pageCount,
     *     position = { pagerState.currentPage.mod(pageCount) + pagerState.currentPageOffsetFraction },
     * )
     * ```
     *
     * Apply the `mod` to the page index before you add the fraction. Do not use `%`, which returns
     * a negative index for a negative page. A looping pager can have a page index near
     * [Int.MAX_VALUE], and a [Float] of that size loses the fraction.
     *
     * The indicator maps [position] into `0 until pageCount` with a floor modulo. The distance
     * between two dots is circular, so a swipe from the last page grows dot 0. A position that is
     * not finite counts as 0.
     *
     * When [pageCount] is larger than [maxVisibleDots], the indicator shows a window of
     * [maxVisibleDots] dots that slides with [position], and the width stays the same. An outer dot
     * of the window shrinks to [DotsIndicatorTokens.EdgeDotScale] when more pages are hidden on its
     * side. Between the last page and page 0, the window fades out and in at the same place instead
     * of sliding across the row.
     *
     * The indicator reads [position] in the draw phase only. A new value redraws the dots without a
     * recomposition or a new layout, so read the pager state inside the lambda.
     *
     * In a right-to-left layout, the first dot sits on the right side.
     *
     * The indicator is display-only and hidden from screen readers, so the pages must carry the
     * spoken position, as for the overload of [Default] that takes a `selectedPage` index.
     *
     * @param pageCount the number of pages. The indicator draws nothing when it is 0 or less. With 1,
     * it draws one wide active dot. Hide it yourself if one page needs no indicator.
     * @param position returns the page index plus the fraction toward the next page. The fraction is
     * in `-0.5..0.5`, as [androidx.compose.foundation.pager.PagerState.currentPageOffsetFraction].
     * @param intent the [DotsIndicatorIntent] that sets the colour of the dots. Use
     * [DotsIndicatorIntent.Surface] on dark or coloured backgrounds, such as images.
     * @param size the [DotsIndicatorSize] that sets the size of every dot and the gap between two
     * dots.
     * @param maxVisibleDots the largest number of dots that the indicator shows at once. It must be
     * an odd number of at least 3, or the function throws an [IllegalArgumentException].
     * @param enabled when false, the indicator draws with the disabled emphasis.
     */
    @Composable
    @NonRestartableComposable
    public fun Default(
        pageCount: Int,
        position: () -> Float,
        modifier: Modifier = Modifier,
        intent: DotsIndicatorIntent = DotsIndicatorDefaults.Intent,
        size: DotsIndicatorSize = DotsIndicatorDefaults.Size,
        maxVisibleDots: Int = DotsIndicatorDefaults.MaxVisibleDots,
        enabled: Boolean = true,
    ) {
        SparkDotsIndicator(
            pageCount = pageCount,
            position = position,
            intent = intent,
            size = size,
            maxVisibleDots = maxVisibleDots,
            enabled = enabled,
            modifier = modifier,
        )
    }

    /**
     * DotsIndicator Auto is the [Default] indicator with a timer. After each [interval], it calls
     * [onPageChange] with the next page. The indicator does not scroll anything itself. The caller
     * scrolls its pager in [onPageChange], and the new page comes back through [selectedPage].
     *
     * The timer restarts on every change of [selectedPage], so a manual page change gives the user a
     * full interval on the new page. The timer runs only while the lifecycle is resumed, [enabled]
     * is true, and [paused] is false. When the caller ignores a call and leaves [selectedPage]
     * unchanged, the indicator does not repeat it for that page, also after the lifecycle pauses and
     * resumes. A change of [interval], [paused], [enabled] or [loop] starts the timer again.
     *
     * By default, the dots animate to [selectedPage]. When you pass [position], the dots draw it
     * without an animation, as the overload of [Default] that takes a `position` lambda, and
     * [selectedPage] drives only the timer.
     *
     * With a pager, follow these rules:
     * - Pass `pagerState.settledPage` as [selectedPage], not `currentPage`. The timer then restarts
     * only when a scroll ends.
     * - Pass `{ pagerState.currentPage.mod(pageCount) + pagerState.currentPageOffsetFraction }` as
     * [position], so that the dots follow the swipe.
     * - Set [paused] while the user drags the pager. Use
     * `pagerState.interactionSource.collectIsDraggedAsState()`. You do not need
     * `isScrollInProgress`, because [selectedPage] is `settledPage`, so the timer already restarts
     * with a full interval after every scroll.
     * - Show a visible control that lets the user pause and resume the automatic change, and pass
     * its state to [paused]. WCAG 2.2.2 (Pause, Stop, Hide) requires this control for
     * auto-updating content. A pause that lasts only while the user touches the pager does not meet
     * this rule.
     *
     * The timer also stops while touch exploration is on, such as when TalkBack runs. This stop is
     * a safety net only. It does not replace the visible pause control.
     *
     * The indicator is hidden from screen readers, so the pages must carry the spoken position, as
     * for [Default].
     *
     * @param pageCount the number of pages. The indicator draws nothing when it is 0 or less. With 1,
     * it draws one wide active dot, and the timer never calls [onPageChange]. Hide the indicator
     * yourself if one page needs no indicator.
     * @param selectedPage the index of the selected page, from 0. The timer clamps it into
     * `0 until pageCount` to choose the next page. When [position] is null, the dots map it into
     * `0 until pageCount` with a floor modulo.
     * @param interval the time that each page stays selected before the indicator calls
     * [onPageChange]. It must be positive, or the function throws an [IllegalArgumentException].
     * @param onPageChange called with the next page when the interval ends. The caller must move to
     * this page and pass it back as [selectedPage]. When the caller ignores a call, the indicator
     * does not repeat it for the same page until [selectedPage], [interval], [paused], [enabled] or
     * [loop] changes.
     * @param position returns the page index plus the fraction toward the next page, as the
     * `position` of [Default]. When it is not null, the dots draw it, and the indicator reads it in
     * the draw phase only. When it is null, the default, the dots animate to [selectedPage].
     * @param paused set it from the visible pause control and from the drag state of the pager.
     * @param loop the [DotsIndicatorLoop] that sets the page after the last page. The default,
     * [DotsIndicatorLoop.Stop], stops on the last page.
     * @param intent the [DotsIndicatorIntent] that sets the colour of the dots. Use
     * [DotsIndicatorIntent.Surface] on dark or coloured backgrounds, such as images.
     * @param size the [DotsIndicatorSize] that sets the size of every dot and the gap between two
     * dots.
     * @param maxVisibleDots the largest number of dots that the indicator shows at once, as the
     * `maxVisibleDots` of [Default]. It does not change the timer.
     * @param animationSpec the [FiniteAnimationSpec] that animates the position when [selectedPage]
     * changes, as the `animationSpec` of [Default]. The indicator ignores it when [position] is not
     * null. A new spec applies to the next change of [selectedPage].
     * @param enabled when false, the indicator draws with the disabled emphasis, and its timer does
     * not run.
     */
    @Composable
    public fun Auto(
        pageCount: Int,
        selectedPage: Int,
        interval: Duration,
        onPageChange: (Int) -> Unit,
        modifier: Modifier = Modifier,
        position: (() -> Float)? = null,
        paused: Boolean = false,
        loop: DotsIndicatorLoop = DotsIndicatorDefaults.Loop,
        intent: DotsIndicatorIntent = DotsIndicatorDefaults.Intent,
        size: DotsIndicatorSize = DotsIndicatorDefaults.Size,
        maxVisibleDots: Int = DotsIndicatorDefaults.MaxVisibleDots,
        animationSpec: FiniteAnimationSpec<Float> = DotsIndicatorDefaults.PositionAnimationSpec,
        enabled: Boolean = true,
    ) {
        AutoDotsIndicator(
            pageCount = pageCount,
            selectedPage = selectedPage,
            interval = interval,
            onPageChange = onPageChange,
            touchExplorationEnabled = rememberTouchExplorationEnabled(),
            modifier = modifier,
            position = position,
            paused = paused,
            loop = loop,
            intent = intent,
            size = size,
            maxVisibleDots = maxVisibleDots,
            animationSpec = animationSpec,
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
    name = "DotsIndicator position halfway",
)
@Composable
internal fun DotsIndicatorPositionPreview() {
    PreviewTheme {
        DotsIndicatorSize.entries.forEach { size ->
            DotsIndicator.Default(pageCount = 5, position = { 0.5f }, size = size)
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
