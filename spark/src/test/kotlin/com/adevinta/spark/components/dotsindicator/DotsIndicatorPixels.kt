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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PixelMap
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.ComposeContentTestRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.Dp
import com.adevinta.spark.PreviewTheme
import org.junit.Assert.assertEquals

/*
 * Pixel helpers shared by the Compose tests of the dots indicator. A test sets its content with
 * [DotsIndicatorTestContent], which fills [ReferenceColors], then reads the dots of a capture as
 * runs of pixels of the same [Kind].
 */

internal const val IndicatorTag = "DotsIndicator"
internal const val Delta = 0.5f
internal val Background = Color.White

/** The colours that [classify] compares a pixel with, as drawn over [Background]. */
internal class ReferenceColors {
    var active: Color = Color.Unspecified
    var inactive: Color = Color.Unspecified

    /** Returns the kind whose reference colour is the nearest to [color]. */
    fun classify(color: Color): Kind = mapOf(
        Kind.Background to Background,
        Kind.Active to active,
        Kind.Inactive to inactive,
    ).minBy { (_, reference) -> distance(reference, color) }.key
}

internal enum class Kind { Background, Active, Inactive }

internal data class Run(val kind: Kind, val start: Int, val length: Int) {
    val centre: Int get() = start + length / 2
}

/**
 * Draws [indicator] on [Background] in the preview theme, and sets [colors] to the colours of the
 * Support intent, with the inactive colour from [DotsIndicatorTokens.inactiveColor].
 * [modifier] applies to the container after its background.
 */
@Composable
internal fun DotsIndicatorTestContent(
    colors: ReferenceColors,
    modifier: Modifier = Modifier,
    indicator: @Composable () -> Unit,
) {
    PreviewTheme {
        val intentColor = DotsIndicatorIntent.Support.color()
        colors.active = intentColor.compositeOver(Background)
        colors.inactive = DotsIndicatorTokens.inactiveColor(intentColor).compositeOver(Background)
        Box(modifier = Modifier.background(Background).then(modifier)) {
            indicator()
        }
    }
}

internal fun ComposeContentTestRule.capture(tag: String = IndicatorTag): PixelMap =
    onNodeWithTag(tag).captureToImage().toPixelMap()

internal fun ComposeContentTestRule.toPx(dp: Dp): Int = with(density) { dp.roundToPx() }

/** Groups the pixels of the centre row into runs of the same kind, from left to right. */
internal fun PixelMap.centreRow(colors: ReferenceColors): List<Run> =
    runs(count = width, colors = colors) { x -> this[x, height / 2] }

/** Returns the runs of the centre row that are dots, from left to right. */
internal fun PixelMap.dots(colors: ReferenceColors): List<Run> = centreRow(colors).filter { it.kind != Kind.Background }

/** Groups the pixels of column [x] into runs of the same kind, from top to bottom. */
internal fun PixelMap.column(x: Int, colors: ReferenceColors): List<Run> =
    runs(count = height, colors = colors) { y -> this[x, y] }

private inline fun runs(count: Int, colors: ReferenceColors, pixel: (Int) -> Color): List<Run> {
    val runs = mutableListOf<Run>()
    for (i in 0 until count) {
        val kind = colors.classify(pixel(i))
        val last = runs.lastOrNull()
        if (last != null && last.kind == kind) {
            runs[runs.lastIndex] = last.copy(length = last.length + 1)
        } else {
            runs += Run(kind = kind, start = i, length = 1)
        }
    }
    return runs
}

internal fun distance(a: Color, b: Color): Float {
    val red = a.red - b.red
    val green = a.green - b.green
    val blue = a.blue - b.blue
    return red * red + green * green + blue * blue
}

/**
 * Fails when the indicator node loses [SemanticsProperties.HideFromAccessibility], when it gets
 * semantic children, or when any node of the tree announces a page or a disabled state.
 */
internal fun ComposeContentTestRule.assertIndicatorIsHiddenFromAccessibility() {
    val indicator = onNodeWithTag(IndicatorTag, useUnmergedTree = true)
    indicator.assert(SemanticsMatcher.keyIsDefined(SemanticsProperties.HideFromAccessibility))
    assertEquals("indicator children", 0, indicator.fetchSemanticsNode().children.size)
    onAllNodes(
        SemanticsMatcher.keyIsDefined(SemanticsProperties.StateDescription) or
            SemanticsMatcher.keyIsDefined(SemanticsProperties.ContentDescription) or
            SemanticsMatcher.keyIsDefined(SemanticsProperties.Disabled),
        useUnmergedTree = true,
    ).assertCountEquals(0)
}
