package com.example.gymtimer.ui.components


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.example.gymtimer.ui.theme.Dimens
import com.example.gymtimer.ui.theme.GymTimerTheme

@Composable
fun TimePickerDialog(
    showDialog: Boolean,
    initialMinutes: Int,
    initialSeconds: Int,
    onDismiss: () -> Unit,
    onConfirm: (Int, Int) -> Unit
) {

    if (!showDialog) return

    var minutes by remember {
        mutableStateOf(initialMinutes.toString())
    }

    var seconds by remember {
        mutableStateOf(initialSeconds.toString().padStart(2, '0'))
    }

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text("Configurar descanso")
        },

        text = {

            Column {

                Row(
                    horizontalArrangement = Arrangement.spacedBy(Dimens.Large),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    OutlinedTextField(
                        value = minutes,
                        onValueChange = {

                            if (it.length <= 2 && it.all(Char::isDigit)) {
                                minutes = it
                            }

                        },
                        label = {
                            Text("Min")
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        modifier = Modifier.weight(1f)
                    )

                    OutlinedTextField(
                        value = seconds,
                        onValueChange = {

                            if (it.length <= 2 && it.all(Char::isDigit)) {
                                seconds = it
                            }

                        },
                        label = {
                            Text("Seg")
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

        },

        confirmButton = {

            TextButton(
                onClick = {

                    val min = minutes.toIntOrNull()?.coerceIn(0, 99) ?: 0
                    val sec = seconds.toIntOrNull()?.coerceIn(0, 59) ?: 0

                    onConfirm(min, sec)

                }
            ) {
                Text("Aceptar")
            }

        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {
                Text("Cancelar")
            }

        }

    )

}

@Preview(showBackground = true)
@Composable
private fun TimePickerDialogPreview() {

    GymTimerTheme() {

        TimePickerDialog(
            showDialog = true,
            initialMinutes = 1,
            initialSeconds = 30,
            onDismiss = {},
            onConfirm = { _, _ -> }
        )

    }

}