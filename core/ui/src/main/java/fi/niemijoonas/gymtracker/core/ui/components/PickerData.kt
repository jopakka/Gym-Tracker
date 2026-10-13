package fi.niemijoonas.gymtracker.core.ui.components

import androidx.compose.runtime.Immutable

@Immutable
data class PickerData<T>(
    val data: T,
    val label: String,
)
