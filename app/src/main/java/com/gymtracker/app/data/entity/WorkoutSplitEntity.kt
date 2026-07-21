package com.gymtracker.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_splits")
data class WorkoutSplitEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val splitType: String, // "PPL", "Upper/Lower", "Arnold", "Full Body", "Custom"
    val daysCount: Int,
    val activeDayIndex: Int = 0,
    val routineDaysJson: String // Serialized list of days e.g., ["Push", "Pull", "Legs", "Rest"]
)
