package com.gymtracker.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_sessions")
data class WorkoutSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dateIso: String, // YYYY-MM-DD
    val dayName: String, // e.g. "Push Day A"
    val splitType: String, // "PPL"
    val startTimeMillis: Long = System.currentTimeMillis(),
    val endTimeMillis: Long = System.currentTimeMillis(),
    val totalVolumeKg: Double = 0.0,
    val notes: String = ""
)
