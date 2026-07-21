package com.gymtracker.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gymtracker.app.data.dao.ExerciseHistoryPoint
import com.gymtracker.app.domain.OverloadEngine
import com.gymtracker.app.ui.theme.PrimaryNeonOrange
import com.gymtracker.app.ui.theme.SecondaryCyan
import com.gymtracker.app.ui.theme.SurfaceDark
import com.gymtracker.app.ui.theme.TextSecondary

@Composable
fun ProgressChart(
    title: String,
    points: List<ExerciseHistoryPoint>
) {
    Card(
        shape = RoundedCornerShape(20.dp),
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
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                if (points.isNotEmpty()) {
                    val latest1RM = OverloadEngine.calculate1RM(points.last().weightKg, points.last().reps)
                    Text(
                        text = "Peak: ${latest1RM.toInt()} kg",
                        style = MaterialTheme.typography.bodyMedium.copy(color = SecondaryCyan, fontWeight = FontWeight.Bold)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (points.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Log workouts for this exercise to see 1RM trend graph",
                        style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                    )
                }
            } else {
                val dataValues = points.map { OverloadEngine.calculate1RM(it.weightKg, it.reps) }
                val maxVal = (dataValues.maxOrNull() ?: 100.0).coerceAtLeast(1.0)
                val minVal = (dataValues.minOrNull() ?: 0.0).coerceAtMost(maxVal - 1.0)

                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                ) {
                    val width = size.width
                    val height = size.height
                    val spacing = width / (dataValues.size.coerceAtLeast(2) - 1)

                    val path = Path()
                    dataValues.forEachIndexed { i, value ->
                        val x = i * spacing
                        val normalized = ((value - minVal) / (maxVal - minVal + 0.001)).toFloat()
                        val y = height - (normalized * (height - 30.dp.toPx())) - 15.dp.toPx()

                        if (i == 0) {
                            path.moveTo(x, y)
                        } else {
                            path.lineTo(x, y)
                        }

                        // Draw point dot
                        drawCircle(
                            color = PrimaryNeonOrange,
                            radius = 5.dp.toPx(),
                            center = Offset(x, y)
                        )
                    }

                    // Draw line connecting points
                    drawPath(
                        path = path,
                        color = SecondaryCyan,
                        style = Stroke(width = 3.dp.toPx())
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = points.first().dateIso, style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                    Text(text = points.last().dateIso, style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                }
            }
        }
    }
}
