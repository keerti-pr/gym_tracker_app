package com.gymtracker.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gymtracker.app.ui.components.SetInputRow
import com.gymtracker.app.ui.theme.AccentGreen
import com.gymtracker.app.ui.theme.PrimaryNeonOrange
import com.gymtracker.app.ui.theme.SurfaceDark
import com.gymtracker.app.ui.theme.TextSecondary
import com.gymtracker.app.viewmodel.GymViewModel

@Composable
fun ActiveWorkoutScreen(
    viewModel: GymViewModel,
    onFinishWorkout: () -> Unit
) {
    val workoutState by viewModel.workoutState.collectAsState()

    LaunchedEffect(workoutState.saveSuccess) {
        if (workoutState.saveSuccess) {
            onFinishWorkout()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Session Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = workoutState.selectedDayName,
                    style = MaterialTheme.typography.headlineLarge
                )
                Text(
                    text = "${workoutState.selectedExercises.size} Exercises Planned",
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                )
            }

            Button(
                onClick = { viewModel.saveWorkoutSession() },
                colors = ButtonDefaults.buttonColors(containerColor = AccentGreen),
                enabled = workoutState.selectedExercises.isNotEmpty() && !workoutState.isSaving,
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(imageVector = Icons.Default.Check, contentDescription = null)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Finish Log", fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (workoutState.selectedExercises.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No exercises added to this session yet.\nGo to Exercises tab or pick a split day!",
                    style = MaterialTheme.typography.bodyLarge.copy(color = TextSecondary),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                itemsIndexed(workoutState.selectedExercises) { _, pair ->
                    val exercise = pair.first
                    val sets = pair.second

                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = exercise.name,
                                        style = MaterialTheme.typography.titleLarge
                                    )
                                    Text(
                                        text = "${exercise.targetMuscle} • ${exercise.equipment}",
                                        style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                                    )
                                }

                                TextButton(
                                    onClick = { viewModel.addSetToExercise(exercise.id) }
                                ) {
                                    Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = PrimaryNeonOrange)
                                    Text("Add Set", color = PrimaryNeonOrange)
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            sets.forEachIndexed { setIdx, loggedSet ->
                                SetInputRow(
                                    setIndex = setIdx,
                                    loggedSet = loggedSet,
                                    onUpdate = { weight, reps, completed ->
                                        viewModel.updateSetData(exercise.id, setIdx, weight, reps, completed)
                                    },
                                    onDelete = { viewModel.removeSet(exercise.id, setIdx) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
