package fi.niemijoonas.gymtracker.core.data.workouts

import fi.niemijoonas.gymtracker.core.model.Exercise
import fi.niemijoonas.gymtracker.core.model.ExerciseWithSets
import kotlin.time.Duration
import kotlin.time.Instant
import java.time.ZoneId
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.ExperimentalCoroutinesApi

class WorkoutsRepository(
    private val dataSource: WorkoutsDataSource,
) {
    @OptIn(ExperimentalCoroutinesApi::class)
    fun observeTodayExercises() = flow {
        while (true) {
            emit(todayBounds())
            delay(30_000)
        }
    }.distinctUntilChanged().flatMapLatest { (start, end) ->
        dataSource.observeExercisesForDay(start, end)
    }

    suspend fun addExerciseToday(exerciseId: String) {
        val now = java.time.Instant.now()
        val (start, end) = todayBounds(now)
        dataSource.addExerciseForDay(start, end, Instant.fromEpochMilliseconds(now.toEpochMilli()), exerciseId)
    }

    suspend fun createWorkout(
        date: Instant,
        duration: Duration,
        exercises: List<ExerciseWithSets>,
    ) {
        dataSource.createWorkout(date = date, duration = duration, exercises = exercises)
    }
}

internal fun todayBounds(
    now: java.time.Instant = java.time.Instant.now(),
    zone: ZoneId = ZoneId.systemDefault(),
): Pair<Instant, Instant> {
    val date = now.atZone(zone).toLocalDate()
    return Instant.fromEpochMilliseconds(date.atStartOfDay(zone).toInstant().toEpochMilli()) to
        Instant.fromEpochMilliseconds(date.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli())
}
