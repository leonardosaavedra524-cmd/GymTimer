package com.example.gymtimer.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.gymtimer.ui.background.GymBackground
import com.example.gymtimer.ui.components.BottomTrainingBar
import com.example.gymtimer.ui.components.CounterCard
import com.example.gymtimer.ui.components.TimePickerDialog
import com.example.gymtimer.ui.components.TimerCard
import com.example.gymtimer.ui.theme.Dimens
import com.example.gymtimer.ui.theme.GymTimerTheme

import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.gymtimer.viewmodel.TimerViewModel

@Composable
fun HomeScreen() {

    var showDialog by remember { mutableStateOf(false) }


    val viewModel: TimerViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()


    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        GymBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(Dimens.Large),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(Dimens.Large)
                ) {

                    TimerCard(
                        time = uiState.timerText,
                        isRunning = uiState.isRunning,
                        canEditTime = uiState.canEditTime,
                        onPlayPause = {
                            viewModel.playPause()
                        },
                        onReset = {
                            viewModel.reset()
                        },
                        onTimeClick = {
                            if (uiState.canEditTime) {
                                showDialog = true
                            }
                        }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = Dimens.Large)
                    )

                    CounterCard(
                        title = "Series",
                        value = uiState.series,
                        enabled = uiState.canEditTime,
                        onIncrement = {
                            viewModel.incrementSeries()
                        },
                        onDecrement = {
                            viewModel.decrementSeries()
                        }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = Dimens.Large)
                    )

                    CounterCard(
                        title = "Reps",
                        value = uiState.reps,
                        enabled = uiState.canEditTime,
                        onIncrement = {
                            viewModel.incrementReps()
                        },
                        onDecrement = {
                            viewModel.decrementReps()
                        }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = Dimens.Large)
                    )

                    BottomTrainingBar(
                        trainingTime = uiState.trainingTime
                    )
                }
            }
        }

        TimePickerDialog(
            showDialog = showDialog,
            initialMinutes = uiState.minutes,
            initialSeconds = uiState.seconds,
            onDismiss = {
                showDialog = false
            },
            onConfirm = { min, sec ->
                viewModel.setTimer(min, sec)
                showDialog = false
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {

    GymTimerTheme {

        HomeScreen()

    }

}