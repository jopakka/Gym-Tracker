package di

import fi.niemijoonas.gymtracker.feature.newexercise.NewExerciseViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val featureNewExerciseModule = module {
    viewModelOf(::NewExerciseViewModel)
}