package fi.niemijoonas.gymtracker.feature.newexercise

import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fi.niemijoonas.gymtracker.core.data.exercises.ExercisesRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber

class NewExerciseViewModel(
    private val exercisesRepository: ExercisesRepository,
) : ViewModel() {
    private val _events = Channel<NewExerciseEvent>(Channel.UNLIMITED)
    val events = _events.receiveAsFlow()

    private var _hasInitialDataLoaded = false

    private val _state = MutableStateFlow(NewExerciseState())
    val state: StateFlow<NewExerciseState> = _state
        .onStart {
            if (!_hasInitialDataLoaded) {
                /** Load initial data here */
                _hasInitialDataLoaded = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = NewExerciseState()
        )

    fun onAction(action: NewExerciseAction) {
        when (action) {
            is NewExerciseAction.CreateExercise -> onCreateExercise(action.name)
        }
    }

    private fun onCreateExercise(name: String) {
        if (state.value.isCreatingExercise) return

        updateIsCreatingExercise(true)

        viewModelScope.launch {
            if (name.isBlank()) {
                Timber.e("Exercise name is blank")
                updateIsCreatingExercise(false)
                return@launch
            }

            try {
                exercisesRepository.createExercise(name = name.trim())
                _events.send(NewExerciseEvent.ExerciseCreated)
            } catch (e: Exception) {
                Timber.e(e, "Failed to create exercise")
            } finally {
                updateIsCreatingExercise(false)
            }
        }
    }

    private fun updateIsCreatingExercise(value: Boolean) {
        _state.update { it.copy(isCreatingExercise = value) }
    }
}