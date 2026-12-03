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

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.adevinta.spark.SparkTheme
import com.adevinta.spark.catalog.model.Example
import com.adevinta.spark.catalog.util.SampleSourceUrl
import com.adevinta.spark.components.buttons.Button
import com.adevinta.spark.components.buttons.Tertiary
import com.adevinta.spark.components.dotsindicator.DotsIndicator
import com.adevinta.spark.components.dotsindicator.DotsIndicatorDefaults
import com.adevinta.spark.components.dotsindicator.DotsIndicatorIntent
import com.adevinta.spark.components.dotsindicator.DotsIndicatorLoop
import com.adevinta.spark.components.dotsindicator.DotsIndicatorSize
import com.adevinta.spark.components.spacer.VerticalSpacer
import com.adevinta.spark.components.text.Text
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

private const val DotsIndicatorExampleDescription = "DotsIndicator examples"
private const val DotsIndicatorExampleSourceUrl = "$SampleSourceUrl/DotsIndicatorSamples.kt"
private const val PageCount = 5
private const val JumpPageCount = 7
private const val JumpStep = 3
private const val WindowedPageCount = 20

// A looping pager pretends to have Int.MAX_VALUE pages. It starts on a multiple of the real page
// count near the middle, so the first visible page is page 0 and the user can swipe far in both
// directions.
private const val LoopingVirtualPageCount = Int.MAX_VALUE
private val LoopingInitialPage = loopingInitialPage(PageCount)
private val WindowedInitialPage = loopingInitialPage(WindowedPageCount)

private fun loopingInitialPage(realPageCount: Int): Int =
    LoopingVirtualPageCount / 2 - (LoopingVirtualPageCount / 2).mod(realPageCount)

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
    Example(
        id = "automatic",
        name = "Automatic",
        description = DotsIndicatorExampleDescription,
        sourceUrl = DotsIndicatorExampleSourceUrl,
    ) {
        DotsIndicatorAutomaticExample()
    },
    Example(
        id = "swipe-linked",
        name = "Swipe-linked",
        description = DotsIndicatorExampleDescription,
        sourceUrl = DotsIndicatorExampleSourceUrl,
    ) {
        DotsIndicatorSwipeLinkedExample()
    },
    Example(
        id = "looping",
        name = "Looping pager",
        description = DotsIndicatorExampleDescription,
        sourceUrl = DotsIndicatorExampleSourceUrl,
    ) {
        DotsIndicatorLoopingExample()
    },
    Example(
        id = "jump",
        name = "Pager with jumps",
        description = DotsIndicatorExampleDescription,
        sourceUrl = DotsIndicatorExampleSourceUrl,
    ) {
        DotsIndicatorJumpExample()
    },
    Example(
        id = "windowed",
        name = "Large page count",
        description = DotsIndicatorExampleDescription,
        sourceUrl = DotsIndicatorExampleSourceUrl,
    ) {
        DotsIndicatorWindowedExample()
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

@Composable
private fun ColumnScope.DotsIndicatorAutomaticExample() {
    val pagerState = rememberPagerState(pageCount = { PageCount })
    val scope = rememberCoroutineScope()
    var userPaused by rememberSaveable { mutableStateOf(false) }
    val dragged by pagerState.interactionSource.collectIsDraggedAsState()
    val pressed by pagerState.interactionSource.collectIsPressedAsState()

    HorizontalPager(
        state = pagerState,
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp),
    ) { page ->
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(color = SparkTheme.colors.supportContainer, shape = SparkTheme.shapes.small)
                .semantics { stateDescription = "Page ${page + 1} of $PageCount" },
            contentAlignment = Alignment.Center,
        ) {
            Text(text = "Page ${page + 1}", style = SparkTheme.typography.headline2)
        }
    }
    VerticalSpacer(16.dp)
    DotsIndicator.Auto(
        pageCount = PageCount,
        selectedPage = pagerState.settledPage,
        interval = 3.seconds,
        onPageChange = { scope.launch { pagerState.animateScrollToPage(it) } },
        modifier = Modifier.align(Alignment.CenterHorizontally),
        position = { pagerState.currentPage.mod(PageCount) + pagerState.currentPageOffsetFraction },
        paused = userPaused || dragged || pressed,
        loop = DotsIndicatorLoop.Restart,
    )
    VerticalSpacer(16.dp)
    Button.Tertiary(
        onClick = { userPaused = !userPaused },
        text = if (userPaused) "Play" else "Pause",
    )
}

@Composable
private fun ColumnScope.DotsIndicatorSwipeLinkedExample() {
    val pagerState = rememberPagerState(pageCount = { PageCount })
    ExamplePager(pagerState = pagerState, realPageCount = PageCount)
    VerticalSpacer(16.dp)
    // The position overload of DotsIndicator.Default follows the swipe. The pager has exactly
    // PageCount pages, so the page index needs no mod.
    DotsIndicator.Default(
        pageCount = PageCount,
        position = { pagerState.currentPage + pagerState.currentPageOffsetFraction },
        modifier = Modifier.align(Alignment.CenterHorizontally),
    )
}

