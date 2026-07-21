package com.gymtracker.app.domain

import com.gymtracker.app.data.dao.ExerciseHistoryPoint
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class OverloadEngineTest {

    @Test
    fun test1RMCalculation() {
        // 80kg x 10 reps -> Epley 1RM = 80 * (1 + 10/30) = 80 * 1.3333 = 106.7 kg
        val oneRM = OverloadEngine.calculate1RM(80.0, 10)
        assertEquals(106.7, oneRM, 0.1)
    }

    @Test
    fun test1RMSingleRep() {
        val oneRM = OverloadEngine.calculate1RM(100.0, 1)
        assertEquals(100.0, oneRM, 0.01)
    }

    @Test
    fun testProgressiveOverloadRecommendationHighReps() {
        val history = listOf(
            ExerciseHistoryPoint("2026-07-20", 80.0, 10, 8.0)
        )
        val recommendation = OverloadEngine.generateRecommendation(history)
        assertNotNull(recommendation)
        assertEquals(82.5, recommendation!!.targetWeightKg, 0.01)
        assertEquals(6, recommendation.targetRepsMin)
    }

    @Test
    fun testProgressiveOverloadRecommendationModerateReps() {
        val history = listOf(
            ExerciseHistoryPoint("2026-07-20", 80.0, 7, 8.0)
        )
        val recommendation = OverloadEngine.generateRecommendation(history)
        assertNotNull(recommendation)
        assertEquals(80.0, recommendation!!.targetWeightKg, 0.01)
        assertEquals(8, recommendation.targetRepsMin)
    }
}
