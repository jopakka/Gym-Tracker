package fi.niemijoonas.gymtracker.feature.home

sealed interface HomeEvents {
    data object StartNewWorkout : HomeEvents
}