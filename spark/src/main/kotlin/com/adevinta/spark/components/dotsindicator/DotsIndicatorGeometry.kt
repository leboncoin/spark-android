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

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.util.lerp
import com.adevinta.spark.components.dotsindicator.DotsIndicatorTokens.ActiveDotWidthRatio
import kotlin.math.abs
import kotlin.math.min

/**
 * Returns the total width of the indicator for [pageCount] dots.
 *
 * The width does not depend on the position. The dots always share one extra width of
 * `(ActiveDotWidthRatio - 1) * dotSize`, also when two dots split it during a transition. The
 * measured size then stays the same while the position animates.
 *
 * Returns 0 when [pageCount] is 0 or less.
 */
internal fun dotsIndicatorWidth(pageCount: Int, dotSize: Float, gap: Float): Float {
    if (pageCount <= 0) return 0f
    return (pageCount + ActiveDotWidthRatio - 1f) * dotSize + (pageCount - 1) * gap
}

/**
 * Returns how close dot [index] is to the active state, from 0 (inactive) to 1 (active).
 *
 * The integer part of [position] is the page and the fraction is the progress toward the next
 * page. The distance between [position] and [index] is circular in [pageCount], so the last dot
 * moves toward dot 0. For example, with 5 pages, position 4.7 and position -0.3 both give dot 0 a
 * progress of 0.7 and dot 4 a progress of 0.3.
 *
 * Returns 1 when [pageCount] is 1 or less, so a fractional position does not shrink the only dot.
 */
internal fun dotsIndicatorDotProgress(position: Float, index: Int, pageCount: Int): Float {
    if (pageCount <= 1) return 1f
    val count = pageCount.toFloat()
    val distance = abs(position - index).mod(count)
    return (1f - min(distance, count - distance)).coerceIn(0f, 1f)
}

/**
 * Returns the width of one dot for its [progress] toward the active state.
 */
internal fun dotsIndicatorDotWidth(dotSize: Float, progress: Float): Float =
    lerp(dotSize, ActiveDotWidthRatio * dotSize, progress)

/**
 * Calls [block] once for each dot, in index order, with the geometry and the colour of the dot.
 *
 * This function is the single source of the per-dot geometry. The draw phase calls it on every
 * frame, so it is inline and allocates no object per dot.
 *
 * Every dot is [dotSize] high and has a corner radius of half [dotSize]. Only the width and the
 * colour change with [position]. The function maps [position] into `0 until pageCount` with a
 * floor modulo, so `pageCount - 0.5` and `-0.5` draw the same image. It treats a position that is
 * not finite as 0. It calls [block] for no dot when [pageCount] is 0 or less.
 *
 * When [isRtl] is true, the x axis is mirrored, so dot 0 sits at the right edge.
 *
 * @param pageCount the number of dots.
 * @param position the integer part is the selected page and the fraction is the progress toward
 * the next page.
 * @param dotSize the height of every dot and the width of an inactive dot, in pixels.
 * @param gap the space between two dots, in pixels.
 * @param activeColor the colour of a fully active dot.
 * @param inactiveColor the colour of a fully inactive dot.
 * @param isRtl whether the layout direction is right-to-left.
 * @param block receives the dot index, the left edge and the width in pixels, and the colour.
 */
internal inline fun forEachDot(
    pageCount: Int,
    position: Float,
    dotSize: Float,
    gap: Float,
    activeColor: Color,
    inactiveColor: Color,
    isRtl: Boolean,
    block: (index: Int, left: Float, width: Float, color: Color) -> Unit,
) {
    if (pageCount <= 0) return
    // NaN.mod(n) is NaN, so check isFinite before the modulo.
    val wrappedPosition = if (position.isFinite()) position.mod(pageCount.toFloat()) else 0f
    val totalWidth = dotsIndicatorWidth(pageCount = pageCount, dotSize = dotSize, gap = gap)
    var ltrLeft = 0f
    for (index in 0 until pageCount) {
        val progress = dotsIndicatorDotProgress(
            position = wrappedPosition,
            index = index,
            pageCount = pageCount,
        )
        val width = dotsIndicatorDotWidth(dotSize = dotSize, progress = progress)
        val left = if (isRtl) totalWidth - ltrLeft - width else ltrLeft
        block(index, left, width, lerp(inactiveColor, activeColor, progress))
        ltrLeft += width + gap
    }
}

