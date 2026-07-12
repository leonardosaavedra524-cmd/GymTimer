package com.example.gymtimer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gymtimer.ui.theme.Dimens
import com.example.gymtimer.ui.theme.GymTimerTheme

@Composable
fun CounterCard(
    title: String,
    value: Int,
    enabled: Boolean,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = Dimens.Medium),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(Dimens.Medium))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            CircleButton(
                icon = Icons.Rounded.Add,
                contentDescription = "Incrementar",
                onClick = onIncrement,
                enabled = enabled
            )

            Spacer(modifier = Modifier.width(Dimens.Large))

            Card(
                modifier = Modifier.width(120.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Text(
                    text = value.toString(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 18.dp),
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.width(Dimens.Large))

            CircleButton(
                icon = Icons.Rounded.Remove,
                contentDescription = "Disminuir",
                onClick = onDecrement,
                enabled = enabled
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun CounterCardPreview() {

    GymTimerTheme() {

        CounterCard(
            title = "Series",
            value = 5,
            enabled = true,
            onIncrement = {},
            onDecrement = {}
        )

    }

}