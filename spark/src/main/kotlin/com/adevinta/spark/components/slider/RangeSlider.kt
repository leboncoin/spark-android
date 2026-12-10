/*
 * Copyright (c) 2023 Adevinta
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
package com.adevinta.spark.components.slider

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.RangeSliderState
import androidx.compose.material3.rememberRangeSliderState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.adevinta.spark.InternalSparkApi
import com.adevinta.spark.PreviewTheme
import com.adevinta.spark.tools.modifiers.sparkUsageOverlay
import androidx.compose.material3.RangeSlider as MaterialRangeSlider

@Suppress("MaterialComposableHasSparkReplacement") // We're wrapping the material component
@OptIn(ExperimentalMaterial3Api::class)
@InternalSparkApi
@Composable
internal fun SparkRangeSlider(
    state: RangeSliderState,
    intent: SliderIntent,
    onValueChange: (ClosedFloatingPointRange<Float>) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    rounded: Boolean = false,
    onValueChangeFinished: (() -> Unit)? = null,
    startInteractionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    endInteractionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    startHandle: @Composable (RangeSliderState) -> Unit = remember(startInteractionSource, enabled, intent) {
        {
            Handle(
                interactionSource = startInteractionSource,
                intent = intent,
                enabled = enabled,
            )
        }
    },
    endHandle: @Composable (RangeSliderState) -> Unit = remember(endInteractionSource, enabled, intent) {
        {
            Handle(
                interactionSource = endInteractionSource,
                intent = intent,
                enabled = enabled,
            )
        }
    },
    track: @Composable (RangeSliderState) -> Unit = remember(enabled, rounded, intent) {
        { rangeSliderState ->
            Track(
                intent = intent,
                enabled = enabled,
                rounded = rounded,
                rangeSliderState = rangeSliderState,
            )
        }
    },
) {
    MaterialRangeSlider(
        state = state,
        onValueChange = onValueChange,
        modifier = modifier.sparkUsageOverlay(),
        enabled = enabled,
        onValueChangeFinished = onValueChangeFinished,
        startThumbInteractionSource = startInteractionSource,
        endThumbInteractionSource = endInteractionSource,
        startThumb = startHandle,
        endThumb = endHandle,
        track = track,
    )
}

/**
 * Spark Range slider.
 * Range Sliders expand upon Slider using the same concepts but allow the user to select 2 values.
 * The two values are still bounded by the value range but they also cannot cross each other.
 * Use continuous Range Sliders to allow users to make meaningful selections that don’t require a specific values:
 * @param state [RangeSliderState] which contains the current values of the RangeSlider, its steps and its track range.
 * See [rememberRangeSliderState].
 * @param onValueChange lambda in which values should be updated in [state]
 * (e.g. `state.startValue = it.start` and `state.endValue = it.endInclusive`)
 * @param modifier modifiers for the Range Slider layout
 * @param intent The intent color for the Slider.
 * @param enabled whether or not component is enabled and can we interacted with or not
 * @param rounded whether the track ends are rounded.
 * @param onValueChangeFinished lambda to be invoked when value change has ended.
 * This callback shouldn't be used to update the range slider values (use onValueChange for that),
 * but rather to know when the user has completed selecting a new value by ending a drag or a click.
 *
 * ![Range Slider](https://leboncoin.github.io/spark-android/images/com.adevinta.spark.slider_SliderDocumentationScreenshots_rangeSlider.png)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
public fun RangeSlider(
    state: RangeSliderState,
    onValueChange: (ClosedFloatingPointRange<Float>) -> Unit,
    modifier: Modifier = Modifier,
    intent: SliderIntent = SliderIntent.Support,
    enabled: Boolean = true,
    rounded: Boolean = false,
    onValueChangeFinished: (() -> Unit)? = null,
) {
    SparkRangeSlider(
        state = state,
        onValueChange = onValueChange,
        modifier = modifier,
        enabled = enabled,
        rounded = rounded,
        intent = intent,
        onValueChangeFinished = onValueChangeFinished,
    )
}

@Preview(
    group = "RangeSlider",
    name = "RangeSlider",
)
@Composable
private fun RangeSliderPreview() {
    val state = rememberRangeSliderState(startValue = 0.1f, endValue = 0.5f, steps = 3)

    PreviewTheme {
        RangeSlider(
            state = state,
            onValueChange = {
                state.startValue = it.start
                state.endValue = it.endInclusive
            },
            enabled = true,
        )

        RangeSlider(
            state = rememberRangeSliderState(startValue = 0.1f, endValue = 0.5f),
            onValueChange = {},
            enabled = false,
        )
    }
}
