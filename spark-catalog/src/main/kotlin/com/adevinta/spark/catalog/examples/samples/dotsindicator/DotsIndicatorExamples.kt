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
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.collectIsDraggedAsState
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
import androidx.compose.runtime.State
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.adevinta.spark.SparkTheme
import com.adevinta.spark.catalog.model.Example
import com.adevinta.spark.catalog.ui.ButtonGroup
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
import com.adevinta.spark.components.toggles.SwitchLabelled
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.ImmutableMap
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.persistentMapOf
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

private const val DotsIndicatorExampleDescription = "DotsIndicator examples"
private const val DotsIndicatorExampleSourceUrl = "$SampleSourceUrl/dotsindicator/DotsIndicatorExamples.kt"
private const val PageCount = 5
private const val JumpPageCount = 7
private const val JumpStep = 3
private const val WindowedPageCount = 20

// A looping pager has Int.MAX_VALUE virtual pages. It starts on a multiple of the real page count
// near the middle, so the first page shown is page 0 and the user can swipe far in both directions.
private const val LoopingVirtualPageCount = Int.MAX_VALUE
private val LoopingInitialPage = loopingInitialPage(PageCount)
private val WindowedInitialPage = loopingInitialPage(WindowedPageCount)

/** Returns the page at or below the middle of the virtual range that shows real page 0. */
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
    Example(
        id = "custom",
        name = "Custom options",
        description = DotsIndicatorExampleDescription,
        sourceUrl = DotsIndicatorExampleSourceUrl,
    ) {
        DotsIndicatorCustomExample()
    },
)

private val MaxVisibleDotsOptions = persistentListOf("3", "5", "7")

// spring() with no bounce does not overshoot, so the position never draws near the other end of
// the row.
private val AnimationSpecOptions: ImmutableMap<String, FiniteAnimationSpec<Float>> = persistentMapOf(
    "Default" to DotsIndicatorDefaults.PositionAnimationSpec,
    "Tween 600 ms" to tween(durationMillis = 600),
    "Spring" to spring(dampingRatio = Spring.DampingRatioNoBouncy),
)
private val AnimationSpecLabels = AnimationSpecOptions.keys.toPersistentList()

/**
 * The selectedPage overload of DotsIndicator.Default with 20 pages, so the indicator draws a
 * window.
 */
@Composable
private fun ColumnScope.DotsIndicatorCustomExample() {
    var selectedPage by rememberSaveable { mutableIntStateOf(0) }
    var maxVisibleDots by rememberSaveable { mutableIntStateOf(5) }
    // The label is saved, not the spec, because an animation spec is not saveable.
    var animationSpecLabel by rememberSaveable { mutableStateOf(AnimationSpecLabels.first()) }
    var enabled by rememberSaveable { mutableStateOf(true) }

    DotsIndicator.Default(
        pageCount = WindowedPageCount,
        selectedPage = selectedPage,
        modifier = Modifier.align(Alignment.CenterHorizontally),
        maxVisibleDots = maxVisibleDots,
        animationSpec = AnimationSpecOptions.getValue(animationSpecLabel),
        enabled = enabled,
    )
    VerticalSpacer(16.dp)
    // The index wraps, so a step from the last page to page 0 animates across the end of the row.
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button.Tertiary(
            onClick = { selectedPage = (selectedPage - 1).mod(WindowedPageCount) },
            text = "Previous page",
        )
        Button.Tertiary(
            onClick = { selectedPage = (selectedPage + 1).mod(WindowedPageCount) },
            text = "Next page",
        )
    }
    VerticalSpacer(16.dp)
    ButtonGroup(
        title = "Max visible dots",
        selectedOption = "$maxVisibleDots",
        onOptionSelect = { maxVisibleDots = it.toInt() },
        options = MaxVisibleDotsOptions,
        modifier = Modifier.fillMaxWidth(),
    )
    ButtonGroup(
        title = "Animation spec",
        selectedOption = animationSpecLabel,
        onOptionSelect = { animationSpecLabel = it },
        options = AnimationSpecLabels,
        modifier = Modifier.fillMaxWidth(),
    )
    SwitchLabelled(checked = enabled, onCheckedChange = { enabled = it }) {
        Text(text = "Enabled")
    }
}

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
    DotsIndicatorIntent.entries.forEach { intent ->
        Text(text = intent.name, style = SparkTheme.typography.headline2)
        VerticalSpacer(8.dp)
        DotsIndicatorContrastContainer(intent = intent) {
            DotsIndicator.Default(pageCount = PageCount, selectedPage = 1, intent = intent)
        }
        VerticalSpacer(16.dp)
    }
}

/**
 * For the Surface intent, the box fills with the support colour, because the catalog background is
 * the surface colour and the Surface dots would not show on it. For other intents the box is
 * transparent, so the layout does not move when the intent changes. The configurator uses it too.
 */
