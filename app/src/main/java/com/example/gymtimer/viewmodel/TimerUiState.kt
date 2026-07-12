package com.example.gymtimer.viewmodel

data class TimerUiState(

    val timerText: String = "00:00",
    val trainingTime: String = "00:00:00",

    val series: Int = 0,
    val reps: Int = 0,

    val isRunning: Boolean = false,
    val canEditTime: Boolean = true,

    val minutes: Int = 0,
    val seconds: Int = 0,

    val mode: TimerMode = TimerMode.CHRONOMETER
)