/**
 * Calls [block] once for each visible dot, in index order, with the bounds and the colour of the
 * dot. The draw phase calls it on every frame, so it is inline and allocates no object per dot.
 *
 * When [pageCount] is [maxVisibleDots] or less, it draws every dot as [forEachDot] does, at the
 * full [dotSize] height.
 *
 * Otherwise, only a window of [maxVisibleDots] slots is visible, and the total width is
 * [dotsIndicatorWidth] of [maxVisibleDots] dots. The function maps [position] into
 * `0 until pageCount` with a floor modulo, and takes the window start from
 * [dotsIndicatorWindowStart]. It calls [block] for the dots in the window and for the dot that
 * enters or leaves it. Each slot has the width of [forEachDot], so the active width rule and the
 * colour interpolation do not change. [dotsIndicatorDotScale] scales the width and the height of
 * each dot, centred in its slot. A dot with a scale of 0 is not drawn.
 *
 * The function keeps every dot inside `0..totalWidth`. A dot that enters or leaves the window
 * stays at the edge while it grows or shrinks, so the [androidx.compose.foundation.Canvas] needs
 * no clip.
 *
 * When [isRtl] is true, the x axis is mirrored, so dot 0 sits at the right edge.
 *
 * @param pageCount the number of pages.
 * @param maxVisibleDots the number of slots in the window, an odd number of at least 3.
 * @param position the integer part is the selected page and the fraction is the progress toward
 * the next page.
 * @param dotSize the height of an unscaled dot and the width of an unscaled inactive dot, in pixels.
 * @param gap the space between two slots, in pixels.
 * @param activeColor the colour of a fully active dot.
 * @param inactiveColor the colour of a fully inactive dot.
 * @param isRtl whether the layout direction is right-to-left.
 * @param block receives the dot index, the left edge, the top edge, the width and the height in
 * pixels, and the colour.
 */
internal inline fun forEachVisibleDot(
    pageCount: Int,
    maxVisibleDots: Int,
    position: Float,
    dotSize: Float,
    gap: Float,
    activeColor: Color,
    inactiveColor: Color,
    isRtl: Boolean,
    block: (index: Int, left: Float, top: Float, width: Float, height: Float, color: Color) -> Unit,
) {
    if (pageCount <= maxVisibleDots) {
        forEachDot(
            pageCount = pageCount,
            position = position,
            dotSize = dotSize,
            gap = gap,
            activeColor = activeColor,
            inactiveColor = inactiveColor,
            isRtl = isRtl,
        ) { index, left, width, color ->
            block(index, left, 0f, width, dotSize, color)
        }
        return
    }
    // NaN.mod(n) is NaN, so check isFinite before the modulo.
    val wrappedPosition = if (position.isFinite()) position.mod(pageCount.toFloat()) else 0f
    val totalWidth = dotsIndicatorWidth(pageCount = maxVisibleDots, dotSize = dotSize, gap = gap)
    val windowStart = dotsIndicatorWindowStart(
        position = wrappedPosition,
        pageCount = pageCount,
        maxVisibleDots = maxVisibleDots,
    )
    // The window start is never negative, so toInt is the floor.
    val firstIndex = windowStart.toInt()
    val firstFraction = windowStart - firstIndex
    val lastIndex = min(pageCount - 1, firstIndex + maxVisibleDots)
    var slotLeft = 0f
    for (index in firstIndex..lastIndex) {
        val progress = dotsIndicatorDotProgress(
            position = wrappedPosition,
            index = index,
            pageCount = pageCount,
        )
        val slotWidth = dotsIndicatorDotWidth(dotSize = dotSize, progress = progress)
        // The first slot is the part of the window that has slid out.
        if (index == firstIndex) slotLeft = -firstFraction * (slotWidth + gap)
        val scale = dotsIndicatorDotScale(
            index = index,
            position = wrappedPosition,
            pageCount = pageCount,
            maxVisibleDots = maxVisibleDots,
        )
        if (scale > 0f) {
            val width = slotWidth * scale
            val height = dotSize * scale
            val ltrLeft = (slotLeft + (slotWidth - width) / 2f).coerceIn(0f, totalWidth - width)
            val left = if (isRtl) totalWidth - ltrLeft - width else ltrLeft
            block(index, left, (dotSize - height) / 2f, width, height, lerp(inactiveColor, activeColor, progress))
        }
        slotLeft += slotWidth + gap
    }
}
