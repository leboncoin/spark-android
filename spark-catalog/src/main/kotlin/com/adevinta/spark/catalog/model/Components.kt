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
package com.adevinta.spark.catalog.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.adevinta.spark.InternalSparkApi
import com.adevinta.spark.catalog.R
import com.adevinta.spark.catalog.configurator.samples.animation.AnimatedCounterTextConfigurator
import com.adevinta.spark.catalog.configurator.samples.animation.PulseConfigurator
import com.adevinta.spark.catalog.configurator.samples.animation.ShakeConfigurator
import com.adevinta.spark.catalog.configurator.samples.bottomsheet.BottomSheetConfigurator
import com.adevinta.spark.catalog.configurator.samples.buttons.ButtonsConfigurator
import com.adevinta.spark.catalog.configurator.samples.buttons.IconButtonsConfigurator
import com.adevinta.spark.catalog.configurator.samples.buttons.IconToggleButtonsConfigurator
import com.adevinta.spark.catalog.configurator.samples.buttons.RebrandedButtonsConfigurator
import com.adevinta.spark.catalog.configurator.samples.buttons.RebrandedIconButtonsConfigurator
import com.adevinta.spark.catalog.configurator.samples.card.CardConfigurator
import com.adevinta.spark.catalog.configurator.samples.card.CardHighlightedConfigurator
import com.adevinta.spark.catalog.configurator.samples.chips.ChipsConfigurator
import com.adevinta.spark.catalog.configurator.samples.colorselector.ColorSelectorTestConfigurator
import com.adevinta.spark.catalog.configurator.samples.divider.DividerConfigurator
import com.adevinta.spark.catalog.configurator.samples.dotsindicator.DotsIndicatorConfigurator
import com.adevinta.spark.catalog.configurator.samples.fileupload.FileUploadConfigurator
import com.adevinta.spark.catalog.configurator.samples.gauge.GaugesConfigurator
import com.adevinta.spark.catalog.configurator.samples.image.AvatarConfigurator
import com.adevinta.spark.catalog.configurator.samples.image.ImageConfigurator
import com.adevinta.spark.catalog.configurator.samples.meter.MeterConfigurator
import com.adevinta.spark.catalog.configurator.samples.modal.ModalConfigurator
import com.adevinta.spark.catalog.configurator.samples.popover.PopoverConfigurator
import com.adevinta.spark.catalog.configurator.samples.progressbar.ProgressbarConfigurator
import com.adevinta.spark.catalog.configurator.samples.progresstracker.ProgressTrackerConfigurator
import com.adevinta.spark.catalog.configurator.samples.rating.RatingsConfigurator
import com.adevinta.spark.catalog.configurator.samples.segmentedcontrol.SegmentedControlConfigurator
import com.adevinta.spark.catalog.configurator.samples.slider.SlidersConfigurator
import com.adevinta.spark.catalog.configurator.samples.snackbar.SnackbarConfigurator
import com.adevinta.spark.catalog.configurator.samples.stepper.StepperConfigurators
import com.adevinta.spark.catalog.configurator.samples.tabs.TabsConfigurator
import com.adevinta.spark.catalog.configurator.samples.tags.TagsConfigurator
import com.adevinta.spark.catalog.configurator.samples.text.TextLinksConfigurator
import com.adevinta.spark.catalog.configurator.samples.textfields.ComboBoxConfigurators
import com.adevinta.spark.catalog.configurator.samples.textfields.MultiChoiceDropdownConfigurator
import com.adevinta.spark.catalog.configurator.samples.textfields.MultiChoiceDropdownWithSelectedConfigurator
import com.adevinta.spark.catalog.configurator.samples.textfields.SingleChoiceDropdownConfigurator
import com.adevinta.spark.catalog.configurator.samples.textfields.TextFieldsConfigurator
import com.adevinta.spark.catalog.configurator.samples.toggles.CheckboxCardConfigurator
import com.adevinta.spark.catalog.configurator.samples.toggles.CheckboxConfigurator
import com.adevinta.spark.catalog.configurator.samples.toggles.RadioButtonCardConfigurator
import com.adevinta.spark.catalog.configurator.samples.toggles.RadioButtonConfigurator
import com.adevinta.spark.catalog.configurator.samples.toggles.SwitchCardConfigurator
import com.adevinta.spark.catalog.configurator.samples.toggles.SwitchConfigurator
import com.adevinta.spark.catalog.configurator.samples.typography.TypographyConfigurator
import com.adevinta.spark.catalog.examples.samples.animation.AnimationExamples
import com.adevinta.spark.catalog.examples.samples.badge.BadgeExamples
import com.adevinta.spark.catalog.examples.samples.bottomsheet.BottomSheetExamples
import com.adevinta.spark.catalog.examples.samples.buttons.ButtonsExamples
import com.adevinta.spark.catalog.examples.samples.buttons.IconButtonsExamples
import com.adevinta.spark.catalog.examples.samples.buttons.RebrandedButtonsExamples
import com.adevinta.spark.catalog.examples.samples.buttons.RebrandedIconButtonsExamples
import com.adevinta.spark.catalog.examples.samples.card.CardExamples
import com.adevinta.spark.catalog.examples.samples.chips.ChipsExamples
import com.adevinta.spark.catalog.examples.samples.combobox.ComboBoxExample
import com.adevinta.spark.catalog.examples.samples.dialog.DialogsExamples
import com.adevinta.spark.catalog.examples.samples.divider.DividerExamples
import com.adevinta.spark.catalog.examples.samples.dotsindicator.DotsIndicatorExamples
import com.adevinta.spark.catalog.examples.samples.fileupload.FileUploadExamples
import com.adevinta.spark.catalog.examples.samples.gauge.SegmentedGaugeExamples
import com.adevinta.spark.catalog.examples.samples.icons.IconsExamples
import com.adevinta.spark.catalog.examples.samples.image.AvatarExamples
import com.adevinta.spark.catalog.examples.samples.meter.MeterExamples
import com.adevinta.spark.catalog.examples.samples.placeholder.PlaceholderExamples
import com.adevinta.spark.catalog.examples.samples.popover.PopoverExamples
import com.adevinta.spark.catalog.examples.samples.progressbar.ProgressbarExamples
import com.adevinta.spark.catalog.examples.samples.progresstracker.ProgressTrackerExamples
import com.adevinta.spark.catalog.examples.samples.rating.RatingExamples
import com.adevinta.spark.catalog.examples.samples.segmentedcontrol.SegmentedControlExamples
import com.adevinta.spark.catalog.examples.samples.slider.SlidersExamples
import com.adevinta.spark.catalog.examples.samples.snackbar.SnackbarExamples
import com.adevinta.spark.catalog.examples.samples.stepper.StepperExamples
import com.adevinta.spark.catalog.examples.samples.tabs.TabsExamples
import com.adevinta.spark.catalog.examples.samples.tags.TagsExamples
import com.adevinta.spark.catalog.examples.samples.text.TextLinksExamples
import com.adevinta.spark.catalog.examples.samples.textfields.DropdownsExamples
import com.adevinta.spark.catalog.examples.samples.textfields.TextFieldsExamples
import com.adevinta.spark.catalog.examples.samples.toggles.CheckboxExamples
import com.adevinta.spark.catalog.examples.samples.toggles.IconToggleButtonsExamples
import com.adevinta.spark.catalog.examples.samples.toggles.RadioButtonExamples
import com.adevinta.spark.catalog.examples.samples.toggles.SwitchExamples
import com.adevinta.spark.catalog.examples.samples.tokens.TokensExamples
import com.adevinta.spark.catalog.util.ComponentGuidelinesUrl
import com.adevinta.spark.catalog.util.PackageSummaryUrl
import com.adevinta.spark.catalog.util.SparkSourceUrl
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@InternalSparkApi
public data class Component(
    val id: String,
    val name: String,
    @StringRes val description: Int,
    val tintIcon: Boolean = true,
    @DrawableRes val illustration: Int? = R.drawable.spark_catalog_vignette_background,
    @DrawableRes val illustrationLarge: Int? = null,
    val guidelinesUrl: String,
    val docsUrl: String,
    val sourceUrl: String,
    val examples: List<Example>,
    val configurators: List<Configurator> = emptyList(),
)

