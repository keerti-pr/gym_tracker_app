package com.gymtracker.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.gymtracker.app.ui.navigation.MainNavGraph
import com.gymtracker.app.ui.theme.GymTrackerTheme
import com.gymtracker.app.viewmodel.GymViewModel
import com.gymtracker.app.viewmodel.ViewModelFactory

class MainActivity : ComponentActivity() {

    private val gymViewModel: GymViewModel by viewModels {
        ViewModelFactory((application as GymApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GymTrackerTheme {
                MainNavGraph(viewModel = gymViewModel)
            }
        }
    }
}
