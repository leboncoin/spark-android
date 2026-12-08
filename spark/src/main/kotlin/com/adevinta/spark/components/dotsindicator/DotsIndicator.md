# Package com.adevinta.spark.components.dotsindicator

[DotsIndicator](https://spark.adevinta.com/1186e1705/p/481e53-dots-indicator) shows which page of a sequence is visible, such as the slides of a carousel. One dot stands for one page, up to `maxVisibleDots` pages.

![Five dots with the second dot selected, in light and dark themes](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorDocumentationScreenshots_default.png)

## When to Use

- Carousels, onboarding flows and image galleries with three or more pages
- `DotsIndicator.Auto` only for passive promotional carousels. See the Auto section.

When the user needs the exact position in a long sequence, add a numeric label such as "3 / 12".

## Quick start

```kotlin
import androidx.compose.runtime.Composable
import com.adevinta.spark.ExperimentalSparkApi
import com.adevinta.spark.components.dotsindicator.DotsIndicator

@OptIn(ExperimentalSparkApi::class)
@Composable
fun Dots() {
    DotsIndicator.Default(
        pageCount = 5,
        selectedPage = 2,
    )
}
```

`DotsIndicator` is experimental. Opt in with `@OptIn(ExperimentalSparkApi::class)`, or the compiler reports a warning. The other samples on this page assume the opt-in.

The indicator maps `selectedPage` into `0 until pageCount` with a floor modulo, so with 5 pages, page 7 selects dot 2 and page -1 selects the last dot. The indicator draws nothing when `pageCount` is 0 or less.

The indicator is display-only and does not react to taps. It does not position itself, so place it centred below the content that it describes.

| Parameter | Default | Description |
|-----------|---------|-------------|
| `pageCount` | - | Number of pages |
| `selectedPage` | - | Selected page, from 0. Not on the `position` overload. |
| `position` | - (`null` for `Auto`) | Page index plus the fraction of the swipe |
| `intent` | `Support` | Colour of the dots |
| `size` | `Medium` | Size of the dots and the gaps |
| `maxVisibleDots` | `5` | Dots shown at once. Odd, at least 3. |
| `animationSpec` | `PositionAnimationSpec` | Animation of a page change. Not on the `position` overload. |
| `enabled` | `true` | Dims the indicator when false |
| `modifier` | `Modifier` | Applies to the root of the indicator |
| `interval` | - | `Auto` only. Time that each page stays selected. |
| `onPageChange` | - | `Auto` only. Called with the next page. |
| `paused` | `false` | `Auto` only. Stops the timer. |
| `loop` | `Stop` | `Auto` only. Page after the last page. |

### Animation

When `selectedPage` changes, the dots animate to the new page over 250 ms. A new page during a running animation retargets the animation to that page.

![Five dots, with the selected dot moving from page 1 to page 3](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorAnimationScreenshot_pageChange.png)

A new `animationSpec` applies only to the next change of `selectedPage`.

The default, `DotsIndicatorDefaults.PositionAnimationSpec`, does not overshoot. Do not use a spec that overshoots its target, such as a spring with a damping ratio below 1 or the `EaseOutBack` easing. The draw phase treats a position below 0 or past the last page as a step toward the other end of the row, so -0.1 draws as 19.9 for 20 pages. A windowed indicator can then shrink its dots for a few frames.

## Sizes

Unselected dots are circles. The selected dot is fully rounded.

| Size | Dot | Selected dot width | Gap |
|------|-----|--------------------|-----|
| `Small` | 4dp | 16dp | 4dp |
| `Medium` | 8dp | 32dp | 8dp |
| `Large` | 16dp | 64dp | 16dp |

The total width is `(n + 3) * dot + (n - 1) * gap`, where `n` is `min(pageCount, maxVisibleDots)`. For example, 5 dots of `Medium` are 96dp wide. The width stays the same while the dots animate. The indicator does not limit its own width, so make sure that the available width fits it.

In a right-to-left layout, the first dot sits on the right. The row is horizontal only, so use it with a horizontal pager.

```kotlin
DotsIndicator.Default(
    pageCount = 5,
    selectedPage = 1,
    size = DotsIndicatorSize.Large,
)
```

![Dots indicator in the sizes Small, Medium and Large, in light and dark themes, with the second of five dots selected](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorDocumentationScreenshots_sizes.png)

## Intents

The intent sets the colour of the selected dot. The other dots use that colour at a reduced alpha.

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

![Support dots on the page background and Surface dots on a support-coloured box, in light and dark themes](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorDocumentationScreenshots_intents.png)

## Disabled

Setting `enabled = false` only dims the drawing to the disabled emphasis.

```kotlin
DotsIndicator.Default(
    pageCount = 5,
    selectedPage = 0,
    enabled = false,
)
```

![Dimmed Support and Surface dots, in light and dark themes](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorDocumentationScreenshots_disabled.png)

## Large page counts

When `pageCount` is at most `maxVisibleDots`, every dot shows at full size. Otherwise the dots slide inside a window that follows the position:

- At the start, the window shows the first dots.
- In the middle, the selected dot stays in the centre slot and the window slides with it.
- At the end, the window shows the last dots.

The outer dot on a side that hides more pages is drawn at half size (`DotsIndicatorTokens.EdgeDotScale`, 0.5). A dot that enters or leaves the window grows or shrinks as it moves, so the slide has no jump. The first and the last page keep their full size while they are in the window.

![Windowed indicator of 20 pages. The window slides, and the edge dots shrink and grow as it moves.](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorAnimationScreenshot_windowedSlide.png)

`maxVisibleDots` must be odd and at least 3, so that the selected dot has a centre slot. Any other value throws an `IllegalArgumentException`.

```kotlin
DotsIndicator.Default(
    pageCount = 20,
    selectedPage = 10,
)
```

![Windowed indicator at page 1, 11 and 20 of 20, in light and dark themes](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorDocumentationScreenshots_windowed.png)

To show more dots at once, raise `maxVisibleDots`.

```kotlin
DotsIndicator.Default(
    pageCount = 20,
    selectedPage = 10,
    maxVisibleDots = 7,
)
```

## Follow a pager

With the `position` overload, the selected dot narrows and the next dot widens with the drag, so the indicator moves with the pages and not after them.

```kotlin
val pageCount = 5
val pagerState = rememberPagerState(pageCount = { pageCount })

Column(horizontalAlignment = Alignment.CenterHorizontally) {
    HorizontalPager(state = pagerState) { page ->
        Slide(page)
    }
    DotsIndicator.Default(
        pageCount = pageCount,
        position = { pagerState.currentPage + pagerState.currentPageOffsetFraction },
    )
}
```

- **The fraction is in `-0.5..0.5`**, as `PagerState.currentPageOffsetFraction` returns it. The distance between two dots is circular, so a swipe from the last page grows dot 0.
- **The indicator reads the lambda in the draw phase only.** A new value redraws the dots without a recomposition or a new layout. Read the pager state inside the lambda. A value that you read outside it recomposes on every frame.
- **The indicator wraps the position.** It maps the position into `0 until pageCount` with the same floor modulo as `selectedPage`, and a position that is not finite counts as 0.

A looping pager has page indexes near `Int.MAX_VALUE`, and a `Float` cannot hold both such an index and a fraction. For a swipe, apply `mod(pageCount)` to `currentPage` before you add the fraction.

```kotlin
DotsIndicator.Default(
    pageCount = realPageCount,
    position = { pagerState.currentPage.mod(realPageCount) + pagerState.currentPageOffsetFraction },
)
```

Here `realPageCount` is the number of real pages, and not the page count of the pager itself, which is near `Int.MAX_VALUE` for a looping pager.

### Last page to first page

| Change | `pageCount` at most `maxVisibleDots` | Windowed |
|--------|--------------------------------------|----------|
| `selectedPage` from the last page to page 0 | The selected dot sweeps back across the row | The window fades out and in at the same place |
| `position` from `pageCount - 1` to `pageCount` | The last dot hands over to dot 0 | The window fades out and in at the same place |
| `position` from `pageCount - 1` to 0 | The selected dot sweeps back across the row | The window slides back across the row |

On a windowed indicator, to get the fade with the `position` overload, move the position from `pageCount - 1` to `pageCount`, and not to 0.

![Windowed indicator of 20 pages. From the last page to the first, the window fades out and in at the same place and does not slide back.](../../images/com.adevinta.spark.components.dotsindicator_DotsIndicatorAnimationScreenshot_windowedWrap.png)

## Auto

`DotsIndicator.Auto` is `Default` with a timer. The indicator does not scroll anything. Your code scrolls the pager in `onPageChange`, and the new page comes back as `selectedPage`.

With a pager, follow these rules:

- Pass `pagerState.settledPage` as `selectedPage`, not `currentPage`. The timer then restarts with a full interval after every scroll, so you do not need `isScrollInProgress`.
- `selectedPage` drives the timer. Pass `position` when the dots must follow the swipe. Without it, the dots animate to `selectedPage` after the page settles. See the Follow a pager section.
- Set `paused` while the user drags the pager. The `interactionSource` of the pager receives only drags, so `collectIsPressedAsState()` on it never fires.

```kotlin
val pageCount = 5
val pagerState = rememberPagerState(pageCount = { pageCount })
val scope = rememberCoroutineScope()
val dragged by pagerState.interactionSource.collectIsDraggedAsState()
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
        position = { pagerState.currentPage + pagerState.currentPageOffsetFraction },
        paused = userPaused || dragged,
        loop = DotsIndicatorLoop.Restart,
    )
    Button.Tertiary(
        onClick = { userPaused = !userPaused },
        text = stringResource(if (userPaused) R.string.play else R.string.pause),
    )
}
```

| Loop | After the last page |
|------|---------------------|
| `Stop` (default) | The indicator stays on the last page and requests no further page. |
| `Restart` | The indicator requests the first page. On a fixed pager, the pager then rewinds through every page. |
| `Reverse` | The indicator goes backward to the first page, then forward again. |

How the timer behaves:

- The interval restarts on every change of `selectedPage`, `interval`, `paused`, `enabled` or `loop`. A manual page change gives the user a full interval on the new page.
- The timer runs only while the lifecycle is `RESUMED`, `enabled` is true, `paused` is false and touch exploration is off. See the Automatic changes section.
- When your code ignores a call and leaves `selectedPage` unchanged, the indicator does not repeat the call for that page, also after the lifecycle pauses and resumes.
- A change of a restart key above starts the timer again.
- With a `pageCount` of 1 or less, the indicator never calls `onPageChange`.
- `interval` must be positive. A zero or negative interval throws an `IllegalArgumentException`.

## Accessibility

The indicator is purely visual. It is hidden from screen readers in every state, so TalkBack skips it, also when it is disabled. Put the position on the pages that the indicator indicates instead. For example, give each page of the pager a state description such as "Photo 3 of 5":

```kotlin
HorizontalPager(state = pagerState) { page ->
    val position = stringResource(R.string.photo_position, page + 1, pagerState.pageCount)
    Box(modifier = Modifier.semantics(mergeDescendants = true) { stateDescription = position }) {
        Slide(page)
    }
}
```

`R.string.photo_position` is a string resource of your app, such as `Photo %1$d of %2$d`, so the text follows the app language.

### Automatic changes

WCAG 2.2.2 (Pause, Stop, Hide) requires a visible control to pause, stop or hide content that updates automatically. `DotsIndicator.Auto` does not draw this control. You must offer a visible pause control, and pass its state to `paused`. A pause that lasts only while the user touches the pager does not meet the rule.

The timer does not run while touch exploration is on, such as when TalkBack runs. This stop is a safety net only. It does not replace the visible pause control, because other users, for example users with a cognitive disability, still need it.

## Design Guidelines

- Keep the default `maxVisibleDots` of 5 for most screens.
- Choose `Small` for dense layouts and `Medium` for most screens. Choose `Large` where the indicator needs more presence.
- Content that the user must read or act on must not advance by itself. Use `Default` for it, and not `Auto`.
- Choose an interval long enough to read the content.
