package fi.niemijoonas.gymtracker.core.ui.components

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fi.joonasniemi.gymtracker.assets.R
import fi.niemijoonas.gymtracker.core.designsystem.theme.GymTrackerTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> Picker(
    items: List<PickerData<T>>,
    selected: T?,
    onSelect: (T) -> Unit,
    label: @Composable (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    colors: PickerColors = PickerDefaults.colors(),
    shape: Shape = GymTrackerTheme.shapes.large,
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true,
    )
    val scope = rememberCoroutineScope()
    val interactionSource = remember { MutableInteractionSource() }

    val selectedItem = remember(selected, items) {
        if (selected == null) return@remember null
        items.find { it.data == selected }
    }

    var isExpanded by remember { mutableStateOf(false) }

    val closeSheet = {
        scope.launch { sheetState.hide() }.invokeOnCompletion {
            if (!sheetState.isVisible) isExpanded = false
        }
    }

    if (isExpanded) {
        PickerDataSelect(
            items = items,
            selected = selected,
            onDismissRequest = { isExpanded = false },
            sheetState = sheetState,
            onSelect = {
                onSelect(it)
                closeSheet()
            },
            colors = colors,
        )
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        if (label != null) {
            CompositionLocalProvider(
                LocalTextStyle provides GymTrackerTheme.typography.titleMedium,
            ) {
                Box(Modifier.padding(start = 6.dp)) {
                    label()
                }
            }
        }

        Row(
            modifier = Modifier
                .defaultMinSize(minHeight = 48.dp, minWidth = 48.dp)
                .fillMaxWidth()
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = { isExpanded = true },
                )
                .background(
                    color = colors.containerColor,
                    shape = shape,
                )
                .border(
                    width = 1.dp,
                    color = colors.borderColor,
                    shape = shape,
                )
                .clip(shape)
                .indication(
                    interactionSource = interactionSource,
                    indication = LocalIndication.current,
                )
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = selectedItem?.label.orEmpty(),
                modifier = Modifier.weight(1f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Icon(
                painter = painterResource(R.drawable.assets_outline_arrow_drop_down_24),
                contentDescription = null,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun <T> PickerDataSelect(
    onDismissRequest: () -> Unit,
    items: List<PickerData<T>>,
    onSelect: (T) -> Unit,
    selected: T?,
    sheetState: SheetState,
    colors: PickerColors,
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(top = 0.dp, start = 12.dp, end = 12.dp, bottom = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items.forEach {
                PickerItem(
                    data = it,
                    onClick = { onSelect(it.data) },
                    colors = colors,
                    isSelected = selected == it.data,
                )
            }
        }
    }
}

@Composable
private fun <T> PickerItem(
    data: PickerData<T>,
    onClick: () -> Unit,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    shape: Shape = GymTrackerTheme.shapes.small,
    colors: PickerColors = PickerDefaults.colors(),
) {
    val interactionSource = remember { MutableInteractionSource() }

    Row(
        modifier = modifier
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
            .defaultMinSize(minHeight = 48.dp)
            .background(
                color = colors.itemContainerColor(isSelected),
                shape = shape,
            )
            .clip(shape)
            .indication(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
            )
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CompositionLocalProvider(
            LocalContentColor provides colors.itemContentColor(isSelected),
        ) {
            Text(
                text = data.label,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Immutable
data class PickerColors(
    val containerColor: Color,
    val contentColor: Color,
    val borderColor: Color,

    val itemContainerColor: Color,
    val itemContentColor: Color,
    val itemSelectedContainerColor: Color,
    val itemSelectedContentColor: Color,
)

private fun PickerColors.itemContainerColor(isSelected: Boolean): Color =
    if (isSelected) itemSelectedContainerColor else itemContainerColor

private fun PickerColors.itemContentColor(isSelected: Boolean): Color =
    if (isSelected) itemSelectedContentColor else itemContentColor

object PickerDefaults {
    @Composable
    fun colors(
        containerColor: Color = GymTrackerTheme.colorScheme.surfaceContainer,
        contentColor: Color = contentColorFor(containerColor),
        borderColor: Color = GymTrackerTheme.colorScheme.outline,
        itemContainerColor: Color = GymTrackerTheme.colorScheme.surface,
        itemContentColor: Color = contentColorFor(itemContainerColor),
        itemSelectedContainerColor: Color = GymTrackerTheme.colorScheme.primaryContainer,
        itemSelectedContentColor: Color = contentColorFor(itemSelectedContainerColor),
    ): PickerColors = PickerColors(
        containerColor = containerColor,
        contentColor = contentColor,
        borderColor = borderColor,
        itemContainerColor = itemContainerColor,
        itemContentColor = itemContentColor,
        itemSelectedContainerColor = itemSelectedContainerColor,
        itemSelectedContentColor = itemSelectedContentColor,
    )
}

@Composable
fun <T> rememberPickerItems(
    items: List<T>,
    label: (T) -> String,
) = remember(
    items,
    label,
) {
    items.map {
        PickerData(
            data = it,
            label = label(it),
        )
    }
}

@Preview
@Composable
private fun PickerPreview() {
    GymTrackerTheme {
        Column(
            modifier = Modifier.width(300.dp),
        ) {
            Picker(
                items = listOf(
                    PickerData(data = 1, label = "Item 1"),
                    PickerData(data = 2, label = "Item 2"),
                    PickerData(data = 3, label = "Item 3"),
                ),
                selected = 2,
                onSelect = {},
                label = { Text("Label") },
            )
        }
    }
}