package com.gymtracker.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gymtracker.app.data.entity.LoggedSetEntity
import com.gymtracker.app.ui.theme.AccentGreen
import com.gymtracker.app.ui.theme.SurfaceVariantDark
import com.gymtracker.app.ui.theme.TextSecondary

@Composable
fun SetInputRow(
    setIndex: Int,
    loggedSet: LoggedSetEntity,
    onUpdate: (weightKg: Double, reps: Int, isCompleted: Boolean) -> Unit,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(if (loggedSet.isCompleted) AccentGreen.copy(alpha = 0.1f) else SurfaceVariantDark.copy(alpha = 0.4f))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Set Number Badge
        Text(
            text = "SET ${setIndex + 1}",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = TextSecondary),
            modifier = Modifier.width(50.dp)
        )

        // Weight Input
        OutlinedTextField(
            value = if (loggedSet.weightKg == 0.0) "" else loggedSet.weightKg.toString(),
            onValueChange = { val value = it.toDoubleOrNull() ?: 0.0; onUpdate(value, loggedSet.reps, loggedSet.isCompleted) },
            label = { Text("kg", fontSize = 12.sp) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 4.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = SurfaceVariantDark,
                focusedBorderColor = MaterialTheme.colorScheme.primary
            )
        )

        // Reps Input
        OutlinedTextField(
            value = if (loggedSet.reps == 0) "" else loggedSet.reps.toString(),
            onValueChange = { val value = it.toIntOrNull() ?: 0; onUpdate(loggedSet.weightKg, value, loggedSet.isCompleted) },
            label = { Text("Reps", fontSize = 12.sp) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 4.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = SurfaceVariantDark,
                focusedBorderColor = MaterialTheme.colorScheme.primary
            )
        )

        // Completion Button
        IconButton(
            onClick = { onUpdate(loggedSet.weightKg, loggedSet.reps, !loggedSet.isCompleted) },
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(if (loggedSet.isCompleted) AccentGreen else SurfaceVariantDark)
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Complete Set",
                tint = if (loggedSet.isCompleted) MaterialTheme.colorScheme.onPrimary else TextSecondary
            )
        }

        // Delete Button
        IconButton(onClick = onDelete) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete Set",
                tint = TextSecondary
            )
        }
    }
}
