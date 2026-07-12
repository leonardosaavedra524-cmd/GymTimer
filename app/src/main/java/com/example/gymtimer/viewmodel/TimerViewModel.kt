package com.example.gymtimer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TimerViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TimerUiState())
    val uiState: StateFlow<TimerUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    private var elapsedSeconds = 0L
    private var remainingSeconds = 0L
    private var trainingSeconds = 0L

    fun playPause() {
        if (_uiState.value.isRunning) {
            pause()
        } else {
            start()
        }
    }

    private fun start() {
        _uiState.update {
            it.copy(
                isRunning = true,
                canEditTime = false
            )
        }
    }

    private fun pause() {
        timerJob?.cancel()

        _uiState.update {
            it.copy(
                isRunning = false
            )
        }
    }

    fun setTimer(minutes: Int, seconds: Int) {

        val mode =
            if (minutes == 0 && seconds == 0)
                TimerMode.CHRONOMETER
            else
                TimerMode.COUNTDOWN

        _uiState.update {
            it.copy(
                minutes = minutes,
                seconds = seconds,
                timerText = "%02d:%02d".format(minutes, seconds),
                mode = mode
            )
        }
    }


    fun incrementSeries() {
        _uiState.update {
            it.copy(series = it.series + 1)
        }
    }

    fun decrementSeries() {
        _uiState.update {
            it.copy(series = maxOf(0, it.series - 1))
        }
    }

    fun incrementReps() {
        _uiState.update {
            it.copy(reps = it.reps + 1)
        }
    }

    fun decrementReps() {
        _uiState.update {
            it.copy(reps = maxOf(0, it.reps - 1))
        }
    }

    fun reset() {

        timerJob?.cancel()

        elapsedSeconds = 0
        remainingSeconds = 0
        trainingSeconds = 0

        _uiState.value = TimerUiState()
    }

   



}