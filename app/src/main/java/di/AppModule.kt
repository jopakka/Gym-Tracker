package di

import org.koin.dsl.module

val appModule = module {
    includes(
        dataModule,
        featureHomeModule,
        featureNewExerciseModule,
        featureNewWorkoutModule,
    )
}