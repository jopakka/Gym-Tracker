package fi.niemijoonas.gymtracker.feature.newworkout

sealed interface NewWorkoutEvent {
    data object ExerciseAdded : NewWorkoutEvent
}
