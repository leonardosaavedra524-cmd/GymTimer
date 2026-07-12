package com.example.gymtimer.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.example.gymtimer.ui.theme.Dimens
import com.example.gymtimer.ui.theme.GymTimerTheme

@Composable
fun TimerCard(
    time: String,
    isRunning: Boolean,
    canEditTime: Boolean,
    onPlayPause: () -> Unit,
    onReset: () -> Unit,
    onTimeClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.Large),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Descanso",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(Dimens.Large))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                CircleButton(
                    icon = Icons.Rounded.Refresh,
                    contentDescription = "Reiniciar",
                    onClick = onReset
                )

                Text(
                    text = time,
                    modifier = Modifier
                        .clickable(enabled = canEditTime) {
                            onTimeClick()
                        },
                    style = MaterialTheme.typography.displayMedium,
                    textAlign = TextAlign.Center
                )

                CircleButton(
                    icon = if (isRunning)
                        Icons.Rounded.Pause
                    else
                        Icons.Rounded.PlayArrow,
                    contentDescription = "Play",
                    onClick = onPlayPause
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TimerCardPreview() {

    GymTimerTheme() {

        TimerCard(
            time = "01:30",
            isRunning = false,
            canEditTime = true,
            onPlayPause = {},
            onReset = {},
            onTimeClick = {}
        )

    }

}