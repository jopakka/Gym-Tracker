package di

import fi.niemijoonas.gymtracker.feature.newworkout.NewWorkoutViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val featureNewWorkoutModule = module {
    viewModelOf(::NewWorkoutViewModel)
}