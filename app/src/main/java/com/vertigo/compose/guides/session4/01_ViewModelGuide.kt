package com.vertigo.compose.guides.session4

// Session 4 - Guide 01: ViewModel
// ViewModel holds your screen state and logic.
// Unlike remember{}, ViewModel survives screen rotation.
// Composable = how it looks. ViewModel = what it does.
//
// Required dependency in app/build.gradle.kts:
//   implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// 1. Simple ViewModel with mutableIntStateOf
class CounterViewModel : ViewModel() {

    private val _count = mutableIntStateOf(0)
    val count: Int get() = _count.intValue

    fun increment() { _count.intValue++ }
    fun decrement() { if (_count.intValue > 0) _count.intValue-- }
    fun reset() { _count.intValue = 0 }
}

// 2. Connecting ViewModel to a Composable
@Composable
fun CounterScreen(
    vm: CounterViewModel = viewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "${vm.count}",
            fontSize = 72.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { vm.decrement() }) {
                Text(text = "-")
            }
            Button(onClick = { vm.increment() }) {
                Text(text = "+")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(onClick = { vm.reset() }) {
            Text(text = "Reset")
        }
    }
}

// 3. ViewModel with StateFlow
// _message is private so only the ViewModel can edit it.
// message is public and read-only for the UI.
class GreetingViewModel : ViewModel() {

    private val _message = MutableStateFlow("Karibu Compose!")
    val message: StateFlow<String> = _message.asStateFlow()

    fun updateMessage(newMessage: String) {
        _message.value = newMessage
    }

    fun clearMessage() {
        _message.value = ""
    }
}

@Composable
fun GreetingScreen(
    vm: GreetingViewModel = viewModel()
) {
    val message by vm.message.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = message.ifEmpty { "(empty)" },
                modifier = Modifier.padding(16.dp),
                fontSize = 18.sp
            )
        }

        Button(
            onClick = { vm.updateMessage("Habari! Updated by Cynthia Chebet.") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Update Message")
        }

        OutlinedButton(
            onClick = { vm.clearMessage() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Clear")
        }
    }
}

// Previews (static UI so preview works without a running app)

@Preview(showBackground = true, name = "Counter Screen")
@Composable
fun PreviewCounterScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "0", fontSize = 72.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = {}) { Text("-") }
            Button(onClick = {}) { Text("+") }
        }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(onClick = {}) { Text("Reset") }
    }
}

@Preview(showBackground = true, name = "Greeting Screen")
@Composable
fun PreviewGreetingScreen() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Karibu Compose!",
                modifier = Modifier.padding(16.dp),
                fontSize = 18.sp
            )
        }
        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) { Text("Update Message") }
        OutlinedButton(onClick = {}, modifier = Modifier.fillMaxWidth()) { Text("Clear") }
    }
}
