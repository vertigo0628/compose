package com.vertigo.compose.guides.session2

// Session 2 - Guide 01: TextField
// TextField lets users type text into your app.
// Store the text in a state variable and update it inside onValueChange.

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// 1. Basic TextField (filled style)
@Composable
fun BasicTextField() {
    var text by remember { mutableStateOf("") }

    TextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Enter your name") },
        modifier = Modifier.fillMaxWidth()
    )
}

// 2. OutlinedTextField (border outline style)
@Composable
fun BasicOutlinedTextField() {
    var text by remember { mutableStateOf("") }

    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Username") },
        modifier = Modifier.fillMaxWidth()
    )
}

// 3. Password Field
// PasswordVisualTransformation hides typed characters with dots.
@Composable
fun PasswordTextField() {
    var password by remember { mutableStateOf("") }

    OutlinedTextField(
        value = password,
        onValueChange = { password = it },
        label = { Text("Password") },
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        modifier = Modifier.fillMaxWidth()
    )
}

// 4. Number Field
// Opens the numeric keyboard.
@Composable
fun NumberTextField() {
    var phone by remember { mutableStateOf("") }

    OutlinedTextField(
        value = phone,
        onValueChange = { phone = it },
        label = { Text("Phone number") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )
}

// 5. Live preview of typed text
@Composable
fun LivePreviewField() {
    var text by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Type something") },
            modifier = Modifier.fillMaxWidth()
        )

        Text(text = "You typed: $text")
    }
}

// Previews

@Preview(showBackground = true, name = "Basic TextField")
@Composable
fun PreviewBasicTextField() {
    Column(modifier = Modifier.padding(16.dp)) {
        BasicTextField()
    }
}

@Preview(showBackground = true, name = "Outlined TextField")
@Composable
fun PreviewOutlinedTextField() {
    Column(modifier = Modifier.padding(16.dp)) {
        BasicOutlinedTextField()
    }
}

@Preview(showBackground = true, name = "Password Field")
@Composable
fun PreviewPasswordField() {
    Column(modifier = Modifier.padding(16.dp)) {
        PasswordTextField()
    }
}

@Preview(showBackground = true, name = "Live Preview Field")
@Composable
fun PreviewLiveField() {
    Column(modifier = Modifier.padding(16.dp)) {
        LivePreviewField()
    }
}

@Preview(showBackground = true, name = "All Fields")
@Composable
fun PreviewAllFields() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        BasicOutlinedTextField()
        PasswordTextField()
        NumberTextField()
    }
}
