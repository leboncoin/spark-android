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
package com.adevinta.spark.catalog.configurator.samples.dotsindicator

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adevinta.spark.catalog.examples.samples.dotsindicator.DotsIndicatorContrastContainer
import com.adevinta.spark.catalog.model.Configurator
import com.adevinta.spark.catalog.ui.ButtonGroup
import com.adevinta.spark.catalog.util.ConfiguratorSourceUrl
import com.adevinta.spark.catalog.util.PreviewTheme
import com.adevinta.spark.catalog.util.rememberSyncedSliderState
import com.adevinta.spark.components.dotsindicator.DotsIndicator
import com.adevinta.spark.components.dotsindicator.DotsIndicatorDefaults
import com.adevinta.spark.components.slider.Slider
import com.adevinta.spark.components.slider.SliderIntent
import com.adevinta.spark.components.spacer.VerticalSpacer
import com.adevinta.spark.components.text.Text
import com.adevinta.spark.components.toggles.SwitchLabelled
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import kotlin.math.roundToInt
import kotlin.time.Duration.Companion.seconds

private const val MinPageCount = 1

// The design spec caps an indicator at seven pages. Windowing lifts that cap: beyond maxVisibleDots
// pages, the indicator keeps the width of maxVisibleDots dots. Large with seven dots is 256 dp wide
// and fits a phone.
private const val MaxPageCount = 20

private val IntervalSeconds = persistentListOf(1, 3, 5)

// maxVisibleDots must be an odd number of at least 3.
private val MaxVisibleDotsValues = persistentListOf(3, 5, 7)

internal val DotsIndicatorConfigurator: Configurator = Configurator(
    id = "dots-indicator",
    name = "Dots indicator",
    description = "Dots indicator configuration",
    sourceUrl = "$ConfiguratorSourceUrl/dotsindicator/DotsIndicatorConfigurator.kt",
) { _, _ ->
    DotsIndicatorSample()
}

@Composable
private fun ColumnScope.DotsIndicatorSample() {
    var pageCount by rememberSaveable { mutableIntStateOf(5) }
    var selectedPage by rememberSaveable { mutableIntStateOf(0) }
    var intent by rememberSaveable { mutableStateOf(DotsIndicatorDefaults.Intent) }
    var size by rememberSaveable { mutableStateOf(DotsIndicatorDefaults.Size) }
    var maxVisibleDots by rememberSaveable { mutableIntStateOf(DotsIndicatorDefaults.MaxVisibleDots) }
    var enabled by rememberSaveable { mutableStateOf(true) }
    var automatic by rememberSaveable { mutableStateOf(false) }
    var intervalSeconds by rememberSaveable { mutableIntStateOf(3) }
    var loop by rememberSaveable { mutableStateOf(DotsIndicatorDefaults.Loop) }
    var paused by rememberSaveable { mutableStateOf(false) }

    DotsIndicatorContrastContainer(
        intent = intent,
        modifier = Modifier.align(Alignment.CenterHorizontally),
    ) {
        if (automatic) {
            DotsIndicator.Auto(
                pageCount = pageCount,
                selectedPage = selectedPage,
                interval = intervalSeconds.seconds,
                onPageChange = { selectedPage = it },
                paused = paused,
                loop = loop,
                intent = intent,
                size = size,
                maxVisibleDots = maxVisibleDots,
                enabled = enabled,
            )
        } else {
            DotsIndicator.Default(
                pageCount = pageCount,
                selectedPage = selectedPage,
                intent = intent,
                size = size,
                maxVisibleDots = maxVisibleDots,
                enabled = enabled,
            )
        }
    }

    VerticalSpacer(16.dp)

    Text(text = "Page count: $pageCount")
    val pageCountState = rememberSyncedSliderState(
        value = pageCount.toFloat(),
        steps = MaxPageCount - MinPageCount - 1,
        trackRange = MinPageCount.toFloat()..MaxPageCount.toFloat(),
    )
    Slider(
        state = pageCountState,
        intent = SliderIntent.Support,
        onValueChange = {
            pageCountState.value = it
            pageCount = it.roundToInt()
            selectedPage = selectedPage.coerceAtMost(pageCount - 1)
        },
    )

    Text(text = "Selected page: ${selectedPage + 1}")
    val selectedPageState = rememberSyncedSliderState(
        value = selectedPage.toFloat(),
        steps = (pageCount - 2).coerceAtLeast(0),
        trackRange = 0f..(pageCount - 1).coerceAtLeast(1).toFloat(),
    )
    Slider(
        state = selectedPageState,
        intent = SliderIntent.Support,
        onValueChange = {
            selectedPageState.value = it
            selectedPage = it.roundToInt()
        },
        enabled = pageCount > 1,
    )

    ButtonGroup(
        modifier = Modifier.fillMaxWidth(),
        title = "Intent",
        selectedOption = intent,
        onOptionSelect = { intent = it },
    )

    ButtonGroup(
        modifier = Modifier.fillMaxWidth(),
        title = "Size",
        selectedOption = size,
        onOptionSelect = { size = it },
    )

    IntButtonGroup(
        title = "Max visible dots",
        values = MaxVisibleDotsValues,
        selected = maxVisibleDots,
        onSelect = { maxVisibleDots = it },
        label = { "$it" },
    )

    SwitchLabelled(
        checked = enabled,
        onCheckedChange = { enabled = it },
    ) {
        Text(text = "Enabled")
    }

    SwitchLabelled(
        checked = automatic,
        onCheckedChange = { automatic = it },
    ) {
        Text(text = "Automatic")
    }

    if (automatic) {
        IntButtonGroup(
            title = "Interval",
            values = IntervalSeconds,
            selected = intervalSeconds,
            onSelect = { intervalSeconds = it },
            label = { "$it s" },
        )

        ButtonGroup(
            modifier = Modifier.fillMaxWidth(),
            title = "Loop",
            selectedOption = loop,
            onOptionSelect = { loop = it },
        )

        SwitchLabelled(
            checked = paused,
            onCheckedChange = { paused = it },
        ) {
            Text(text = "Paused")
        }
    }
}

/**
 * A map from label to value links each option to its value, so the options and the values cannot
 * fall out of step. Each value must have a distinct label.
 */
@Composable
private fun IntButtonGroup(
    title: String,
    values: ImmutableList<Int>,
    selected: Int,
    onSelect: (Int) -> Unit,
    label: (Int) -> String,
) {
    val valuesByLabel = remember(values, label) { values.associateBy(label) }
    val options = remember(valuesByLabel) { valuesByLabel.keys.toPersistentList() }
    ButtonGroup(
        modifier = Modifier.fillMaxWidth(),
        title = title,
        selectedOption = label(selected),
        onOptionSelect = { onSelect(valuesByLabel.getValue(it)) },
        options = options,
    )
}

@Preview
@Composable
private fun DotsIndicatorSamplePreview() {
    PreviewTheme { DotsIndicatorSample() }
}
