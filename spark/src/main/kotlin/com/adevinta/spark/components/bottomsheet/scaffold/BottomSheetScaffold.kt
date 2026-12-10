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
package com.adevinta.spark.components.bottomsheet.scaffold

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.BottomSheetScaffoldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.TopCenter
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.adevinta.spark.PreviewTheme
import com.adevinta.spark.components.bottomsheet.DragHandle
import com.adevinta.spark.components.bottomsheet.SheetDefaults.ContentTopPadding
import com.adevinta.spark.components.bottomsheet.SheetDefaults.ContentTopPaddingNoHandle
import com.adevinta.spark.components.icons.Icon
import com.adevinta.spark.components.list.ListItem
import com.adevinta.spark.components.text.Text
import com.adevinta.spark.icons.HeartFill
import com.adevinta.spark.icons.LeboncoinIcons
import com.adevinta.spark.tools.modifiers.sparkUsageOverlay

/**
 *  BottomSheetScaffold is a composable that implements a scaffold with a bottom sheet.
 *  It is a wrapper around [androidx.compose.material3.BottomSheetScaffold].
 *  It provides a way to display a bottom sheet that can be swiped up and down.
 *  The scaffold can have a top bar, a screen content, a bottom sheet content, and a drag handle.
 *  The scaffold can also have a snackbar host.
 *
 * @param sheetContent the content of the bottom sheet
 * @param modifier the [Modifier] to be applied to the root of the scaffold
 * @param sheetPeekHeight the height of the bottom sheet when it is collapsed
 * @param scaffoldState the state of the bottom sheet scaffold
 * @param sheetSwipeEnabled whether the sheet swiping is enabled and should react to the user's
 *   input
 * @param sheetDragHandle optional visual marker to pull the scaffold's bottom sheet
 * @param topBar top app bar of the screen, typically a [com.adevinta.spark.components.appbar.TopAppBar]
 * @param snackbarHost component to host [androidx.compose.material3.Snackbar]s that are pushed to be
 *   shown via [androidx.compose.material3.SnackbarHostState.showSnackbar], typically a
 *   [androidx.compose.material3.SnackbarHost]
 * @param content content of the screen. The lambda receives a [PaddingValues] that should be
 *   applied to the content root via [androidx.compose.foundation.layout.padding] and
 *   [androidx.compose.foundation.layout.consumeWindowInsets] to properly offset top and bottom
 *   bars. If using [androidx.compose.foundation.verticalScroll], apply this modifier to the child
 *   of the scroll, and not on the scroll itself.
 *
 *  @sample com.adevinta.spark.samples.components.bottomsheet.BottomSheetScaffoldSample
 */
@Composable
@Suppress("MaterialComposableHasSparkReplacement") // We're wrapping the material component
@ExperimentalMaterial3Api
public fun BottomSheetScaffold(
    sheetContent: @Composable BoxScope.() -> Unit,
    modifier: Modifier = Modifier,
    sheetPeekHeight: Dp = BottomSheetDefaults.SheetPeekHeight,
    scaffoldState: BottomSheetScaffoldState = rememberBottomSheetScaffoldState(),
    sheetSwipeEnabled: Boolean = true,
    sheetDragHandle: @Composable (() -> Unit)? = { DragHandle() },
    topBar: @Composable (() -> Unit)? = null,
    snackbarHost: @Composable (androidx.compose.material3.SnackbarHostState) -> Unit = {
        androidx.compose.material3.SnackbarHost(it)
    },
    content: @Composable (PaddingValues) -> Unit,
) {
    androidx.compose.material3.BottomSheetScaffold(
        sheetPeekHeight = sheetPeekHeight,
        sheetContent = {
            Box {
                Box(
                    modifier = Modifier.padding(
                        top = if (sheetDragHandle != null) ContentTopPadding else ContentTopPaddingNoHandle,
                    ),
                ) {
                    sheetContent()
                }
                if (sheetDragHandle != null) {
                    Box(contentAlignment = TopCenter, modifier = Modifier.fillMaxWidth()) {
                        DragHandle()
                    }
                }
            }
        },
        modifier = modifier.sparkUsageOverlay(),
        scaffoldState = scaffoldState,
        sheetDragHandle = null,
        sheetSwipeEnabled = sheetSwipeEnabled,
        topBar = topBar,
        snackbarHost = snackbarHost,
    ) {
        content(it)
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Preview(
    group = "BottomSheet",
    name = "BottomSheetScaffold",
)
@Composable
internal fun BottomSheetPreview() {
    PreviewTheme(padding = PaddingValues()) {
        BottomSheetScaffold(
            sheetContent = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(700.dp),
                ) {
                    Text(
                        modifier = Modifier.align(TopCenter),
                        text = "Sheet Content",
                    )
                }
            },
            modifier = Modifier.fillMaxSize(),
            scaffoldState = rememberBottomSheetScaffoldState(
                bottomSheetState = rememberBottomSheetState(
                    initialValue = SheetValue.PartiallyExpanded,
                    enabledValues = setOf(SheetValue.PartiallyExpanded, SheetValue.Expanded),
                ),
            ),
        ) {
            LazyColumn {
                stickyHeader {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .background(Color.Green),
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Text(
                            text = "Screen Content",
                        )
                    }
                }
                items(50) {
                    ListItem(
                        headlineContent = { Text("Item $it") },
                        leadingContent = {
                            Icon(
                                LeboncoinIcons.HeartFill,
                                contentDescription = "Localized description",
                            )
                        },
                    )
                }
            }
        }
    }
}