@Composable
private fun ColumnScope.DotsIndicatorLoopingExample() {
    val pagerState = rememberPagerState(
        initialPage = LoopingInitialPage,
        pageCount = { LoopingVirtualPageCount },
    )
    ExamplePager(pagerState = pagerState, realPageCount = PageCount)
    VerticalSpacer(16.dp)
    // Reduce the page index with mod before adding the fraction. A Float near Int.MAX_VALUE has no
    // precision left for the fraction.
    DotsIndicator.Default(
        pageCount = PageCount,
        position = { pagerState.currentPage.mod(PageCount) + pagerState.currentPageOffsetFraction },
        modifier = Modifier.align(Alignment.CenterHorizontally),
    )
}

@Composable
private fun ColumnScope.DotsIndicatorJumpExample() {
    val pagerState = rememberPagerState(pageCount = { JumpPageCount })
    val scope = rememberCoroutineScope()
    val position = remember { Animatable(pagerState.currentPage.toFloat()) }
    val isDragged by pagerState.interactionSource.collectIsDraggedAsState()
    LaunchedEffect(pagerState, isDragged) {
        if (isDragged) {
            // While the user drags, the dots follow the finger.
            snapshotFlow { pagerState.currentPage + pagerState.currentPageOffsetFraction }
                .collect { position.snapTo(it) }
        } else {
            // During animateScrollToPage the pager can skip pages, so the raw position can jump.
            // Animate to the target page instead, with the duration and easing of the selectedPage
            // overload of DotsIndicator.Default.
            snapshotFlow { pagerState.targetPage }
                .collectLatest { target ->
                    position.animateTo(
                        targetValue = target.toFloat(),
                        animationSpec = DotsIndicatorDefaults.PositionAnimationSpec,
                    )
                }
        }
    }
    ExamplePager(pagerState = pagerState, realPageCount = JumpPageCount)
    VerticalSpacer(16.dp)
    DotsIndicator.Default(
        pageCount = JumpPageCount,
        position = { position.value },
        modifier = Modifier.align(Alignment.CenterHorizontally),
    )
    VerticalSpacer(16.dp)
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button.Tertiary(
            onClick = {
                scope.launch {
                    pagerState.animateScrollToPage((pagerState.targetPage - JumpStep).coerceAtLeast(0))
                }
            },
            text = "Back $JumpStep pages",
        )
        Button.Tertiary(
            onClick = {
                scope.launch {
                    pagerState.animateScrollToPage(
                        (pagerState.targetPage + JumpStep).coerceAtMost(JumpPageCount - 1),
                    )
                }
            },
            text = "Forward $JumpStep pages",
        )
    }
}

@Composable
private fun ColumnScope.DotsIndicatorWindowedExample() {
    val pagerState = rememberPagerState(
        initialPage = WindowedInitialPage,
        pageCount = { LoopingVirtualPageCount },
    )
    val scope = rememberCoroutineScope()
    // The position counts pages from WindowedInitialPage, so it stays small enough for a Float to
    // keep the fraction. It does not wrap, so a jump from page 19 to page 2 moves forward through
    // the wrap. The indicator maps the position into 0 until WindowedPageCount itself.
    val position = remember { Animatable((pagerState.currentPage - WindowedInitialPage).toFloat()) }
    val isDragged by pagerState.interactionSource.collectIsDraggedAsState()
    LaunchedEffect(pagerState, isDragged) {
        if (isDragged) {
            // While the user drags, the dots follow the finger.
            snapshotFlow {
                (pagerState.currentPage - WindowedInitialPage) + pagerState.currentPageOffsetFraction
            }.collect { position.snapTo(it) }
        } else {
            // During animateScrollToPage the pager can skip pages, so the raw position can jump.
            // Animate to the target page instead, with the duration and easing of the selectedPage
            // overload of DotsIndicator.Default.
            snapshotFlow { pagerState.targetPage }
                .collectLatest { target ->
                    position.animateTo(
                        targetValue = (target - WindowedInitialPage).toFloat(),
                        animationSpec = DotsIndicatorDefaults.PositionAnimationSpec,
                    )
                }
        }
    }
    ExamplePager(pagerState = pagerState, realPageCount = WindowedPageCount)
    VerticalSpacer(16.dp)
    // With more pages than maxVisibleDots, the indicator draws a window of maxVisibleDots dots.
    // The outer dots shrink to half size when more pages are hidden on their side.
    DotsIndicator.Default(
        pageCount = WindowedPageCount,
        position = { position.value },
        modifier = Modifier.align(Alignment.CenterHorizontally),
    )
    VerticalSpacer(16.dp)
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button.Tertiary(
            onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.targetPage - JumpStep) } },
            text = "Back $JumpStep pages",
        )
        Button.Tertiary(
            onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.targetPage + JumpStep) } },
            text = "Forward $JumpStep pages",
        )
    }
}

/**
 * A pager of fixed height, because the examples sit in a vertical scroll. Each page carries its
 * spoken position, because the dots indicator is hidden from screen readers.
 */
@Composable
private fun ExamplePager(
    pagerState: PagerState,
    realPageCount: Int,
    modifier: Modifier = Modifier,
) {
    HorizontalPager(
        state = pagerState,
        modifier = modifier.fillMaxWidth(),
        pageSpacing = 8.dp,
    ) { page ->
        val label = "Page ${page.mod(realPageCount) + 1} of $realPageCount"
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(color = SparkTheme.colors.mainContainer, shape = SparkTheme.shapes.medium)
                .semantics { stateDescription = label },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = label,
                style = SparkTheme.typography.headline2,
                color = SparkTheme.colors.onMainContainer,
            )
        }
    }
}
