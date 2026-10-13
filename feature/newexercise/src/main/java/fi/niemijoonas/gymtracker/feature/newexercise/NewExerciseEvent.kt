package fi.niemijoonas.gymtracker.feature.newexercise

sealed interface NewExerciseEvent {
    data object ExerciseCreated : NewExerciseEvent
}