private val Tokens = Component(
    id = "tokens",
    name = "Tokens",
    illustration = R.drawable.spark_catalog_illu_component_tokens,
    illustrationLarge = R.drawable.spark_catalog_illu_component_tokens_large,
    tintIcon = false,
    description = R.string.spark_catalog_component_tokens_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/3075e9-foundations",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.tokens/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/tokens/Color.kt",
    examples = TokensExamples,
    configurators = listOf(TypographyConfigurator),
)
private val Badges = Component(
    id = "badges",
    name = "Badges",
    illustration = R.drawable.spark_catalog_badge,
    illustrationLarge = R.drawable.spark_catalog_badge_large,
    description = R.string.spark_catalog_component_badge_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/8711ec-badge",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.badge/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/badge/Badge.kt",
    examples = BadgeExamples,
    configurators = emptyList(),
)

private val BottomSheets = Component(
    id = "bottomsheets",
    name = "BottomSheets",
    illustration = R.drawable.spark_catalog_bottomsheet,
    tintIcon = false,
    description = R.string.spark_catalog_component_bottomsheets_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/67d41e-bottom-sheet/b/02056b",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.bottom-sheet/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/bottomsheet/modal/ModalBottomSheet.kt",
    examples = BottomSheetExamples,
    configurators = listOf(BottomSheetConfigurator),
)

