package com.gymtracker.app.domain

import com.gymtracker.app.data.entity.ExerciseEntity

data class SplitRoutinePreset(
    val splitName: String,
    val description: String,
    val defaultDays: List<String>
)

object RecommendationEngine {

    val AVAILABLE_PRESETS = listOf(
        SplitRoutinePreset(
            splitName = "Push / Pull / Legs (PPL)",
            description = "High frequency 6-day split optimal for hypertrophy and muscle balance.",
            defaultDays = listOf("Push", "Pull", "Legs", "Push (Upper Focus)", "Pull (Volume)", "Legs (Hamstring Focus)", "Rest")
        ),
        SplitRoutinePreset(
            splitName = "Upper / Lower",
            description = "Flexible 4-day split balancing upper body compound lifts with lower body power.",
            defaultDays = listOf("Upper Power", "Lower Power", "Rest", "Upper Hypertrophy", "Lower Hypertrophy", "Rest", "Rest")
        ),
        SplitRoutinePreset(
            splitName = "Arnold Split",
            description = "Classic chest & back day, shoulders & arms day, and legs day.",
            defaultDays = listOf("Chest & Back", "Shoulders & Arms", "Legs & Core", "Chest & Back", "Shoulders & Arms", "Legs", "Rest")
        ),
        SplitRoutinePreset(
            splitName = "Full Body",
            description = "3-day split hitting every major muscle group each session for max efficiency.",
            defaultDays = listOf("Full Body A", "Rest", "Full Body B", "Rest", "Full Body C", "Rest", "Rest")
        )
    )

    /**
     * Filters and ranks exercise recommendations based on the current day's target category/muscles.
     */
    fun getRecommendedExercisesForDay(
        dayTitle: String,
        allExercises: List<ExerciseEntity>
    ): List<ExerciseEntity> {
        val query = dayTitle.lowercase()
        return when {
            query.contains("push") -> {
                allExercises.filter { it.splitCategory.equals("Push", ignoreCase = true) || it.targetMuscle in listOf("Chest", "Shoulders", "Triceps") }
            }
            query.contains("pull") -> {
                allExercises.filter { it.splitCategory.equals("Pull", ignoreCase = true) || it.targetMuscle in listOf("Back", "Biceps") }
            }
            query.contains("leg") || query.contains("lower") -> {
                allExercises.filter { it.splitCategory.equals("Legs", ignoreCase = true) || it.targetMuscle in listOf("Quads", "Hamstrings", "Calves", "Abs") }
            }
            query.contains("upper") -> {
                allExercises.filter { it.targetMuscle in listOf("Chest", "Back", "Shoulders", "Biceps", "Triceps") }
            }
            query.contains("chest") && query.contains("back") -> {
                allExercises.filter { it.targetMuscle in listOf("Chest", "Back") }
            }
            query.contains("arm") || query.contains("shoulder") -> {
                allExercises.filter { it.targetMuscle in listOf("Shoulders", "Biceps", "Triceps") }
            }
            else -> allExercises
        }
    }
}
