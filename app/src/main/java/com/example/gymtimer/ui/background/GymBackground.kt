
package com.example.gymtimer.ui.background

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp

@Composable
fun GymBackground() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.colorScheme.surfaceVariant
                    )
                )
            )
    ) {

        // Círculo superior izquierdo
        Box(
            modifier = Modifier
                .offset(x = (-120).dp, y = (-120).dp)
                .size(260.dp)
                .blur(80.dp)
                .clip(CircleShape)
                .background(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
                )
        )

        // Círculo inferior derecho
        Box(
            modifier = Modifier
                .offset(x = 220.dp, y = 620.dp)
                .size(280.dp)
                .blur(100.dp)
                .clip(CircleShape)
                .background(
                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f)
                )
        )

        // Círculo central
        Box(
            modifier = Modifier
                .offset(x = 120.dp, y = 220.dp)
                .size(180.dp)
                .blur(70.dp)
                .clip(CircleShape)
                .background(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
                )
        )
    }
}