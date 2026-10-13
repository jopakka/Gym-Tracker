package fi.niemijoonas.gymtracker.feature.home

sealed interface HomeAction {
    data object StartNewWorkout : HomeAction
    data object RetryLoad : HomeAction
}
