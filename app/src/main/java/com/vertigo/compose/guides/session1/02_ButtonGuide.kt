package com.vertigo.compose.guides.session1

// Session 1 - Guide 02: Button
// Buttons trigger actions when tapped.
// The onClick lambda runs when the user taps the button.

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// 1. Basic Button (filled background)
// Put whatever you want shown inside the curly braces.
@Composable
fun BasicButton() {
    Button(onClick = { /* action goes here */ }) {
        Text(text = "Click Me")
    }
}

// 2. Outlined Button (border only)
// Good for secondary actions like Cancel.
@Composable
fun BasicOutlinedButton() {
    OutlinedButton(onClick = { /* action goes here */ }) {
        Text(text = "Outlined Button")
    }
}

// 3. Text Button (text only, no background or border)
@Composable
fun BasicTextButton() {
    TextButton(onClick = { /* action goes here */ }) {
        Text(text = "Text Button")
    }
}

// 4. Button that updates state
// remember keeps the count when the UI redraws.
// mutableIntStateOf tells Compose to redraw when count changes.
@Composable
fun CounterButton() {
    var count by remember { mutableIntStateOf(0) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Count: $count")

        Button(onClick = { count++ }) {
            Text(text = "Tap to Count")
        }
    }
}

// 5. Disabled Button
// enabled = false grays out the button and blocks taps.
@Composable
fun DisabledButton() {
    Button(
        onClick = { },
        enabled = false
    ) {
        Text(text = "Disabled")
    }
}

// Previews

@Preview(showBackground = true, name = "Basic Button")
@Composable
fun PreviewBasicButton() {
    Column(modifier = Modifier.padding(16.dp)) {
        BasicButton()
    }
}

@Preview(showBackground = true, name = "All Button Styles")
@Composable
fun PreviewAllButtons() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        BasicButton()
        BasicOutlinedButton()
        BasicTextButton()
        DisabledButton()
    }
}

@Preview(showBackground = true, name = "Counter Button")
@Composable
fun PreviewCounterButton() {
    Column(modifier = Modifier.padding(16.dp)) {
        CounterButton()
    }
}
