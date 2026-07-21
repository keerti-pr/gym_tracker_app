package com.gymtracker.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gymtracker.app.ui.components.CalendarGrid
import com.gymtracker.app.ui.theme.AccentGreen
import com.gymtracker.app.ui.theme.SecondaryCyan
import com.gymtracker.app.ui.theme.SurfaceDark
import com.gymtracker.app.ui.theme.TextSecondary
import com.gymtracker.app.viewmodel.GymViewModel
import java.time.YearMonth

@Composable
fun CalendarScreen(viewModel: GymViewModel) {
    val allSessions by viewModel.allSessions.collectAsState()
    val selectedDateIso by viewModel.selectedCalendarDate.collectAsState()
    val sessionDetail by viewModel.selectedSessionDetail.collectAsState()

    var currentMonth by remember { mutableStateOf(YearMonth.now()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Workout Calendar & History",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "Track consistency and view past session details",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Monthly Interactive Calendar Grid
        CalendarGrid(
            currentMonth = currentMonth,
            workoutSessions = allSessions,
            selectedDateIso = selectedDateIso,
            onDateSelected = { date -> viewModel.selectCalendarDate(date) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Selected Date Log Detail
        Text(
            text = "Log for $selectedDateIso",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(8.dp))

        if (sessionDetail == null) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No workout logged on this date.",
                        style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                    )
                }
            }
        } else {
            val detail = sessionDetail!!
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                LazyColumn(
                    modifier = Modifier.padding(16.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = detail.dayName,
                                style = MaterialTheme.typography.titleLarge.copy(color = SecondaryCyan, fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "Total Volume: ${detail.totalVolumeKg.toInt()} kg",
                                style = MaterialTheme.typography.bodyMedium.copy(color = AccentGreen, fontWeight = FontWeight.Bold)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    items(detail.exercises.size) { idx ->
                        val item = detail.exercises[idx]
                        Column(modifier = Modifier.padding(vertical = 4.dp)) {
                            Text(
                                text = item.exercise.name,
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                            )
                            item.sets.forEach { set ->
                                Text(
                                    text = "  Set ${set.setNumber}: ${set.weightKg} kg × ${set.reps} reps",
                                    style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
