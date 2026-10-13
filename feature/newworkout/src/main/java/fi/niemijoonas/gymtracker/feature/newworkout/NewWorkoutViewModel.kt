package fi.niemijoonas.gymtracker.feature.newworkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fi.niemijoonas.gymtracker.core.data.exercises.ExercisesRepository
import fi.niemijoonas.gymtracker.core.data.workouts.WorkoutsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NewWorkoutViewModel(
    private val exercisesRepository: ExercisesRepository,
    private val workoutsRepository: WorkoutsRepository,
) : ViewModel() {
    private val _events = Channel<NewWorkoutEvent>(Channel.UNLIMITED)
    val events = _events.receiveAsFlow()
    private val _state = MutableStateFlow(NewWorkoutState())
    val state = _state.asStateFlow()
    private var loadJob: Job? = null

    init { loadExercises() }

    private fun loadExercises() {
        loadJob?.cancel()
        _state.update { it.copy(isLoading = true, error = null) }
        loadJob = viewModelScope.launch {
            try {
                exercisesRepository.observeExercises().collect { exercises ->
                    _state.update { it.copy(exercises = exercises, isLoading = false) }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = NewWorkoutError.LOAD) }
            }
        }
    }

    fun onAction(action: NewWorkoutAction) {
        if (_state.value.isSaving) return
        when (action) {
            is NewWorkoutAction.SelectExercise -> _state.update {
                it.copy(selectedExercise = action.exercise, error = null)
            }
            NewWorkoutAction.AddSelectedExercise -> {
                val exercise = _state.value.selectedExercise ?: return
                save { exercise.id }
            }
            is NewWorkoutAction.CreateAndAddExercise -> {
                val name = action.name.trim()
                if (name.isEmpty() || _state.value.isLoading) return
                if (_state.value.exercises.any { it.name.equals(name, ignoreCase = true) }) {
                    _state.update { it.copy(error = NewWorkoutError.DUPLICATE_NAME) }
                    return
                }
                save {
                    val exercise = exercisesRepository.createExercise(name)
                    _state.update { it.copy(selectedExercise = exercise) }
                    exercise.id
                }
            }
            NewWorkoutAction.RetryLoad -> loadExercises()
        }
    }

    private fun save(exerciseId: suspend () -> String) {
        _state.update { it.copy(isSaving = true, error = null) }
        viewModelScope.launch {
            try {
                workoutsRepository.addExerciseToday(exerciseId())
                _events.send(NewWorkoutEvent.ExerciseAdded)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.update { it.copy(error = NewWorkoutError.SAVE) }
            } finally {
                _state.update { it.copy(isSaving = false) }
            }
        }
    }
}
