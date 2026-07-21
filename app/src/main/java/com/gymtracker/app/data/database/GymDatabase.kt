package com.gymtracker.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.gymtracker.app.data.dao.GymDao
import com.gymtracker.app.data.entity.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        ExerciseEntity::class,
        WorkoutSplitEntity::class,
        WorkoutSessionEntity::class,
        LoggedSetEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class GymDatabase : RoomDatabase() {

    abstract fun gymDao(): GymDao

    companion object {
        @Volatile
        private var INSTANCE: GymDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): GymDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    GymDatabase::class.java,
                    "gym_tracker_db"
                )
                .addCallback(GymDatabaseCallback(scope))
                .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class GymDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateInitialData(database.gymDao())
                }
            }
        }

        suspend fun populateInitialData(dao: GymDao) {
            // Seed initial exercises
            if (dao.getExerciseCount() == 0) {
                dao.insertExercises(PrepopulatedData.INITIAL_EXERCISES)
            }
            // Seed default PPL split
            val defaultSplit = WorkoutSplitEntity(
                splitType = "PPL",
                daysCount = 6,
                activeDayIndex = 0,
                routineDaysJson = "Push,Pull,Legs,Push (Hypertrophy),Pull (Hypertrophy),Legs (Hypertrophy),Rest"
            )
            dao.setWorkoutSplit(defaultSplit)
        }
    }
}
