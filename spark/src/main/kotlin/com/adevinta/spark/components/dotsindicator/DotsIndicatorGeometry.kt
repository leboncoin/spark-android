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
