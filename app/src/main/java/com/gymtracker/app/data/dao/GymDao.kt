package com.gymtracker.app.data.dao

import androidx.room.*
import com.gymtracker.app.data.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface GymDao {

    // Exercises
    @Query("SELECT * FROM exercises ORDER BY name ASC")
    fun getAllExercises(): Flow<List<ExerciseEntity>>

    @Query("SELECT * FROM exercises WHERE splitCategory = :category OR targetMuscle = :targetMuscle ORDER BY name ASC")
    fun getExercisesForCategory(category: String, targetMuscle: String): Flow<List<ExerciseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExercises(exercises: List<ExerciseEntity>)

    @Query("SELECT COUNT(*) FROM exercises")
    suspend fun getExerciseCount(): Int

    // Splits
    @Query("SELECT * FROM workout_splits LIMIT 1")
    fun getActiveSplit(): Flow<WorkoutSplitEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun setWorkoutSplit(split: WorkoutSplitEntity)

    // Workout Sessions
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: WorkoutSessionEntity): Long

    @Query("SELECT * FROM workout_sessions ORDER BY dateIso DESC, id DESC")
    fun getAllSessions(): Flow<List<WorkoutSessionEntity>>

    @Query("SELECT * FROM workout_sessions WHERE dateIso = :dateIso LIMIT 1")
    suspend fun getSessionForDate(dateIso: String): WorkoutSessionEntity?

    @Query("SELECT * FROM workout_sessions WHERE dateIso LIKE :yearMonth || '%'")
    fun getSessionsForMonth(yearMonth: String): Flow<List<WorkoutSessionEntity>>

    // Logged Sets
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSets(sets: List<LoggedSetEntity>)

    @Query("SELECT * FROM logged_sets WHERE sessionId = :sessionId ORDER BY exerciseId ASC, setNumber ASC")
    suspend fun getSetsForSession(sessionId: Long): List<LoggedSetEntity>

    @Query("""
        SELECT ls.* FROM logged_sets ls 
        INNER JOIN workout_sessions ws ON ls.sessionId = ws.id 
        WHERE ls.exerciseId = :exerciseId 
        ORDER BY ws.dateIso DESC, ls.setNumber ASC
    """)
    fun getSetsForExercise(exerciseId: Long): Flow<List<LoggedSetEntity>>

    @Query("""
        SELECT ws.dateIso, ls.weightKg, ls.reps, ls.rpe 
        FROM logged_sets ls 
        INNER JOIN workout_sessions ws ON ls.sessionId = ws.id 
        WHERE ls.exerciseId = :exerciseId 
        ORDER BY ws.dateIso ASC
    """)
    fun getExerciseHistoryRaw(exerciseId: Long): Flow<List<ExerciseHistoryPoint>>
}

data class ExerciseHistoryPoint(
    val dateIso: String,
    val weightKg: Double,
    val reps: Int,
    val rpe: Double
)
