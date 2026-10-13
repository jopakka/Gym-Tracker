package fi.niemijoonas.gymtracker.core.model

import kotlin.time.Instant

data class Workout(
    val timestamp: Instant,
    val name: String,
    val workoutId: String = "",
)
