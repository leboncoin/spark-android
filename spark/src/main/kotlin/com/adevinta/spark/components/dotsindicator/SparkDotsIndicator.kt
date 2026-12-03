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

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.adevinta.spark.InternalSparkApi
import com.adevinta.spark.tools.modifiers.sparkUsageOverlay
import kotlin.math.min
import kotlin.math.roundToInt

/**
 * Shared implementation of the [DotsIndicator] variants. It checks [maxVisibleDots], resolves the
 * colours, hides the indicator from screen readers, and delegates the drawing to
 * [DotsIndicatorCanvas].
 *
 * @param position the integer part is the selected page and the fraction is the progress toward
 * the next page. Only the draw phase reads it, so a new value redraws the dots without a
 * recomposition.
 * @param maxVisibleDots the number of dots in the window. It must be an odd number of at least 3,
 * or the function throws an [IllegalArgumentException].
 */
@InternalSparkApi
@Composable
internal fun SparkDotsIndicator(
    pageCount: Int,
    position: () -> Float,
    intent: DotsIndicatorIntent,
    size: DotsIndicatorSize,
    maxVisibleDots: Int,
    enabled: Boolean,
    modifier: Modifier = Modifier,
) {
    requireValidMaxVisibleDots(maxVisibleDots)
    val activeColor = intent.color()
    DotsIndicatorCanvas(
        pageCount = pageCount,
        position = position,
        size = size,
        maxVisibleDots = maxVisibleDots,
        activeColor = activeColor,
        inactiveColor = DotsIndicatorTokens.inactiveColor(activeColor),
        modifier = modifier
            .sparkUsageOverlay()
            // The indicator is purely visual. The pages that it indicates carry the spoken position.
            .semantics { hideFromAccessibility() }
            .then(if (enabled) Modifier else Modifier.alpha(DotsIndicatorTokens.disabledAlpha)),
    )
}

/**
 * Draws the dots in a single [Canvas].
 *
 * The size of the [Canvas] depends only on [pageCount], [maxVisibleDots] and [size], so it stays
 * the same while the position animates and while the window slides. The [Canvas] reads [position]
 * in the draw phase only. An animation frame then redraws the dots without a recomposition or a
 * new layout. Every dot stays inside the bounds of the [Canvas], so it needs no clip.
 *
 * @param pageCount the number of pages.
 * @param position the integer part is the selected page and the fraction is the progress toward
 * the next page.
 * @param size the [DotsIndicatorSize] that sets the size of every dot and the gap between two dots.
 * @param maxVisibleDots the number of dots in the window when [pageCount] is larger.
 * @param activeColor the colour of the dot of the selected page.
 * @param inactiveColor the colour of the other dots.
 * @param modifier the [Modifier] to be applied to the [Canvas].
 */
@Composable
internal fun DotsIndicatorCanvas(
    pageCount: Int,
    position: () -> Float,
    size: DotsIndicatorSize,
    maxVisibleDots: Int,
    activeColor: Color,
    inactiveColor: Color,
    modifier: Modifier = Modifier,
) {
    val dotSize = size.dotSize
    val gap = size.gap
    val width = dotsIndicatorWidth(
        pageCount = min(pageCount, maxVisibleDots),
        dotSize = dotSize.value,
        gap = gap.value,
    ).dp
    Canvas(modifier = modifier.size(width = width, height = dotSize)) {
        forEachVisibleDot(
            pageCount = pageCount,
            maxVisibleDots = maxVisibleDots,
            position = position(),
            dotSize = dotSize.toPx(),
            gap = gap.toPx(),
            activeColor = activeColor,
            inactiveColor = inactiveColor,
            isRtl = layoutDirection == LayoutDirection.Rtl,
        ) { _, left, top, dotWidth, dotHeight, color ->
            drawRoundRect(
                color = color,
                topLeft = Offset(x = left, y = top),
                size = Size(width = dotWidth, height = dotHeight),
                cornerRadius = CornerRadius(dotHeight / 2f),
            )
        }
    }
}

/**
 * Animates this position to [page] with [animationSpec], and wraps across the end of the row
 * when the indicator is [windowed].
 *
 * The position first snaps into `0 until pageCount` with a floor modulo. The draw phase applies the
 * same modulo, so the snap draws the same image. After a change of [pageCount], the position then
 * starts inside the new range and does not loop the row on its way to [page].
 *
 * When [windowed] is false, the position animates linearly to [page], as before the window.
 *
 * When [windowed] is true, a change from the last page to page 0 animates through the wrap segment
 * `(pageCount - 1, pageCount)` and then snaps to 0. A change from page 0 to the last page snaps to
 * `pageCount` first and animates back through the segment. The draw phase maps the position into
 * `0 until pageCount` with a floor modulo, so both snaps draw the same image, and the window fades
 * in place instead of sliding across the row. When an earlier wrap stops inside the segment, the
 * next change takes the shorter of the two paths out of it. Every other change animates linearly,
 * so a jump of several pages does not reverse its direction.
 *
 * This state is the position only. The window start comes from the position in the draw phase.
 */
internal suspend fun Animatable<Float, AnimationVector1D>.animateToDotsIndicatorPage(
    page: Int,
    pageCount: Int,
    windowed: Boolean,
    animationSpec: AnimationSpec<Float>,
) {
    val target = page.toFloat()
    val previousTarget = targetValue
    if (pageCount > 0) {
        val normalised = value.mod(pageCount.toFloat())
        if (normalised != value) snapTo(normalised)
    }
    if (!windowed || pageCount <= 1) {
        animateTo(target, animationSpec)
        return
    }
    val count = pageCount.toFloat()
    val last = pageCount - 1
    val previousPage = previousTarget.roundToInt().mod(pageCount)
    val current = value
    val wraps = (previousPage == last && page == 0) || (previousPage == 0 && page == last) || current > last
    when {
        !wraps -> animateTo(target, animationSpec)

        target < current && target + count - current < current - target -> {
            animateTo(target + count, animationSpec)
            snapTo(target)
        }

        target > current && current + count - target < target - current -> {
            snapTo(current + count)
            animateTo(target, animationSpec)
        }

        else -> animateTo(target, animationSpec)
    }
}
