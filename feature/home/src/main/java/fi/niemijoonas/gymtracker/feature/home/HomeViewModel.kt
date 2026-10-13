package fi.niemijoonas.gymtracker.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fi.niemijoonas.gymtracker.core.data.workouts.WorkoutsRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(workoutsRepository: WorkoutsRepository) : ViewModel() {
    private val _events = Channel<HomeEvents>(Channel.UNLIMITED)
    val events = _events.receiveAsFlow()

    private val retries = MutableStateFlow(0)

    @OptIn(ExperimentalCoroutinesApi::class)
    val state = retries.flatMapLatest {
        workoutsRepository.observeTodayExercises()
        .map { HomeState(exercises = it, isLoading = false) }
        .onStart { emit(HomeState()) }
        .catch { emit(HomeState(isLoading = false, hasError = true)) }
    }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeState())

    fun onAction(action: HomeAction) {
        when (action) {
            HomeAction.RetryLoad -> retries.value += 1
            HomeAction.StartNewWorkout -> viewModelScope.launch {
                _events.send(HomeEvents.StartNewWorkout)
            }
        }
    }
}
