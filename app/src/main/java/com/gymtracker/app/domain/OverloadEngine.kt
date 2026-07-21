package com.gymtracker.app.domain

import com.gymtracker.app.data.dao.ExerciseHistoryPoint
import kotlin.math.roundToInt

data class OverloadRecommendation(
    val lastSessionWeightKg: Double,
    val lastSessionReps: Int,
    val targetWeightKg: Double,
    val targetRepsMin: Int,
    val targetRepsMax: Int,
    val rationale: String,
    val estimated1RM: Double
)

object OverloadEngine {

    /**
     * Calculates Estimated 1 Rep Max using Epley Formula: 1RM = Weight * (1 + Reps / 30.0)
     */
    fun calculate1RM(weightKg: Double, reps: Int): Double {
        if (reps <= 0 || weightKg <= 0) return 0.0
        if (reps == 1) return weightKg
        val epley1RM = weightKg * (1.0 + (reps / 30.0))
        return (epley1RM * 10.0).roundToInt() / 10.0
    }

    /**
     * Generates a Progressive Overload target recommendation based on recent performance history.
     */
    fun generateRecommendation(history: List<ExerciseHistoryPoint>): OverloadRecommendation? {
        if (history.isEmpty()) return null

        // Find the maximum performance set from the latest date
        val latestDate = history.last().dateIso
        val latestSessionSets = history.filter { it.dateIso == latestDate }
        val maxSet = latestSessionSets.maxByOrNull { calculate1RM(it.weightKg, it.reps) } ?: return null

        val lastWeight = maxSet.weightKg
        val lastReps = maxSet.reps
        val est1RM = calculate1RM(lastWeight, lastReps)

        // Progressive Overload strategy (Double Progression):
        // If reps achieved was >= 10, bump weight up by 2.5kg and reset reps to 6-8 range.
        // If reps were between 6 and 9, aim to add +1 or +2 reps at the same weight before bumping weight.
        return when {
            lastReps >= 10 -> {
                val newWeight = lastWeight + 2.5
                OverloadRecommendation(
                    lastSessionWeightKg = lastWeight,
                    lastSessionReps = lastReps,
                    targetWeightKg = newWeight,
                    targetRepsMin = 6,
                    targetRepsMax = 8,
                    rationale = "You hit $lastReps reps last time! Increase weight by +2.5kg and aim for 6-8 reps.",
                    estimated1RM = est1RM
                )
            }
            lastReps >= 6 -> {
                OverloadRecommendation(
                    lastSessionWeightKg = lastWeight,
                    lastSessionReps = lastReps,
                    targetWeightKg = lastWeight,
                    targetRepsMin = lastReps + 1,
                    targetRepsMax = 10,
                    rationale = "Maintain ${lastWeight}kg and aim for ${lastReps + 1} reps to master the load.",
                    estimated1RM = est1RM
                )
            }
            else -> {
                OverloadRecommendation(
                    lastSessionWeightKg = lastWeight,
                    lastSessionReps = lastReps,
                    targetWeightKg = lastWeight,
                    targetRepsMin = 6,
                    targetRepsMax = 8,
                    rationale = "Focus on form and build strength consistency at ${lastWeight}kg for 6 reps.",
                    estimated1RM = est1RM
                )
            }
        }
    }
}
