package fi.niemijoonas.gymtracker.feature.newexercise

sealed interface NewExerciseAction {
    data class CreateExercise(val name: String) : NewExerciseAction
}