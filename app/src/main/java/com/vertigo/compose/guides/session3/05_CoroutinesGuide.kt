package com.vertigo.compose.guides.session3

// Session 3 - Guide 05: Coroutines Basics
// Coroutines let you run background tasks (network calls, delays)
// without freezing the screen.
// suspend fun = a function that can pause and resume later.
// launch = starts a coroutine.
// LaunchedEffect = runs a coroutine when a composable appears on screen.

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// 1. A suspend function
// Can only be called inside a coroutine or another suspend function.
suspend fun fetchStudentGreeting(): String {
    delay(2000) // pauses 2 seconds without freezing the UI
    return "Karibu, Grace Njeri!"
}

// 2. rememberCoroutineScope + launch
@Composable
fun CoroutineButton() {
    val scope = rememberCoroutineScope()
    var status by remember { mutableStateOf("Press the button") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = status, fontSize = 16.sp)

        Button(
            onClick = {
                scope.launch {
                    status = "Loading..."
                    status = fetchStudentGreeting()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Load Data")
        }
    }
}

// 3. Loading spinner pattern with coroutine
@Composable
fun LoadingExample() {
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(
            onClick = {
                scope.launch {
                    isLoading = true
                    result = null
                    delay(2000)
                    result = "Data loaded for Daniel Mwangi"
                    isLoading = false
                }
            },
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = if (isLoading) "Loading..." else "Fetch Data")
        }

        if (isLoading) {
            CircularProgressIndicator()
        }

        result?.let { loadedText ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = loadedText,
                    modifier = Modifier.padding(16.dp),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

// 4. LaunchedEffect
// Runs once automatically when the composable first appears.
@Composable
fun AutoLoadExample() {
    var message by remember { mutableStateOf("Fetching...") }

    LaunchedEffect(Unit) {
        delay(2000)
        message = "Auto-loaded data ready"
    }

    Card(modifier = Modifier.padding(16.dp)) {
        Text(
            text = message,
            modifier = Modifier.padding(16.dp),
            fontSize = 16.sp
        )
    }
}

// 5. Simple countdown timer
@Composable
fun CountdownTimer() {
    var seconds by remember { mutableIntStateOf(10) }
    var running by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = if (seconds > 0) "$seconds" else "Done",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = if (seconds <= 3) Color(0xFFD32F2F) else Color(0xFF6650A4)
        )

        Button(
            onClick = {
                seconds = 10
                running = true
                scope.launch {
                    while (seconds > 0) {
                        delay(1000)
                        seconds--
                    }
                    running = false
                }
            },
            enabled = !running
        ) {
            Text(text = if (running) "Running..." else "Start Countdown")
        }
    }
}

// Previews

@Preview(showBackground = true, name = "Coroutine Button")
@Composable
fun PreviewCoroutineButton() = CoroutineButton()

@Preview(showBackground = true, name = "Loading Example")
@Composable
fun PreviewLoadingExample() = LoadingExample()

@Preview(showBackground = true, name = "Auto Load (LaunchedEffect)")
@Composable
fun PreviewAutoLoad() = AutoLoadExample()

@Preview(showBackground = true, name = "Countdown Timer")
@Composable
fun PreviewCountdown() = CountdownTimer()
