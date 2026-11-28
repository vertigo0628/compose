package com.vertigo.compose.guides.session3

// Session 3 - Guide 03: Lambdas and Higher-Order Functions
// A lambda is a small function without a name inside curly braces: { x -> x * 2 }.
// A higher-order function takes another function as a parameter, like Button(onClick = { ... }).

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. Basic lambda examples inside a function
fun lambdaExamples() {
    val greet: (String) -> String = { name -> "Habari, $name!" }
    println(greet("Amina"))

    // Single parameter can use 'it'
    val double: (Int) -> Int = { it * 2 }
    println(double(5))
}

// 2. Passing a lambda to a function
// () -> Unit means: takes no parameters, returns nothing.
fun runAction(action: () -> Unit) {
    println("Before action")
    action()
    println("After action")
}

// 3. Composable that takes a lambda callback
// The child calls onButtonClick when tapped, and the parent decides what happens.
@Composable
fun ActionCard(
    title: String,
    buttonLabel: String,
    onButtonClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp)

            Button(
                onClick = onButtonClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = buttonLabel)
            }
        }
    }
}

// 4. List operations using lambdas (filter and map)
@Composable
fun FilterDemo() {
    val names = listOf("Amina", "Brian", "Akinyi", "Kamau", "Atieno")

    // filter keeps items matching the condition
    val aNames = names.filter { it.startsWith("A") }

    // map transforms each item
    val upperNames = names.map { it.uppercase() }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(text = "Names starting with A:", fontWeight = FontWeight.Bold)
        aNames.forEach { name ->
            Text(text = "- $name", color = Color(0xFF6650A4))
        }

        Text(
            text = "All names (uppercase):",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp)
        )
        upperNames.forEach { name ->
            Text(text = "- $name")
        }
    }
}

// Previews

@Preview(showBackground = true, name = "Action Card with Lambda")
@Composable
fun PreviewActionCard() {
    var clicked by remember { mutableStateOf(false) }
    ActionCard(
        title = "Lambda callback example",
        buttonLabel = if (clicked) "Clicked!" else "Click Me",
        onButtonClick = { clicked = !clicked }
    )
}

@Preview(showBackground = true, name = "Filter Demo")
@Composable
fun PreviewFilterDemo() = FilterDemo()
