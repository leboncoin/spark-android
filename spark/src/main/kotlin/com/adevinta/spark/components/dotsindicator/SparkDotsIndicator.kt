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

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.adevinta.spark.tokens.dim2
import com.adevinta.spark.tools.modifiers.sparkUsageOverlay

/**
 * Shared implementation of the [DotsIndicator] variants. It animates the position, resolves the
 * colours, hides the indicator from screen readers, and delegates the drawing to
 * [DotsIndicatorCanvas].
 */
@InternalSparkApi
@Composable
internal fun SparkDotsIndicator(
    pageCount: Int,
    selectedPage: Int,
    modifier: Modifier = Modifier,
    intent: DotsIndicatorIntent = DotsIndicatorIntent.Support,
    size: DotsIndicatorSize = DotsIndicatorSize.Medium,
    enabled: Boolean = true,
) {
    val targetPage = selectedPage.coerceIn(0, (pageCount - 1).coerceAtLeast(0))
    val position by animateFloatAsState(
        targetValue = targetPage.toFloat(),
        animationSpec = DotsIndicatorDefaults.PositionAnimationSpec,
        label = "DotsIndicatorPosition",
    )
    val activeColor = intent.color()
    DotsIndicatorCanvas(
        pageCount = pageCount,
        position = { position },
        size = size,
        activeColor = activeColor,
        inactiveColor = activeColor.dim2,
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
 * The size of the [Canvas] depends only on [pageCount] and [size], so it stays the same while the
 * position animates. The [Canvas] reads [position] in the draw phase only. An animation frame then
 * redraws the dots without a recomposition or a new layout.
 *
 * @param pageCount the number of dots.
 * @param position the integer part is the selected page and the fraction is the progress toward
 * the next page.
 * @param size the [DotsIndicatorSize] that sets the size of every dot and the gap between two dots.
 * @param activeColor the colour of the dot of the selected page.
 * @param inactiveColor the colour of the other dots.
 * @param modifier the [Modifier] to be applied to the [Canvas].
 */
@Composable
internal fun DotsIndicatorCanvas(
    pageCount: Int,
    position: () -> Float,
    size: DotsIndicatorSize,
    activeColor: Color,
    inactiveColor: Color,
    modifier: Modifier = Modifier,
) {
    val dotSize = size.dotSize
    val gap = DotsIndicatorDefaults.gap(size)
    val width = dotsIndicatorWidth(pageCount = pageCount, dotSize = dotSize.value, gap = gap.value).dp
    Canvas(modifier = modifier.size(width = width, height = dotSize)) {
        val dotSizePx = dotSize.toPx()
        val cornerRadius = CornerRadius(dotSizePx / 2f)
        forEachDot(
            pageCount = pageCount,
            position = position(),
            dotSize = dotSizePx,
            gap = gap.toPx(),
            activeColor = activeColor,
            inactiveColor = inactiveColor,
            isRtl = layoutDirection == LayoutDirection.Rtl,
        ) { _, left, dotWidth, color ->
            drawRoundRect(
                color = color,
                topLeft = Offset(x = left, y = 0f),
                size = Size(width = dotWidth, height = dotSizePx),
                cornerRadius = cornerRadius,
            )
        }
    }
}
