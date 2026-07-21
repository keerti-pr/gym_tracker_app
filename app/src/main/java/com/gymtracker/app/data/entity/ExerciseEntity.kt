package com.gymtracker.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "exercises")
data class ExerciseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val targetMuscle: String, // e.g., Chest, Back, Quads, Hamstrings, Shoulders, Biceps, Triceps, Calves, Abs
    val splitCategory: String, // Push, Pull, Legs, Upper, Lower, FullBody, Arms
    val equipment: String, // Barbell, Dumbbell, Machine, Cable, Bodyweight
    val description: String = "",
    val tips: String = ""
)