private val Buttons = Component(
    id = "buttons",
    name = "Buttons",
    illustration = R.drawable.spark_catalog_button,
    illustrationLarge = R.drawable.spark_catalog_button_large,
    tintIcon = false,
    description = R.string.spark_catalog_component_button_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/34b742-button/b/32e1a2",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.buttons/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/buttons/Button.kt",
    examples = ButtonsExamples + RebrandedButtonsExamples,
    configurators = ButtonsConfigurator + RebrandedButtonsConfigurator,
)

private val ComboBox = Component(
    id = "comboBox",
    name = "ComboBox",
    illustration = R.drawable.spark_catalog_combobox,
    illustrationLarge = R.drawable.spark_catalog_combobox_large,
    tintIcon = false,
    description = R.string.spark_catalog_component_combobox_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/3564d6-combobox-new/b/859fdd",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.textfields/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/textfields/ComboBox.kt",
    examples = ComboBoxExample,
    configurators = ComboBoxConfigurators,
)

private val Checkboxes = Component(
    id = "checkboxes",
    name = "Checkboxes",
    illustration = R.drawable.spark_catalog_checkbox,
    illustrationLarge = R.drawable.spark_catalog_checkbox_large,
    tintIcon = false,
    description = R.string.spark_catalog_component_checkbox_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/76f5a8-checkbox/b/98915d",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.toggles/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/toggles/CheckBox.kt",
    examples = CheckboxExamples,
    configurators = listOf(CheckboxConfigurator, CheckboxCardConfigurator),
)

private val Chips = Component(
    id = "chips",
    name = "Chips",
    illustration = R.drawable.spark_catalog_chip,
    illustrationLarge = R.drawable.spark_catalog_chip_large,
    description = R.string.spark_catalog_component_chips_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/17568d-chip",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.chips/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/chips/Chips.kt",
    examples = ChipsExamples,
    configurators = listOf(ChipsConfigurator),
)

private val Cards = Component(
    id = "cards",
    name = "Cards",
    illustration = R.drawable.spark_catalog_card,
    illustrationLarge = R.drawable.spark_catalog_card_large,
    description = R.string.spark_catalog_component_card_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/cards",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.card/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/card/Card.kt",
    examples = CardExamples,
    configurators = listOf(CardConfigurator, CardHighlightedConfigurator),
)

private val Dialogs = Component(
    id = "dialogs",
    name = "Dialogs",
    illustration = R.drawable.spark_catalog_alert_dialog,
    illustrationLarge = R.drawable.spark_catalog_alert_dialog_large,
    description = R.string.spark_catalog_component_dialog_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/2427e1-modaldialog/b/02a6bc",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.dialog/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/dialog/ModalScaffold.kt",
    examples = DialogsExamples,
    configurators = listOf(ModalConfigurator),
)

private val Dividers = Component(
    id = "dividers",
    name = "Dividers",
    illustration = R.drawable.spark_catalog_divider,
    illustrationLarge = R.drawable.spark_catalog_divider_large,
    description = R.string.spark_catalog_component_divider_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/867b47-divider",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.divider/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/divider/Divider.kt",
    examples = DividerExamples,
    configurators = listOf(DividerConfigurator),
)

private val DotsIndicator = Component(
    id = "dots-indicator",
    name = "Dots indicator",
    illustration = R.drawable.spark_catalog_dots_indicator,
    illustrationLarge = R.drawable.spark_catalog_dots_indicator_large,
    description = R.string.spark_catalog_component_dots_indicator_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/481e53-dots-indicator",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.dotsindicator/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/dotsindicator/DotsIndicator.kt",
    examples = DotsIndicatorExamples,
    configurators = listOf(DotsIndicatorConfigurator),
)

