package com.gymtracker.app.data.repository

import com.gymtracker.app.data.dao.ExerciseHistoryPoint
import com.gymtracker.app.data.dao.GymDao
import com.gymtracker.app.data.entity.*
import com.gymtracker.app.data.model.LoggedExerciseWithSets
import com.gymtracker.app.data.model.SessionDetail
import kotlinx.coroutines.flow.Flow

class GymRepository(private val dao: GymDao) {

    val allExercises: Flow<List<ExerciseEntity>> = dao.getAllExercises()
    val activeSplit: Flow<WorkoutSplitEntity?> = dao.getActiveSplit()
    val allSessions: Flow<List<WorkoutSessionEntity>> = dao.getAllSessions()

    fun getExercisesForCategory(category: String, targetMuscle: String): Flow<List<ExerciseEntity>> {
        return dao.getExercisesForCategory(category, targetMuscle)
    }

    suspend fun updateWorkoutSplit(splitType: String, daysCount: Int, routineDays: List<String>) {
        val splitEntity = WorkoutSplitEntity(
            id = 1, // Single active split row
            splitType = splitType,
            daysCount = daysCount,
            activeDayIndex = 0,
            routineDaysJson = routineDays.joinToString(",")
        )
        dao.setWorkoutSplit(splitEntity)
    }

    suspend fun saveWorkoutSession(
        dateIso: String,
        dayName: String,
        splitType: String,
        exerciseSetPairs: List<Pair<ExerciseEntity, List<LoggedSetEntity>>>,
        notes: String = ""
    ): Long {
        // Calculate total volume
        var totalVolume = 0.0
        exerciseSetPairs.forEach { (_, sets) ->
            sets.forEach { set ->
                if (set.isCompleted) {
                    totalVolume += set.weightKg * set.reps
                }
            }
        }

        val session = WorkoutSessionEntity(
            dateIso = dateIso,
            dayName = dayName,
            splitType = splitType,
            totalVolumeKg = totalVolume,
            notes = notes
        )
        val sessionId = dao.insertSession(session)

        val allSetsToInsert = mutableListOf<LoggedSetEntity>()
        exerciseSetPairs.forEach { (exercise, sets) ->
            sets.forEachIndexed { index, set ->
                allSetsToInsert.add(
                    set.copy(
                        sessionId = sessionId,
                        exerciseId = exercise.id,
                        setNumber = index + 1
                    )
                )
            }
        }
        dao.insertSets(allSetsToInsert)
        return sessionId
    }

    suspend fun getSessionDetailForDate(dateIso: String): SessionDetail? {
        val session = dao.getSessionForDate(dateIso) ?: return null
        val rawSets = dao.getSetsForSession(session.id)
        
        // Group sets by exercise
        val exerciseMap = mutableMapOf<Long, MutableList<LoggedSetEntity>>()
        rawSets.forEach { set ->
            exerciseMap.getOrPut(set.exerciseId) { mutableListOf() }.add(set)
        }

        // We fetch all exercises to map names
        val exerciseList = mutableListOf<LoggedExerciseWithSets>()
        // Simple mapping
        val allEx = dao.getAllExercises() // we will get from list
        // Note: For direct lookup in suspend function:
        exerciseMap.forEach { (exId, sets) ->
            // Create dummy or lookup
            val exEntity = ExerciseEntity(id = exId, name = "Exercise #$exId", targetMuscle = "", splitCategory = "", equipment = "")
            exerciseList.add(LoggedExerciseWithSets(exEntity, sets))
        }

        return SessionDetail(
            sessionId = session.id,
            dateIso = session.dateIso,
            dayName = session.dayName,
            splitType = session.splitType,
            totalVolumeKg = session.totalVolumeKg,
            notes = session.notes,
            exercises = exerciseList
        )
    }

    fun getSessionsForMonth(yearMonth: String): Flow<List<WorkoutSessionEntity>> {
        return dao.getSessionsForMonth(yearMonth)
    }

    fun getExerciseHistory(exerciseId: Long): Flow<List<ExerciseHistoryPoint>> {
        return dao.getExerciseHistoryRaw(exerciseId)
    }

    suspend fun insertCustomExercise(exercise: ExerciseEntity) {
        dao.insertExercises(listOf(exercise))
    }
}
