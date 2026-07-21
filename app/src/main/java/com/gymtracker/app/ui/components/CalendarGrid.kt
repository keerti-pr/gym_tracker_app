package com.gymtracker.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gymtracker.app.data.entity.WorkoutSessionEntity
import com.gymtracker.app.ui.theme.AccentGreen
import com.gymtracker.app.ui.theme.SurfaceDark
import com.gymtracker.app.ui.theme.SurfaceVariantDark
import com.gymtracker.app.ui.theme.TextSecondary
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter

@Composable
fun CalendarGrid(
    currentMonth: YearMonth,
    workoutSessions: List<WorkoutSessionEntity>,
    selectedDateIso: String,
    onDateSelected: (String) -> Unit
) {
    val daysInMonth = currentMonth.lengthOfMonth()
    val firstDayOfWeek = currentMonth.atDay(1).dayOfWeek.value % 7 // 0 for Sunday
    val workoutDates = workoutSessions.map { it.dateIso }.toSet()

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
                    text = currentMonth.format(DateTimeFormatter.ofPattern("MMMM yyyy")),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = AccentGreen.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = "${workoutDates.size} Workouts",
                        style = MaterialTheme.typography.bodyMedium.copy(color = AccentGreen, fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Day of week headers
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat").forEach { day ->
                    Text(
                        text = day,
                        style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary, fontSize = 12.sp),
                        modifier = Modifier.width(36.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Grid Days
            val totalCells = firstDayOfWeek + daysInMonth
            LazyVerticalGrid(
                columns = GridCells.Fixed(7),
                modifier = Modifier.height(240.dp)
            ) {
                items(totalCells) { index ->
                    if (index >= firstDayOfWeek) {
                        val dayNum = index - firstDayOfWeek + 1
                        val date = currentMonth.atDay(dayNum)
                        val dateIso = date.format(DateTimeFormatter.ISO_DATE)
                        val isWorkedOut = workoutDates.contains(dateIso)
                        val isSelected = dateIso == selectedDateIso
                        val isToday = date == LocalDate.now()

                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .padding(2.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isSelected -> MaterialTheme.colorScheme.primary
                                        isWorkedOut -> AccentGreen.copy(alpha = 0.25f)
                                        else -> SurfaceVariantDark.copy(alpha = 0.3f)
                                    }
                                )
                                .border(
                                    width = if (isToday && !isSelected) 2.dp else 0.dp,
                                    color = if (isToday && !isSelected) MaterialTheme.colorScheme.secondary else androidx.compose.ui.graphics.Color.Transparent,
                                    shape = CircleShape
                                )
                                .clickable { onDateSelected(dateIso) },
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = dayNum.toString(),
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.typography.bodyMedium.color,
                                        fontWeight = if (isSelected || isWorkedOut) FontWeight.Bold else FontWeight.Normal,
                                        fontSize = 13.sp
                                    )
                                );
                                if (isWorkedOut && !isSelected) {
                                    Box(
                                        modifier = Modifier
                                            .size(4.dp)
                                            .clip(CircleShape)
                                            .background(AccentGreen)
                                    )
                                }
                            }
                        }
                    } else {
                        Spacer(modifier = Modifier.size(38.dp))
                    }
                }
            }
        }
    }
}
