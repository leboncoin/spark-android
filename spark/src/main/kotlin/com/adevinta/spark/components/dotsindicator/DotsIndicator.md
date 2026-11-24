# Package com.adevinta.spark.components.dotsindicator

`DotsIndicator` shows which page of a short sequence is visible, such as the slides of a carousel. One dot stands for one page. The dot of the selected page is wider and has the full colour.

## When to Use

- Carousels, onboarding flows and image galleries with three to seven pages
- Any paged content where the user needs to know the current position

With more than seven pages the dots become hard to tell apart. Use a numeric label such as "3 / 12" instead.

## Usage

```kotlin
DotsIndicator.Default(
    pageCount = 5,
    selectedPage = 2,
)
```

`Default` is the first variant of the `DotsIndicator` object.

`pageCount` is the number of dots. `selectedPage` starts at 0 and is clamped into `0 until pageCount`. The indicator draws nothing when `pageCount` is 0 or less.

The indicator is display-only. It does not react to taps. Your own controls, such as a pager or buttons, change the page. Pass the new page as `selectedPage`. The dots then animate to the new position over 250 ms. A new page during a running animation retargets the animation to that page.

The indicator does not position itself. Place it centred below the content that it describes:

```kotlin
val pagerState = rememberPagerState(pageCount = { 5 })

Column(horizontalAlignment = Alignment.CenterHorizontally) {
    HorizontalPager(state = pagerState) { page ->
        Slide(page)
    }
    DotsIndicator.Default(
        pageCount = pagerState.pageCount,
        selectedPage = pagerState.currentPage,
    )
}
```

> [!NOTE]
> `DotsIndicator` is marked with `@ExperimentalSparkApi`. Opt in to use it.

## Sizes

Unselected dots are circles. The selected dot is fully rounded and four times as wide as the others. The gap between two dots equals the dot size.

| Size | Dot | Selected dot width | Gap |
|------|-----|--------------------|-----|
| `Small` | 4dp | 16dp | 4dp |
| `Medium` | 8dp | 32dp | 8dp |
| `Large` | 16dp | 64dp | 16dp |

`Medium` is the default.

The total width is `(pageCount + 3) * dot + (pageCount - 1) * gap`. It stays the same while the dots animate.

| Size | 3 pages | 5 pages | 7 pages |
|------|---------|---------|---------|
| `Small` | 32dp | 48dp | 64dp |
| `Medium` | 64dp | 96dp | 128dp |
| `Large` | 128dp | 192dp | 256dp |

The indicator does not limit its own width, so make sure that the available width fits it. Windowed dots for long sequences will come in a later version.

```kotlin
DotsIndicator.Default(
    pageCount = 5,
    selectedPage = 1,
    size = DotsIndicatorSize.Large,
)
```

![Sizes](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorDocumentationScreenshots_sizes.png)

## Intents

| Intent | Use |
|--------|-----|
| `Support` (default) | Light backgrounds |
| `Surface` | Dark or coloured backgrounds, such as images |

```kotlin
Box(modifier = Modifier.background(SparkTheme.colors.support)) {
    DotsIndicator.Default(
        pageCount = 5,
        selectedPage = 4,
        intent = DotsIndicatorIntent.Surface,
    )
}
```

![Intents](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorDocumentationScreenshots_intents.png)

## Disabled State

Set `enabled = false` to show the indicator as inactive. Disabled only dims the drawing to the disabled emphasis. The indicator stays hidden from screen readers.

```kotlin
DotsIndicator.Default(
    pageCount = 5,
    selectedPage = 0,
    enabled = false,
)
```

![Disabled](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorDocumentationScreenshots_disabled.png)

## Accessibility

The indicator is purely visual. It is hidden from screen readers, so TalkBack skips it, also when it is disabled. Put the position on the pages that the indicator indicates instead. For example, give each page of the pager a state description such as "Photo 3 of 5":

```kotlin
HorizontalPager(state = pagerState) { page ->
    val position = stringResource(R.string.photo_position, page + 1, pagerState.pageCount)
    Box(modifier = Modifier.semantics(mergeDescendants = true) { stateDescription = position }) {
        Slide(page)
    }
}
```

`R.string.photo_position` is a string resource of your app, such as `Photo %1$d of %2$d`, so the text follows the app language.

The indicator has no click action. Make sure that your own controls are reachable and labelled.

## Design Guidelines

- Use three to seven pages. Below three, the indicator adds little. Above seven, the dots crowd the screen.
- Place the indicator centred below the content.
- Choose `Small` for dense layouts and `Medium` for most screens. Choose `Large` where the indicator needs more presence.
- Use `Surface` where the `Support` colour has low contrast against the background.
