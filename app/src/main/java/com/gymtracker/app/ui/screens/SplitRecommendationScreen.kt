package com.gymtracker.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gymtracker.app.data.entity.ExerciseEntity
import com.gymtracker.app.domain.RecommendationEngine
import com.gymtracker.app.domain.SplitRoutinePreset
import com.gymtracker.app.ui.components.ExerciseCard
import com.gymtracker.app.ui.theme.PrimaryNeonOrange
import com.gymtracker.app.ui.theme.SecondaryCyan
import com.gymtracker.app.ui.theme.SurfaceDark
import com.gymtracker.app.ui.theme.SurfaceVariantDark
import com.gymtracker.app.ui.theme.TextSecondary
import com.gymtracker.app.viewmodel.GymViewModel

@Composable
fun SplitRecommendationScreen(
    viewModel: GymViewModel,
    onStartWorkout: (dayName: String) -> Unit
) {
    val activeSplit by viewModel.activeSplit.collectAsState()
    val allExercises by viewModel.allExercises.collectAsState()

    var showPresetDialog by remember { mutableStateOf(false) }
    var selectedMuscleFilter by remember { mutableStateOf("All") }

    val currentSplitName = activeSplit?.splitType ?: "PPL"
    val daysList = activeSplit?.routineDaysJson?.split(",") ?: listOf("Push", "Pull", "Legs", "Push (Upper)", "Pull (Volume)", "Legs", "Rest")

    val muscleFilters = listOf("All", "Chest", "Back", "Shoulders", "Biceps", "Triceps", "Quads", "Hamstrings")

    val filteredExercises = remember(allExercises, selectedMuscleFilter) {
        if (selectedMuscleFilter == "All") allExercises
        else allExercises.filter { it.targetMuscle.equals(selectedMuscleFilter, ignoreCase = true) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Title Header
        Text(
            text = "Gym Split & Exercises",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "Select your routine and discover recommended exercises",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Active Split Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceDark),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "CURRENT SPLIT", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary, fontWeight = FontWeight.Bold))
                        Text(text = currentSplitName, style = MaterialTheme.typography.headlineMedium.copy(color = PrimaryNeonOrange))
                    }
                    Button(
                        onClick = { showPresetDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = SecondaryCyan)
                    ) {
                        Text("Change Split")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(text = "Routine Days:", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                Spacer(modifier = Modifier.height(6.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(daysList) { day ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = SurfaceVariantDark,
                            modifier = Modifier.clickable {
                                if (!day.contains("Rest", ignoreCase = true)) {
                                    onStartWorkout(day)
                                }
                            }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = day,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                                )
                                if (!day.contains("Rest", ignoreCase = true)) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.Default.PlayArrow,
                                        contentDescription = "Start",
                                        tint = PrimaryNeonOrange,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Exercise Recommendations Section
        Text(text = "Recommended Exercises", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))

        // Muscle Group Filter Chips
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(muscleFilters) { muscle ->
                val isSelected = muscle == selectedMuscleFilter
                FilterChip(
                    selected = isSelected,
                    onClick = { selectedMuscleFilter = muscle },
                    label = { Text(muscle) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PrimaryNeonOrange,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Exercise List
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(filteredExercises) { exercise ->
                ExerciseCard(
                    exercise = exercise,
                    onAddClick = { viewModel.addExerciseToWorkout(exercise) }
                )
            }
        }
    }

    // Change Split Preset Dialog
    if (showPresetDialog) {
        AlertDialog(
            onDismissRequest = { showPresetDialog = false },
            title = { Text("Select Gym Split") },
            text = {
                Column {
                    RecommendationEngine.AVAILABLE_PRESETS.forEach { preset ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable {
                                    viewModel.updateSplit(preset.splitName, preset.defaultDays.size, preset.defaultDays)
                                    showPresetDialog = false
                                },
                            colors = CardDefaults.cardColors(containerColor = SurfaceVariantDark)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(text = preset.splitName, style = MaterialTheme.typography.titleLarge)
                                Text(text = preset.description, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showPresetDialog = false }) {
                    Text("Close")
                }
            }
        )
    }
}
