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
package com.adevinta.spark.catalog.util

import androidx.compose.material3.RangeSliderState
import androidx.compose.material3.SliderState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember

/**
 * Remembers a [SliderState] for samples that keep their own value as the source of truth.
 *
 * The state is recreated when [steps] or [trackRange] change, and follows [value] when it is updated
 * outside of the slider. Update the state in the slider's `onValueChange` as well so the thumb follows
 * the drag without waiting for the next frame.
 */
@Composable
internal fun rememberSyncedSliderState(
    value: Float,
    steps: Int = 0,
    trackRange: ClosedFloatingPointRange<Float> = 0f..1f,
): SliderState {
    val state = remember(steps, trackRange) { SliderState(value, steps, trackRange) }
    LaunchedEffect(state, value) {
        if (state.value != value) state.value = value
    }
    return state
}

/**
 * Remembers a [RangeSliderState] for samples that keep their own range as the source of truth.
 *
 * The state is recreated when [steps] or [trackRange] change, and follows [value] when it is updated
 * outside of the range slider. Update the state in the range slider's `onValueChange` as well so the
 * thumbs follow the drag without waiting for the next frame.
 */
@Composable
internal fun rememberSyncedRangeSliderState(
    value: ClosedFloatingPointRange<Float>,
    steps: Int = 0,
    trackRange: ClosedFloatingPointRange<Float> = 0f..1f,
): RangeSliderState {
    val state = remember(steps, trackRange) {
        RangeSliderState(value.start, value.endInclusive, steps, trackRange)
    }
    LaunchedEffect(state, value) {
        // Each bound is coerced against the other one, so move the end first when the range moves up.
        if (value.start > state.endValue) {
            state.endValue = value.endInclusive
            state.startValue = value.start
        } else {
            state.startValue = value.start
            state.endValue = value.endInclusive
        }
    }
    return state
}
