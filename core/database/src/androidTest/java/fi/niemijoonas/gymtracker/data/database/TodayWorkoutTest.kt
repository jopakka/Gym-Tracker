package fi.niemijoonas.gymtracker.data.database

import androidx.room.Room
import androidx.test.platform.app.InstrumentationRegistry
import fi.niemijoonas.gymtracker.data.database.model.ExerciseEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import kotlin.time.Instant

class TodayWorkoutTest {
    private lateinit var database: AppDatabase
    private val start = Instant.parse("2026-10-13T00:00:00Z")
    private val end = Instant.parse("2026-10-14T00:00:00Z")

    @Before
    fun setUp() {
        database = Room.inMemoryDatabaseBuilder(
            InstrumentationRegistry.getInstrumentation().targetContext,
            AppDatabase::class.java,
        ).build()
    }

    @After
    fun tearDown() { database.close() }

    @Test
    fun addingExercises_reusesWorkoutAndPreventsDuplicates() = runBlocking {
        val squat = ExerciseEntity(name = "Squat")
        val press = ExerciseEntity(name = "Press")
        database.exerciseDao().insertAll(squat, press)
        val dao = database.workoutDao()
        dao.addExerciseForDay(start, end, start, squat.exerciseId)
        val workoutId = dao.findForDay(start, end)!!.workoutId
        dao.addExerciseForDay(start, end, start, squat.exerciseId)
        dao.addExerciseForDay(start, end, start, press.exerciseId)
        assertEquals(workoutId, dao.findForDay(start, end)!!.workoutId)
        assertEquals(listOf("Press", "Squat"), dao.observeExercisesForDay(start, end).first().map { it.name })
    }

    @Test
    fun nextDay_startsSeparateWorkoutAndExcludesPreviousDay() = runBlocking {
        val exercise = ExerciseEntity(name = "Squat")
        database.exerciseDao().insertAll(exercise)
        val dao = database.workoutDao()
        dao.addExerciseForDay(start, end, start, exercise.exerciseId)
        val tomorrowEnd = Instant.parse("2026-10-15T00:00:00Z")
        assertEquals(emptyList<String>(), dao.observeExercisesForDay(end, tomorrowEnd).first().map { it.name })
        dao.addExerciseForDay(end, tomorrowEnd, end, exercise.exerciseId)
        assertEquals(1, dao.observeExercisesForDay(end, tomorrowEnd).first().size)
        assertEquals(1, dao.observeExercisesForDay(start, end).first().size)
    }

    @Test
    fun invalidExercise_rollsBackNewWorkout() = runBlocking {
        val dao = database.workoutDao()
        try {
            dao.addExerciseForDay(start, end, start, "missing")
            org.junit.Assert.fail("Expected foreign key failure")
        } catch (_: android.database.sqlite.SQLiteConstraintException) {
            assertNull(dao.findForDay(start, end))
        }
    }
}