private val Dropdowns = Component(
    id = "dropdowns",
    name = "Dropdowns",
    illustration = R.drawable.spark_catalog_dropdown,
    illustrationLarge = R.drawable.spark_catalog_dropdown_large,
    description = R.string.spark_catalog_component_dropdowns_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/1186e1705/p/323b83-dropdown",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.dropdown/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/textfields/Dropdown.kt",
    examples = DropdownsExamples,
    configurators = persistentListOf(
        SingleChoiceDropdownConfigurator,
        MultiChoiceDropdownConfigurator,
        MultiChoiceDropdownWithSelectedConfigurator,
    ),
)

private val Animations = Component(
    id = "animations",
    name = "Animations",
    illustration = R.drawable.spark_catalog_motion,
    illustrationLarge = R.drawable.spark_catalog_motion_large,
    description = R.string.spark_catalog_component_animation_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/3075e9-foundations",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.animation/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/animation",
    examples = AnimationExamples,
    configurators = PulseConfigurator + ShakeConfigurator + AnimatedCounterTextConfigurator,
)

private val Icons = Component(
    id = "icons",
    name = "Icons",
    illustration = R.drawable.spark_catalog_icon,
    illustrationLarge = R.drawable.spark_catalog_icon_large,
    tintIcon = false,
    description = R.string.spark_catalog_component_iconbutton_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/2352e9-icon-button/b/32e1a2",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.iconbuttons/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/iconbuttons/IconButton.kt",
    examples = IconsExamples,
    configurators = emptyList(),
)

private val IconButtons = Component(
    id = "icon-buttons",
    name = "IconButtons",
    illustration = R.drawable.spark_catalog_icon_button,
    illustrationLarge = R.drawable.spark_catalog_icon_button_large,
    tintIcon = false,
    description = R.string.spark_catalog_component_iconbutton_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/2352e9-icon-button/b/32e1a2",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.iconbuttons/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/iconbuttons/IconButton.kt",
    examples = IconButtonsExamples + RebrandedIconButtonsExamples,
    configurators = listOf(IconButtonsConfigurator) + RebrandedIconButtonsConfigurator,
)

private val IconToggleButtons = Component(
    id = "icon-toggle-buttons",
    name = "IconToggleButtons",
    description = R.string.spark_catalog_component_icontogglebutton_description,
    illustration = R.drawable.spark_catalog_icon_button,
    illustrationLarge = R.drawable.spark_catalog_icon_button_large,
    tintIcon = false,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/2352e9-icon-button/b/32e1a2",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.iconbuttons/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/iconTogglebuttons/IconToggleButton.kt",
    examples = IconToggleButtonsExamples,
    configurators = listOf(IconToggleButtonsConfigurator),
)

private val Image = Component(
    id = "image",
    name = "Image",
    illustration = R.drawable.spark_catalog_image,
    illustrationLarge = R.drawable.spark_catalog_image_large,
    description = R.string.spark_catalog_component_image_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/096e9f-image",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.image/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/image/Image.kt",
    examples = emptyList(),
    configurators = listOf(ImageConfigurator),
)

private val Avatar = Component(
    id = "avatar",
    name = "Avatar",
    illustration = R.drawable.spark_catalog_avatar,
    illustrationLarge = R.drawable.spark_catalog_avatar_large,
    description = R.string.spark_catalog_component_avatar_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/096e9f-image",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.image/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/image/Avatar.kt",
    examples = AvatarExamples,
    configurators = listOf(AvatarConfigurator),
)

private val FileUpload = Component(
    id = "fileupload",
    name = "File upload",
    illustration = R.drawable.spark_catalog_fileupload,
    illustrationLarge = R.drawable.spark_catalog_fileupload_large,
    description = R.string.spark_catalog_component_image_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/096e9f-image",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.fileupload/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/fileupload/FileUpload.kt",
    examples = FileUploadExamples,
    configurators = listOf(FileUploadConfigurator),
)

private val Meter = Component(
    id = "meter",
    name = "Meter",
    illustration = R.drawable.spark_catalog_meter,
    illustrationLarge = R.drawable.spark_catalog_meter_large,
    description = R.string.spark_catalog_component_meter_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/35093b-circular-meter",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.meter/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/meter/Meter.kt",
    examples = MeterExamples,
    configurators = MeterConfigurator,
)

private val Popovers = Component(
    id = "popovers",
    name = "Popovers",
    illustration = R.drawable.spark_catalog_popover,
    illustrationLarge = R.drawable.spark_catalog_popover_large,
    tintIcon = false,
    description = R.string.spark_catalog_component_popovers_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/88a08c-popover/b/904ceb",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.popover/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/popover/Popover.kt",
    examples = PopoverExamples,
    configurators = listOf(PopoverConfigurator),
)

