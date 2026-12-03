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

import androidx.compose.ui.util.lerp
import com.adevinta.spark.components.dotsindicator.DotsIndicatorTokens.EdgeDotScale
import kotlin.math.min

/**
 * Throws an [IllegalArgumentException] when [maxVisibleDots] is less than 3 or even. The window
 * needs a centre slot for the active dot and one outer slot on each side.
 */
internal fun requireValidMaxVisibleDots(maxVisibleDots: Int) {
    require(maxVisibleDots >= 3 && maxVisibleDots % 2 == 1) {
        "maxVisibleDots must be an odd number of at least 3, but was $maxVisibleDots"
    }
}

/**
 * The progress through the wrap segment `(pageCount - 1, pageCount)` at which the window start
 * jumps from the end window to the start window, and every dot has faded to 0.
 */
private const val WrapMidpoint = 0.5f

/**
 * Returns how far [position] is past the last page, toward the wrap back to page 0. The value is
 * in `(0, 1)` inside the wrap segment `(pageCount - 1, pageCount)` and 0 or less before it.
 */
private fun dotsIndicatorWrapProgress(position: Float, pageCount: Int): Float = position - (pageCount - 1)

/**
 * Returns the index of the first page in the window of [maxVisibleDots] slots, as a fraction while
 * the window slides.
 *
 * [position] must be in `0 until pageCount`, wrapped by the caller with a floor modulo. Up to the
 * last page, the window keeps the active dot in the centre slot, clamped so that the window stays
 * inside the row: the first dots show at the start and the last dots at the end. The start is then
 * continuous in [position].
 *
 * The wrap segment `(pageCount - 1, pageCount)` is the only discontinuity. The start stays on the
 * end window for the first half of the segment and moves to 0 for the second half. The window
 * does not slide across the row, because [dotsIndicatorDotScale] fades every dot to 0 at the
 * middle of the segment.
 *
 * Returns 0 when [pageCount] is [maxVisibleDots] or less. This function allocates nothing, so the
 * draw phase can call it on every frame.
 */
internal fun dotsIndicatorWindowStart(position: Float, pageCount: Int, maxVisibleDots: Int): Float {
    if (pageCount <= maxVisibleDots) return 0f
    val lastStart = (pageCount - maxVisibleDots).toFloat()
    val wrapProgress = dotsIndicatorWrapProgress(position = position, pageCount = pageCount)
    if (wrapProgress > 0f) return if (wrapProgress < WrapMidpoint) lastStart else 0f
    return (position - (maxVisibleDots - 1) / 2).coerceIn(0f, lastStart)
}

/**
 * Returns the scale of dot [index] at [position], as a multiple of [DotsIndicatorSize.dotSize].
 *
 * [position] must be in `0 until pageCount`, as for [dotsIndicatorWindowStart]. A dot in an inner
 * slot has a scale of 1. A dot in an outer slot has a scale of [EdgeDotScale] when pages are hidden
 * on its side, and 1 otherwise, so page 0 and page `pageCount - 1` never shrink inside the window.
 * Between an outer and an inner slot, the scale is linear. A dot that enters or leaves the window
 * grows or shrinks linearly between 0 and the outer scale over one slot. While the window slides
 * by less than one page from the first or the last window, the outer scale moves linearly between
 * 1 and [EdgeDotScale]. No dot then jumps in size when the position changes.
 *
 * Inside the wrap segment `(pageCount - 1, pageCount)`, every dot of the end window shrinks to 0
 * over the first half of the segment, and every dot of the start window grows from 0 over the
 * second half, in the same slots.
 *
 * Returns 1 for every dot when [pageCount] is [maxVisibleDots] or less. This function allocates
 * nothing, so the draw phase can call it on every frame.
 */
internal fun dotsIndicatorDotScale(index: Int, position: Float, pageCount: Int, maxVisibleDots: Int): Float {
    if (pageCount <= maxVisibleDots) return 1f
    val windowStart = dotsIndicatorWindowStart(
        position = position,
        pageCount = pageCount,
        maxVisibleDots = maxVisibleDots,
    )
    val hiddenAfter = pageCount - maxVisibleDots - windowStart
    val startEdgeScale = lerp(1f, EdgeDotScale, min(windowStart, 1f))
    val endEdgeScale = lerp(1f, EdgeDotScale, min(hiddenAfter, 1f))
    val slot = index - windowStart
    val lastSlot = (maxVisibleDots - 1).toFloat()
    val scale = when {
        slot <= -1f || slot >= lastSlot + 1f -> 0f
        slot < 0f -> lerp(0f, startEdgeScale, slot + 1f)
        slot < 1f -> lerp(startEdgeScale, 1f, slot)
        slot <= lastSlot - 1f -> 1f
        slot <= lastSlot -> lerp(1f, endEdgeScale, slot - (lastSlot - 1f))
        else -> lerp(endEdgeScale, 0f, slot - lastSlot)
    }
    val wrapProgress = dotsIndicatorWrapProgress(position = position, pageCount = pageCount).coerceIn(0f, 1f)
    val wrapFade = if (wrapProgress < WrapMidpoint) 1f - 2f * wrapProgress else 2f * wrapProgress - 1f
    return scale * wrapFade
}