@Composable
internal fun DotsIndicatorContrastContainer(
    intent: DotsIndicatorIntent,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val color = if (intent == DotsIndicatorIntent.Surface) SparkTheme.colors.support else Color.Transparent
    Box(
        modifier = modifier
            .background(color = color, shape = SparkTheme.shapes.small)
            .padding(16.dp),
    ) {
        content()
    }
}

@Composable
private fun ColumnScope.DotsIndicatorAutomaticExample() {
    val pagerState = rememberPagerState(pageCount = { PageCount })
    val scope = rememberCoroutineScope()
    var userPaused by rememberSaveable { mutableStateOf(false) }
    val dragged by pagerState.interactionSource.collectIsDraggedAsState()

    ExamplePager(pagerState = pagerState, realPageCount = PageCount)
    VerticalSpacer(16.dp)
    // settledPage restarts the timer only when a scroll ends, and position makes the dots follow
    // the swipe. A drag pauses the timer. The interactionSource of the pager receives only drags,
    // so collectIsPressedAsState() on it never fires. isScrollInProgress would not work for the
    // pause, because the automatic scroll sets it too. The Pause button is the visible control that
    // WCAG 2.2.2 requires.
    DotsIndicator.Auto(
        pageCount = PageCount,
        selectedPage = pagerState.settledPage,
        interval = 3.seconds,
        onPageChange = { scope.launch { pagerState.animateScrollToPage(it) } },
        modifier = Modifier.align(Alignment.CenterHorizontally),
        position = { pagerState.currentPage.mod(PageCount) + pagerState.currentPageOffsetFraction },
        paused = userPaused || dragged,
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
    // The pager has exactly PageCount pages, so the page index needs no mod.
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
    val position = rememberJumpAwarePosition(pagerState)
    ExamplePager(pagerState = pagerState, realPageCount = JumpPageCount)
    VerticalSpacer(16.dp)
    DotsIndicator.Default(
        pageCount = JumpPageCount,
        position = { position.value },
        modifier = Modifier.align(Alignment.CenterHorizontally),
    )
    VerticalSpacer(16.dp)
    // The jump starts from targetPage, so a tap during an animation adds to the pending jump.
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
    // keep the fraction. It does not wrap, so a jump from page 19 to page 2 animates forward through
    // the wrap, not backwards across every dot. The indicator maps the position into
    // 0 until WindowedPageCount itself.
    val position = rememberJumpAwarePosition(pagerState, originPage = WindowedInitialPage)
    ExamplePager(pagerState = pagerState, realPageCount = WindowedPageCount)
    VerticalSpacer(16.dp)
    DotsIndicator.Default(
        pageCount = WindowedPageCount,
        position = { position.value },
        modifier = Modifier.align(Alignment.CenterHorizontally),
    )
    VerticalSpacer(16.dp)
    // The pager has Int.MAX_VALUE pages, so the targets need no clamping.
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
 * The pager position in pages, counted from [originPage], for the position overload of
 * DotsIndicator.Default. Unlike the raw pager position, it does not jump when animateScrollToPage
 * skips pages. A looping pager passes its initial page as [originPage], so the value stays small.
 */
@Composable
private fun rememberJumpAwarePosition(pagerState: PagerState, originPage: Int = 0): State<Float> {
    val position = remember(pagerState, originPage) { Animatable((pagerState.currentPage - originPage).toFloat()) }
    val isDragged by pagerState.interactionSource.collectIsDraggedAsState()
    LaunchedEffect(pagerState, originPage, isDragged) {
        if (isDragged) {
            // While the user drags, the dots follow the finger. The position snaps, because an
            // animation would lag behind the gesture.
            snapshotFlow { (pagerState.currentPage - originPage) + pagerState.currentPageOffsetFraction }
                .collect { position.snapTo(it) }
        } else {
            // During animateScrollToPage the pager can skip pages, so the raw position can jump.
            // Animate to the target page instead, with the duration and easing of the selectedPage
            // overload of DotsIndicator.Default.
            snapshotFlow { pagerState.targetPage }
                .collectLatest { target ->
                    position.animateTo(
                        targetValue = (target - originPage).toFloat(),
                        animationSpec = DotsIndicatorDefaults.PositionAnimationSpec,
                    )
                }
        }
    }
    return position.asState()
}

/**
 * A pager of fixed height, because the examples sit in a vertical scroll. Each page carries its
 * spoken position, because the dots indicator is hidden from screen readers. A looping pager has
 * more pages than [realPageCount], so the labels count modulo [realPageCount].
 */
@Composable
private fun ExamplePager(
    pagerState: PagerState,
    realPageCount: Int,
) {
    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxWidth(),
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