private val Progressbars = Component(
    id = "progressbars",
    name = "Progressbars",
    description = R.string.spark_catalog_component_progressbar_description,
    illustration = R.drawable.spark_catalog_progress_bar,
    illustrationLarge = R.drawable.spark_catalog_progress_bar_large,
    tintIcon = false,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/89544a-progress-bar/b/2873c8",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.progressbar/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/progressbar/Progressbar.kt",
    examples = ProgressbarExamples,
    configurators = listOf(ProgressbarConfigurator),
)

private val ProgressTracker = Component(
    id = "progress-tracker",
    name = "Progress Tracker",
    description = R.string.spark_catalog_component_progresstracker_description,
    illustration = R.drawable.spark_catalog_progress_trackers,
    illustrationLarge = R.drawable.spark_catalog_progress_trackers_large,
    tintIcon = false,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/549af2-progress-tracker/b/207b6b",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.progress.tracker/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/progress/tracker/ProgressbarTracker.kt",
    examples = ProgressTrackerExamples,
    configurators = listOf(ProgressTrackerConfigurator),
)

private val RadioButtons = Component(
    id = "radio-buttons",
    name = "Radio buttons",
    illustration = R.drawable.spark_catalog_radio_button,
    illustrationLarge = R.drawable.spark_catalog_radio_button_large,
    tintIcon = false,
    description = R.string.spark_catalog_component_radiobutton_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/98058f-radio-button/b/700a17",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.toggles/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/toggles/RadioButton.kt",
    examples = RadioButtonExamples,
    configurators = listOf(RadioButtonConfigurator, RadioButtonCardConfigurator),
)

private val Rating = Component(
    id = "ratings",
    name = "Ratings",
    illustration = R.drawable.spark_catalog_ratings,
    illustrationLarge = R.drawable.spark_catalog_ratings_large,
    tintIcon = false,
    description = R.string.spark_catalog_component_ratingdisplay_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/63e136-rating/b/51f5d8",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.rating/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/rating/RatingDisplay.kt",
    examples = RatingExamples,
    configurators = listOf(RatingsConfigurator),
)

private val SegmentedGauge = Component(
    id = "gauge",
    name = "Segmented Gauge",
    illustration = R.drawable.spark_catalog_gauge,
    illustrationLarge = R.drawable.spark_catalog_gauge_large,
    description = R.string.spark_catalog_component_segmentedgauge_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/43dea8-segmentedgauge",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.gauge/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/gauge/SegmentedGauge.kt",
    examples = SegmentedGaugeExamples,
    configurators = listOf(GaugesConfigurator),
)

private val SegmentedControl = Component(
    id = "segmented-control",
    name = "Segmented Control",
    illustration = R.drawable.spark_catalog_segmented_control,
    illustrationLarge = R.drawable.spark_catalog_segmented_control_large,
    description = R.string.spark_catalog_component_segmentedcontrol_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/segmented-control",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.segmentedcontrol/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/segmentedcontrol/SegmentedControl.kt",
    examples = SegmentedControlExamples,
    configurators = listOf(SegmentedControlConfigurator),
)

private val Skeletons = Component(
    id = "skeleton",
    name = "Skeletons",
    illustration = R.drawable.spark_catalog_skeleton,
    illustrationLarge = R.drawable.spark_catalog_skeleton_large,
    description = R.string.spark_catalog_component_placeholder_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/43dea8-skeleton",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.placeholder/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/placeholder/Placeholder.kt",
    examples = PlaceholderExamples,
    configurators = emptyList(),
)

private val Sliders = Component(
    id = "slider",
    name = "Slider",
    illustration = R.drawable.spark_catalog_slider,
    illustrationLarge = R.drawable.spark_catalog_slider_large,
    description = R.string.spark_catalog_component_slider_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/25cceb-slider/b/",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.slider/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/slider/Slider.kt",
    examples = SlidersExamples,
    configurators = listOf(SlidersConfigurator),
)

private val Snackbars = Component(
    id = "snackbars",
    name = "Snackbars",
    illustration = R.drawable.spark_catalog_snackbar,
    illustrationLarge = R.drawable.spark_catalog_snackbar_large,
    description = R.string.spark_catalog_component_snackbar_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/36d4af-snackbar",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.snackbars/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/snackbars/Snackbar.kt",
    examples = SnackbarExamples,
    configurators = listOf(SnackbarConfigurator),
)

