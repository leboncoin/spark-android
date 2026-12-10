# Package com.adevinta.spark.components.slider

[Sliders](https://spark.adevinta.com/1186e1705/p/25cceb-slider/b/03f6fc)
A slider is an interactive component that allows users to set values by moving a handle within a
defined range.

Sliders reflect a range of values along a bar, from which users may select a single value. They are
ideal for adjusting settings such as volume, brightness, or applying image filters.

A slider holds its value in a `SliderState`, and a range slider holds its values in a
`RangeSliderState`. Create the state with `rememberSliderState` or `rememberRangeSliderState`
from Material3. The slider does not write the new value for you. Write it to the state in
`onValueChange`.

### Variants
2 Variants:

#### Slider
Provides the slider with a minimum and maximum value.

Use a continuous slider to let users make a meaningful selection that does not need a specific
value:

```kotlin
val state = rememberSliderState(value = 0.5f)
Column(modifier = Modifier.padding(horizontal = 16.dp)) {
    Text(text = "%.2f".format(state.value))
    Slider(
        state = state,
        intent = SliderIntent.Success,
        onValueChange = { state.value = it },
    )
}
```

To let users choose only between a set of predefined values, set the number of `steps` between the
minimum and the maximum of `trackRange`. Use `onValueChangeFinished` to run your own logic when the
user releases the handle:

```kotlin
val state = rememberSliderState(
    // Only allow multiples of 10. Without the endpoints of `trackRange`,
    // there are 9 steps (10, 20, ..., 90).
    steps = 9,
    trackRange = 0f..100f,
)
Slider(
    state = state,
    onValueChange = { state.value = it },
    onValueChangeFinished = {
        // Run your own logic with the value that the state holds,
        // for example viewModel.updateSelectedSliderValue(state.value)
    },
)
```

Spark controls the look of the handle and the track. Use `intent` to change the colour and
`rounded` to round the ends of the track. A slider from Spark has no `thumb` or `track` slot. For
a fully custom slider, use the Material3 `Slider` directly.

|          | Slider                                                                       |
|----------|------------------------------------------------------------------------------|
| Variants | ![](../../images/com.adevinta.spark.slider_SliderScreenshot_testSliders.png) |

#### Range Slider
Provides the slider with a set of two values (range).

```kotlin
val state = rememberRangeSliderState(startValue = 0.1f, endValue = 0.5f)
RangeSlider(
    state = state,
    intent = SliderIntent.Success,
    onValueChange = {
        state.startValue = it.start
        state.endValue = it.endInclusive
    },
)
```

|          | Range Slider                                                                      |
|----------|-----------------------------------------------------------------------------------|
| Variants | ![](../../images/com.adevinta.spark.slider_SliderScreenshot_testRangeSliders.png) |
