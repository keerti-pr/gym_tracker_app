package com.gymtracker.app

import android.app.Application
import com.gymtracker.app.data.database.GymDatabase
import com.gymtracker.app.data.repository.GymRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class GymApplication : Application() {
    private val applicationScope = CoroutineScope(SupervisorJob())

    val database by lazy { GymDatabase.getDatabase(this, applicationScope) }
    val repository by lazy { GymRepository(database.gymDao()) }
}
