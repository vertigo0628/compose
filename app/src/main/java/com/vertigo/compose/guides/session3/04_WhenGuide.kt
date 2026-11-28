package com.vertigo.compose.guides.session3

// Session 3 - Guide 04: when Expression
// 'when' replaces long if/else chains and switch statements.
// It can also return a value directly or switch between UI states.

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. Basic when (like switch)
fun dayName(day: Int): String {
    return when (day) {
        1 -> "Monday"
        2 -> "Tuesday"
        3 -> "Wednesday"
        4 -> "Thursday"
        5 -> "Friday"
        6, 7 -> "Weekend"
        else -> "Unknown day"
    }
}

// 2. when with ranges
fun gradeFromScore(score: Int): String {
    return when (score) {
        in 80..100 -> "A"
        in 70..79 -> "B"
        in 60..69 -> "C"
        in 50..59 -> "D"
        else -> "E"
    }
}

// 3. Sealed class + when (Loading, Success, Error)
// Very common in Android for showing screen states.
sealed class UiState {
    object Loading : UiState()
    data class Success(val message: String) : UiState()
    data class Error(val error: String) : UiState()
}

@Composable
fun UiStateScreen(state: UiState) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        when (state) {
            is UiState.Loading -> {
                Text(
                    text = "Loading...",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
            }

            is UiState.Success -> {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = state.message,
                        modifier = Modifier.padding(16.dp),
                        color = Color(0xFF388E3C),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            is UiState.Error -> {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = state.error,
                        modifier = Modifier.padding(16.dp),
                        color = Color(0xFFD32F2F),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// 4. when in Compose UI (mapping status to label and color)
@Composable
fun StatusBadge(status: String) {
    val (label, color) = when (status) {
        "active" -> "Active" to Color(0xFF388E3C)
        "pending" -> "Pending" to Color(0xFFF57C00)
        "inactive" -> "Inactive" to Color(0xFFD32F2F)
        else -> "Unknown" to Color.Gray
    }

    Box(
        modifier = Modifier
            .background(color.copy(alpha = 0.15f), RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        Text(
            text = label,
            color = color,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp
        )
    }
}

// 5. Interactive when demo
@Composable
fun WhenDemo() {
    var currentState: UiState by remember {
        mutableStateOf(UiState.Loading)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Tap a state to switch:", fontWeight = FontWeight.Bold)

        Button(
            onClick = { currentState = UiState.Loading },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Loading State") }

        Button(
            onClick = { currentState = UiState.Success("Data loaded!") },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Success State") }

        Button(
            onClick = { currentState = UiState.Error("Something went wrong.") },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Error State") }

        UiStateScreen(state = currentState)
    }
}

// Previews

@Preview(showBackground = true, name = "Loading State")
@Composable
fun PreviewLoading() = UiStateScreen(state = UiState.Loading)

@Preview(showBackground = true, name = "Success State")
@Composable
fun PreviewSuccess() = UiStateScreen(state = UiState.Success("Data loaded successfully!"))

@Preview(showBackground = true, name = "Error State")
@Composable
fun PreviewError() = UiStateScreen(state = UiState.Error("Network error. Try again."))

@Preview(showBackground = true, name = "Status Badges")
@Composable
fun PreviewStatusBadges() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        StatusBadge("active")
        StatusBadge("pending")
        StatusBadge("inactive")
        StatusBadge("unknown")
    }
}

@Preview(showBackground = true, name = "Interactive When Demo")
@Composable
fun PreviewWhenDemo() = WhenDemo()