private val Stepper = Component(
    id = "steppers",
    name = "Steppers",
    illustration = R.drawable.spark_catalog_stepper,
    illustrationLarge = R.drawable.spark_catalog_stepper_large,
    description = R.string.spark_catalog_component_stepper_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/82fbf6-stepper",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.stepper/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/stepper/Stepper.kt",
    examples = StepperExamples,
    configurators = StepperConfigurators,
)

private val Switches = Component(
    id = "switches",
    name = "Switches",
    illustration = R.drawable.spark_catalog_toggle_switch,
    illustrationLarge = R.drawable.spark_catalog_toggle_switch_large,
    tintIcon = false,
    description = R.string.spark_catalog_component_switch_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/58a2c6-switch/b/700a17",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.toggles/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/components/toggles/Switch.kt",
    examples = SwitchExamples,
    configurators = listOf(SwitchConfigurator, SwitchCardConfigurator),
)

private val Tabs = Component(
    id = "tabs",
    name = "Tabs",
    illustration = R.drawable.spark_catalog_tab,
    illustrationLarge = R.drawable.spark_catalog_tab_large,
    description = R.string.spark_catalog_component_tab_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/7461a4-tabs/b/98915d",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.tab/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/tab/Tab.kt",
    examples = TabsExamples,
    configurators = listOf(TabsConfigurator),
)

private val Tags = Component(
    id = "tags",
    name = "Tags",
    description = R.string.spark_catalog_component_tag_description,
    illustration = R.drawable.spark_catalog_tag,
    illustrationLarge = R.drawable.spark_catalog_tag_large,
    tintIcon = false,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/295e88-tag/b/86ead2",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.tags/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/tags/Tag.kt",
    examples = TagsExamples,
    configurators = listOf(TagsConfigurator),
)

private val TextFields = Component(
    id = "textFields",
    name = "TextFields",
    illustration = R.drawable.spark_catalog_input_textfield,
    illustrationLarge = R.drawable.spark_catalog_input_textfield_large,
    description = R.string.spark_catalog_component_textfield_description,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/773c60-input--text-field/b/0658e2",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.textfields/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/textfields/TextField.kt",
    examples = TextFieldsExamples,
    configurators = listOf(TextFieldsConfigurator),
)

private val TextLinks = Component(
    id = "textLinks",
    name = "TextLinks",
    description = R.string.spark_catalog_component_textlink_description,
    illustration = R.drawable.spark_catalog_textlink,
    illustrationLarge = R.drawable.spark_catalog_textlink_large,
    tintIcon = false,
    guidelinesUrl = "$ComponentGuidelinesUrl/p/75ed11-textlink/b/403107",
    docsUrl = "$PackageSummaryUrl/com.adevinta.spark.components.text/index.html",
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/components/text/TextLink.kt",
    examples = TextLinksExamples,
    configurators = listOf(TextLinksConfigurator),
)

private val ColorSelectorTest = Component(
    id = "color-selector-test",
    name = "Color Selector Test",
    illustration = R.drawable.spark_catalog_button, // Using button icon as placeholder
    illustrationLarge = R.drawable.spark_catalog_button_large,
    description = R.string.spark_catalog_component_color_selector_test_description,
    guidelinesUrl = "#", // Placeholder
    docsUrl = "#", // Placeholder
    sourceUrl = "$SparkSourceUrl/kotlin/com/adevinta/spark/catalog/ui/ColorSelector.kt",
    examples = emptyList(), // No examples for test component
    configurators = listOf(ColorSelectorTestConfigurator),
)

/** Components for the catalog, ordered alphabetically by name. */
@InternalSparkApi
public val Components: ImmutableList<Component> by lazy(mode = LazyThreadSafetyMode.NONE) {

    persistentListOf(
        Animations,
        Tokens,
        Badges,
        BottomSheets,
        Buttons,
        Cards,
        ColorSelectorTest,
        ComboBox,
        Checkboxes,
        Chips,
        Dialogs,
        Dividers,
        DotsIndicator,
        Dropdowns,
        Icons,
        IconButtons,
        IconToggleButtons,
        Image,
        Avatar,
        FileUpload,
        Meter,
        Popovers,
        Progressbars,
        ProgressTracker,
        RadioButtons,
        Rating,
        SegmentedControl,
        SegmentedGauge,
        Skeletons,
        Sliders,
        Snackbars,
        Stepper,
        Switches,
        Tabs,
        Tags,
        TextFields,
        TextLinks,
    )
}
