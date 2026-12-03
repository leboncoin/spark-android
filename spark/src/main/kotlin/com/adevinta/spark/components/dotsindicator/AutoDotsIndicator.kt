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

import android.view.accessibility.AccessibilityManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.adevinta.spark.InternalSparkApi
import kotlinx.coroutines.delay
import kotlin.time.Duration

/**
 * The next page that [DotsIndicator.Auto] requests, and the direction of travel after it.
 */
internal data class AutoStep(val page: Int, val forward: Boolean)

/**
 * Computes the page that follows [selectedPage] for the [loop] mode. The function clamps
 * [selectedPage] into `0 until pageCount` first. [forward] is the current direction, which only
 * [DotsIndicatorLoop.Reverse] uses.
 *
 * Returns null when no further call must happen: [DotsIndicatorLoop.Stop] on the last page, or a
 * [pageCount] of 1 or less.
 */
internal fun nextAutoStep(
    selectedPage: Int,
    pageCount: Int,
    loop: DotsIndicatorLoop,
    forward: Boolean,
): AutoStep? {
    if (pageCount <= 1) return null
    val last = pageCount - 1
    val page = selectedPage.coerceIn(0, last)
    return when (loop) {
        DotsIndicatorLoop.Restart -> AutoStep(page = if (page < last) page + 1 else 0, forward = true)

        DotsIndicatorLoop.Stop -> if (page < last) AutoStep(page = page + 1, forward = true) else null

        DotsIndicatorLoop.Reverse -> when {
            forward && page < last -> AutoStep(page = page + 1, forward = true)
            forward -> AutoStep(page = last - 1, forward = false)
            page > 0 -> AutoStep(page = page - 1, forward = false)
            else -> AutoStep(page = 1, forward = true)
        }
    }
}

/**
 * Implementation of [DotsIndicator.Auto]. [touchExplorationEnabled] is a parameter so that tests
 * can set it without the system accessibility service.
 *
 * The timer restarts on every change of [selectedPage], [interval], [paused], [enabled], [loop],
 * [touchExplorationEnabled], or the lifecycle. It runs only while the lifecycle is at least
 * [Lifecycle.State.RESUMED]. A change of [pageCount] or [position] does not restart it. After it
 * calls [onPageChange], a lifecycle move does not restart it until one of these keys changes.
 *
 * When [position] is not null, the dots draw it, and [selectedPage] drives only the timer. When it
 * is null, the dots animate to [selectedPage].
 */
@InternalSparkApi
@Composable
internal fun AutoDotsIndicator(
    pageCount: Int,
    selectedPage: Int,
    interval: Duration,
    onPageChange: (Int) -> Unit,
    touchExplorationEnabled: Boolean,
    modifier: Modifier = Modifier,
    position: (() -> Float)? = null,
    paused: Boolean = false,
    loop: DotsIndicatorLoop = DotsIndicatorDefaults.Loop,
    intent: DotsIndicatorIntent = DotsIndicatorDefaults.Intent,
    size: DotsIndicatorSize = DotsIndicatorDefaults.Size,
    maxVisibleDots: Int = DotsIndicatorTokens.DefaultMaxVisibleDots,
    enabled: Boolean = true,
) {
    require(interval > Duration.ZERO) { "interval must be positive, but was $interval" }

    val currentOnPageChange by rememberUpdatedState(onPageChange)
    val currentPageCount by rememberUpdatedState(pageCount)
    var forward by remember { mutableStateOf(true) }
    val lifecycle = LocalLifecycleOwner.current.lifecycle

    LaunchedEffect(selectedPage, interval, paused, enabled, loop, touchExplorationEnabled, lifecycle) {
        if (paused || !enabled || touchExplorationEnabled) return@LaunchedEffect
        // When the caller ignores the call, a lifecycle move must not call again for the same page.
        var called = false
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            if (called) return@repeatOnLifecycle
            delay(interval)
            // Read pageCount at fire time, so that a count change keeps the requested page in range.
            val step = nextAutoStep(selectedPage, currentPageCount, loop, forward) ?: return@repeatOnLifecycle
            forward = step.forward
            called = true
            currentOnPageChange(step.page)
        }
    }

    if (position != null) {
        // Pass the lambda through unread, so that the dots read it in the draw phase only.
        DotsIndicator.Default(
            pageCount = pageCount,
            position = position,
            modifier = modifier,
            intent = intent,
            size = size,
            maxVisibleDots = maxVisibleDots,
            enabled = enabled,
        )
    } else {
        DotsIndicator.Default(
            pageCount = pageCount,
            selectedPage = selectedPage,
            modifier = modifier,
            intent = intent,
            size = size,
            maxVisibleDots = maxVisibleDots,
            enabled = enabled,
        )
    }
}

/**
 * Returns whether the system touch exploration is on, such as when TalkBack runs, and updates when
 * the state changes. Returns false when the accessibility service is not available.
 */
@Composable
internal fun rememberTouchExplorationEnabled(): Boolean {
    val context = LocalContext.current
    val manager = remember(context) { context.getSystemService(AccessibilityManager::class.java) }
    var enabled by remember(manager) { mutableStateOf(manager?.isTouchExplorationEnabled == true) }
    DisposableEffect(manager) {
        if (manager == null) return@DisposableEffect onDispose {}
        val listener = AccessibilityManager.TouchExplorationStateChangeListener { enabled = it }
        manager.addTouchExplorationStateChangeListener(listener)
        // The state can change between composition and the registration of the listener.
        enabled = manager.isTouchExplorationEnabled
        onDispose { manager.removeTouchExplorationStateChangeListener(listener) }
    }
    return enabled
}
