package com.gymtracker.app.data.model

import com.gymtracker.app.data.entity.ExerciseEntity
import com.gymtracker.app.data.entity.LoggedSetEntity

data class LoggedExerciseWithSets(
    val exercise: ExerciseEntity,
    val sets: List<LoggedSetEntity>
)

data class SessionDetail(
    val sessionId: Long,
    val dateIso: String,
    val dayName: String,
    val splitType: String,
    val totalVolumeKg: Double,
    val notes: String,
    val exercises: List<LoggedExerciseWithSets>
)
