package com.vertigo.compose.guides.session1

// Session 1 - Guide 05: State
// State is data that can change over time.
// When state changes, Compose automatically redraws the UI (recomposition).
// remember keeps the value during redraws.
// rememberSaveable also keeps the value if the screen rotates.

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. Toggle visibility with a Boolean
@Composable
fun ToggleVisibility() {
    var visible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = { visible = !visible }) {
            Text(text = if (visible) "Hide Message" else "Show Message")
        }

        if (visible) {
            Text(
                text = "Habari from Compose!",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

// 2. Counter with mutableIntStateOf
@Composable
fun CounterState() {
    var count by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Count: $count",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { if (count > 0) count-- }) {
                Text(text = "-")
            }
            Button(onClick = { count++ }) {
                Text(text = "+")
            }
        }

        Button(onClick = { count = 0 }) {
            Text(text = "Reset")
        }
    }
}

// 3. Switch toggle
@Composable
fun SwitchExample() {
    var isOn by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = if (isOn) "Notifications ON" else "Notifications OFF",
            fontSize = 16.sp
        )
        Switch(
            checked = isOn,
            onCheckedChange = { isOn = it }
        )
    }
}

// 4. rememberSaveable (survives screen rotation)
@Composable
fun SaveableCounter() {
    var count by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Rotation-safe count: $count", fontSize = 18.sp)

        Button(onClick = { count++ }) {
            Text(text = "Increment")
        }
    }
}

// Previews

@Preview(showBackground = true, name = "Toggle Visibility")
@Composable
fun PreviewToggle() = ToggleVisibility()

@Preview(showBackground = true, name = "Counter")
@Composable
fun PreviewCounter() = CounterState()

@Preview(showBackground = true, name = "Switch")
@Composable
fun PreviewSwitch() = SwitchExample()

@Preview(showBackground = true, name = "Saveable Counter")
@Composable
fun PreviewSaveable() = SaveableCounter()
