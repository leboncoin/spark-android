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
package com.adevinta.spark.catalog.examples.samples.slider

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.rememberRangeSliderState
import androidx.compose.material3.rememberSliderState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.adevinta.spark.catalog.model.Example
import com.adevinta.spark.catalog.util.SampleSourceUrl
import com.adevinta.spark.components.slider.RangeSlider
import com.adevinta.spark.components.slider.Slider
import com.adevinta.spark.components.slider.SliderIntent
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

private const val SlidersExampleSourceUrl = "$SampleSourceUrl/SliderExamples.kt"

internal val SlidersExamples: ImmutableList<Example> = persistentListOf(
    Example(
        id = "steps",
        name = "Slider with Steps",
        description = "Slider intent error, with steps",
        sourceUrl = SlidersExampleSourceUrl,
    ) {

        val sliderState = rememberSliderState(value = 0.75f, steps = 4)
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize(),
        ) {

            Slider(
                state = sliderState,
                intent = SliderIntent.Error,
                onValueChange = { sliderState.value = it },
                enabled = true,
            )
        }
    },
    Example(
        id = "no-steps",
        name = "Slider with No Steps",
        description = "Slider intent Support, with no steps",
        sourceUrl = SlidersExampleSourceUrl,
    ) {

        val sliderState = rememberSliderState(value = 0.75f)
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize(),
        ) {

            Slider(
                state = sliderState,
                intent = SliderIntent.Support,
                onValueChange = { sliderState.value = it },
                enabled = true,
            )
        }
    },
    Example(
        id = "range-steps",
        name = "Range Slider with Steps",
        description = "Range Slider intent accent, with steps",
        sourceUrl = SlidersExampleSourceUrl,
    ) {

        val rangeSliderState = rememberRangeSliderState(startValue = 0.1f, endValue = 0.5f, steps = 4)
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize(),
        ) {

            RangeSlider(
                state = rangeSliderState,
                intent = SliderIntent.Accent,
                onValueChange = {
                    rangeSliderState.startValue = it.start
                    rangeSliderState.endValue = it.endInclusive
                },
                enabled = true,
            )
        }
    },
    Example(
        id = "range-no-steps",
        name = "Range Slider with no Steps",
        description = "Range Slider intent Success, with no steps",
        sourceUrl = SlidersExampleSourceUrl,
    ) {

        val rangeSliderState = rememberRangeSliderState(startValue = 0.1f, endValue = 0.5f)
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize(),
        ) {

            RangeSlider(
                state = rangeSliderState,
                intent = SliderIntent.Success,
                onValueChange = {
                    rangeSliderState.startValue = it.start
                    rangeSliderState.endValue = it.endInclusive
                },
                enabled = true,
            )
        }
    },
)
