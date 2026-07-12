package com.example.gymtimer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.gymtimer.ui.theme.Dimens
import com.example.gymtimer.ui.theme.GymTimerTheme

@Composable
fun BottomTrainingBar(
    trainingTime: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = Dimens.Large,
                vertical = Dimens.Medium
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Outlined.Timer,
                contentDescription = "Tiempo de entrenamiento",
                tint = MaterialTheme.colorScheme.primary
            )

            Text(
                text = " Entrenamiento",
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Text(
            text = trainingTime,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun BottomTrainingBarPreview() {
    GymTimerTheme() {

        BottomTrainingBar(
            trainingTime = "00:24:17"
        )

    }
}