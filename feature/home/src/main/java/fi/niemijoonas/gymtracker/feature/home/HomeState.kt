package fi.niemijoonas.gymtracker.feature.home

import androidx.compose.runtime.Immutable
import fi.niemijoonas.gymtracker.core.model.Exercise

@Immutable
data class HomeState(
    val exercises: List<Exercise> = emptyList(),
    val isLoading: Boolean = true,
    val hasError: Boolean = false,
)
