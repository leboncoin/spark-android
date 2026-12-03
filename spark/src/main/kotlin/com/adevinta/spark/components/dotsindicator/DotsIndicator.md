# Package com.adevinta.spark.components.dotsindicator

`DotsIndicator` shows which page of a sequence is visible, such as the slides of a carousel. One dot stands for one page, up to `maxVisibleDots` pages. The dot of the selected page is wider and has the full colour.

## When to Use

- Carousels, onboarding flows and image galleries with three or more pages
- Any paged content where the user needs to know the current position

With more pages than `maxVisibleDots`, the indicator shows a window of dots. See [Large page counts](#large-page-counts). When the user needs the exact position in a long sequence, add a numeric label such as "3 / 12".

## Usage

```kotlin
DotsIndicator.Default(
    pageCount = 5,
    selectedPage = 2,
)
```

`Default` has two overloads. One takes a page (`selectedPage`) that your code selects, and animates the change. The other takes a position (`position`) and follows a swipe. See [Follow a pager](#follow-a-pager).

`pageCount` is the number of pages. `selectedPage` starts at 0. The indicator maps it into `0 until pageCount` with a floor modulo, so page 7 of 5 selects dot 2 and page -1 selects the last dot. The indicator draws nothing when `pageCount` is 0 or less.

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

## Large page counts

The indicator draws at most `maxVisibleDots` dots. The default is 5. When `pageCount` is at most `maxVisibleDots`, every dot shows at full size. Otherwise the dots slide inside a window that follows the position:

- At the start, the window shows the first dots.
- In the middle, the active dot stays in the centre slot and the window slides with it.
- At the end, the window shows the last dots.

The outer dot on a side that hides more pages is drawn at half size (`DotsIndicatorTokens.EdgeDotScale`, 0.5). That is 8dp, 4dp and 2dp for `Large`, `Medium` and `Small`. A dot that enters or leaves the window grows or shrinks as it moves, so the slide has no jump. The first and the last page never shrink.

On a looping pager, a change between the last page and the first page does not slide the window across the row. The old window fades out and the new window fades in, in the same slots.

`maxVisibleDots` must be odd and at least 3. The active dot then has a centre slot. Any other value throws an `IllegalArgumentException`. Both overloads of `Default` and `Auto` take it. `Auto` passes it on and does not change its timer.

The width stays constant and is that of `min(pageCount, maxVisibleDots)` dots. See [Sizes](#sizes). The indicator stays hidden from screen readers.

```kotlin
DotsIndicator.Default(
    pageCount = 20,
    selectedPage = 10,
    maxVisibleDots = 7,
)
```

![Windowed](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorDocumentationScreenshots_windowed.png)

## Follow a pager

The overload `DotsIndicator.Default(pageCount, position)` follows a pager while the user swipes. The active dot narrows and the next dot widens with the drag, so the indicator moves with the pages and not after them. It takes a `position` lambda instead of a `selectedPage` index. The lambda returns the page index plus the fraction of the swipe.

```kotlin
val pageCount = 5
val pagerState = rememberPagerState(pageCount = { pageCount })

Column(horizontalAlignment = Alignment.CenterHorizontally) {
    HorizontalPager(state = pagerState) { page ->
        Slide(page)
    }
    DotsIndicator.Default(
        pageCount = pageCount,
        position = { pagerState.currentPage.mod(pageCount) + pagerState.currentPageOffsetFraction },
    )
}
```

- **Reduce the index with Kotlin `mod` before you add the fraction.** A looping pager can have a page index near `Int.MAX_VALUE`, and a `Float` cannot hold both that index and a fraction. Do not use `%`, because it returns a negative value for a negative index.
- **The fraction is in `-0.5..0.5`**, as `PagerState.currentPageOffsetFraction` returns it. The distance between two dots is circular, so a swipe from the last page grows dot 0.
- **The indicator reads the lambda in the draw phase only.** A new value redraws the dots without a recomposition or a new layout. Read the pager state inside the lambda. A value that you read outside it recomposes on every frame.
- **The `position` overload does not animate.** It draws the position that you pass. It maps the position into `0 until pageCount` with the same floor modulo as `selectedPage`, and a position that is not finite counts as 0.

> [!NOTE]
> The swipe-linked motion is not in the Figma specification and is pending a design check. The same check covers the wrap sweep of the `selectedPage` overload. When `selectedPage` goes from the last page to page `pageCount` and `pageCount` is at most `maxVisibleDots`, the active dot sweeps back across the row to dot 0. A windowed indicator fades instead. See [Large page counts](#large-page-counts).

### Programmatic jumps

`animateScrollToPage` across several pages moves `currentPage` near the target at once, so the raw position jumps. Use `pagerState.targetPage` instead. While the pager is not dragged, animate your own position to the target with `DotsIndicatorDefaults.PositionAnimationSpec`. It is a tween of 250 ms with `FastOutSlowInEasing`, so the dots move as they do with a `selectedPage` index. While the user drags, pass the raw position:

```kotlin
val pageCount = 7
val pagerState = rememberPagerState(pageCount = { pageCount })
val isDragged by pagerState.interactionSource.collectIsDraggedAsState()
val position = remember { Animatable(pagerState.currentPage.toFloat()) }

LaunchedEffect(pagerState, isDragged) {
    if (isDragged) {
        snapshotFlow { pagerState.currentPage + pagerState.currentPageOffsetFraction }
            .collect { position.snapTo(it) }
    } else {
        snapshotFlow { pagerState.targetPage }
            .collectLatest { target ->
                position.animateTo(target.toFloat(), DotsIndicatorDefaults.PositionAnimationSpec)
            }
    }
}

DotsIndicator.Default(
    pageCount = pageCount,
    position = { position.value },
)
```

The sample uses a pager with a fixed page count. For a looping pager, apply `mod(pageCount)` to `currentPage` and `targetPage` before you convert them to `Float`.

## Automatic Variant

`DotsIndicator.Auto` is `Default` with a timer. After each `interval`, it calls `onPageChange` with the next page. The indicator does not scroll anything. Your code scrolls the pager in `onPageChange`, and the new page comes back as `selectedPage`.

With a pager, follow these rules:

- Pass `pagerState.settledPage` as `selectedPage`, not `currentPage`. The timer then restarts only when a scroll ends.
- Pass `position` when the dots must follow the swipe. Without it, the dots change only after the page settles. See [Follow a pager](#follow-a-pager).
- Set `paused` while the user drags or presses the pager. Use `collectIsDraggedAsState()` and `collectIsPressedAsState()` on `pagerState.interactionSource`. Do not use `isScrollInProgress`, because the automatic scroll also sets it.
- Show a visible pause button and pass its state to `paused`.

```kotlin
val pageCount = 5
val pagerState = rememberPagerState(pageCount = { pageCount })
val scope = rememberCoroutineScope()
val dragged by pagerState.interactionSource.collectIsDraggedAsState()
val pressed by pagerState.interactionSource.collectIsPressedAsState()
var userPaused by rememberSaveable { mutableStateOf(false) }

Column(horizontalAlignment = Alignment.CenterHorizontally) {
    HorizontalPager(state = pagerState) { page ->
        Slide(page)
    }
    DotsIndicator.Auto(
        pageCount = pageCount,
        selectedPage = pagerState.settledPage,
        interval = 3.seconds,
        onPageChange = { page ->
            scope.launch { pagerState.animateScrollToPage(page) }
        },
        position = { pagerState.currentPage.mod(pageCount) + pagerState.currentPageOffsetFraction },
        paused = userPaused || dragged || pressed,
        loop = DotsIndicatorLoop.Restart,
    )
    Button.Tertiary(
        onClick = { userPaused = !userPaused },
        text = if (userPaused) "Play" else "Pause",
    )
}
```

Use a string resource for the button text in your app.

`selectedPage` drives the timer, and `position` only changes how the dots draw. The two parameters do not depend on each other:

- Without `position`, the dots animate to `selectedPage` after the page settles.
- With `position`, the dots follow the swipe live. The lambda works as in `DotsIndicator.Default(pageCount, position)`, and the indicator reads it in the draw phase only. The `position` rules in [Follow a pager](#follow-a-pager) apply.

`loop` sets the page after the last page:

| Loop | After the last page |
|------|---------------------|
| `Stop` (default) | The indicator stays on the last page and requests no further page. |
| `Restart` | The indicator requests the first page. Use it with a looping pager. |
| `Reverse` | The indicator goes backward to the first page, then forward again. |

The default comes from `DotsIndicatorDefaults.Loop`.

How the timer behaves:

- The interval restarts on every change of `selectedPage`. A manual page change gives the user a full interval on the new page.
- The timer runs only while the lifecycle is `RESUMED`, `enabled` is true, and `paused` is false.
- `interval` must be positive. A zero or negative interval throws an `IllegalArgumentException`.

## Sizes

Unselected dots are circles. The selected dot is fully rounded and four times as wide as the others. The gap between two dots equals the dot size.

| Size | Dot | Selected dot width | Gap |
|------|-----|--------------------|-----|
| `Small` | 4dp | 16dp | 4dp |
| `Medium` | 8dp | 32dp | 8dp |
| `Large` | 16dp | 64dp | 16dp |

`Medium` is the default. It comes from `DotsIndicatorDefaults.Size`. Each size has a `dotSize` and a `gap`.

The total width is `(n + 3) * dot + (n - 1) * gap`, where `n` is `min(pageCount, maxVisibleDots)`. It stays the same while the dots animate.

| Size | 3 dots | 5 dots | 7 dots |
|------|---------|---------|---------|
| `Small` | 32dp | 48dp | 64dp |
| `Medium` | 64dp | 96dp | 128dp |
| `Large` | 128dp | 192dp | 256dp |

The indicator does not limit its own width, so make sure that the available width fits it. A long sequence does not widen it, because `maxVisibleDots` limits the dots.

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

The default comes from `DotsIndicatorDefaults.Intent`.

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

### Automatic changes

Content that moves automatically for more than five seconds needs a way to pause, stop or hide it (WCAG 2.2.2, Pause, Stop, Hide). `DotsIndicator.Auto` does not draw this control. You must offer a visible pause control, and pass its state to `paused`.

The timer also stops while touch exploration is on, such as when TalkBack runs. This stop is a safety net only. It does not replace the visible pause control, because other users, for example users with a cognitive disability, still need it.

## Design Guidelines

- Use at least three pages. Below three, the indicator adds little.
- Keep the default `maxVisibleDots` of 5 for most screens. A larger odd value widens the indicator.
- Place the indicator centred below the content.
- Choose `Small` for dense layouts and `Medium` for most screens. Choose `Large` where the indicator needs more presence.
- Use `Surface` where the `Support` colour has low contrast against the background.
