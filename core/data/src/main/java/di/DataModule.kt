package di

import fi.niemijoonas.gymtracker.core.data.exercises.ExercisesDataSource
import fi.niemijoonas.gymtracker.core.data.exercises.ExercisesRepository
import fi.niemijoonas.gymtracker.core.data.exercises.LocalExercisesDataSource
import fi.niemijoonas.gymtracker.core.data.workouts.LocalWorkoutsDataSource
import fi.niemijoonas.gymtracker.core.data.workouts.WorkoutsDataSource
import fi.niemijoonas.gymtracker.core.data.workouts.WorkoutsRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val dataModule = module {
    includes(
        databaseModule,
    )

    singleOf(::ExercisesRepository)
    singleOf(::WorkoutsRepository)
    singleOf(::LocalExercisesDataSource) bind ExercisesDataSource::class
    singleOf(::LocalWorkoutsDataSource) bind WorkoutsDataSource::class
}