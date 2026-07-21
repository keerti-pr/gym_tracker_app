package com.gymtracker.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gymtracker.app.ui.components.ProgressChart
import com.gymtracker.app.ui.theme.AccentGreen
import com.gymtracker.app.ui.theme.PrimaryNeonOrange
import com.gymtracker.app.ui.theme.SecondaryCyan
import com.gymtracker.app.ui.theme.SurfaceDark
import com.gymtracker.app.ui.theme.SurfaceVariantDark
import com.gymtracker.app.ui.theme.TextSecondary
import com.gymtracker.app.viewmodel.GymViewModel

@Composable
fun AnalyticsScreen(viewModel: GymViewModel) {
    val allExercises by viewModel.allExercises.collectAsState()
    val selectedExercise by viewModel.selectedExerciseForAnalytics.collectAsState()
    val historyPoints by viewModel.exerciseHistoryPoints.collectAsState()
    val overloadRec by viewModel.overloadRecommendation.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Progress & Analytics",
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            text = "Track strength gains & progressive overload targets",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Exercise Selector Pills
        Text(text = "Select Exercise:", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
        Spacer(modifier = Modifier.height(6.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(allExercises) { exercise ->
                val isSelected = exercise.id == selectedExercise?.id
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isSelected) PrimaryNeonOrange else SurfaceVariantDark,
                    modifier = Modifier.clickable { viewModel.selectExerciseForAnalytics(exercise) }
                ) {
                    Text(
                        text = exercise.name,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.typography.bodyMedium.color,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        ),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            // Progressive Overload Recommendation Card
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceDark),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.TrendingUp,
                                contentDescription = null,
                                tint = SecondaryCyan
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Progressive Overload Target",
                                style = MaterialTheme.typography.titleLarge.copy(color = SecondaryCyan, fontWeight = FontWeight.Bold)
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        if (overloadRec == null) {
                            Text(
                                text = "No log history available for ${selectedExercise?.name ?: "this exercise"}. Log your first set to unlock target recommendations!",
                                style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                            )
                        } else {
                            val rec = overloadRec!!
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(text = "Next Target Load", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                                    Text(
                                        text = "${rec.targetWeightKg} kg",
                                        style = MaterialTheme.typography.headlineMedium.copy(color = PrimaryNeonOrange, fontWeight = FontWeight.Bold)
                                    )
                                }
                                Column {
                                    Text(text = "Target Reps", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                                    Text(
                                        text = "${rec.targetRepsMin}-${rec.targetRepsMax} reps",
                                        style = MaterialTheme.typography.headlineMedium.copy(color = AccentGreen, fontWeight = FontWeight.Bold)
                                    )
                                }
                                Column {
                                    Text(text = "Est 1RM", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                                    Text(
                                        text = "${rec.estimated1RM.toInt()} kg",
                                        style = MaterialTheme.typography.headlineMedium.copy(color = SecondaryCyan, fontWeight = FontWeight.Bold)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = SurfaceVariantDark.copy(alpha = 0.5f)
                            ) {
                                Text(
                                    text = rec.rationale,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }
            }

            // 1RM Trend Chart
            item {
                ProgressChart(
                    title = "Estimated 1RM Trend (${selectedExercise?.name ?: ""})",
                    points = historyPoints
                )
            }
        }
    }
}
