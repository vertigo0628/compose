package com.vertigo.compose.guides.session1

// Session 1 - Guide 01: Text
// Text displays words on the screen.
// You can change its size, weight, color, and alignment.

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. Plain Text
// Pass a string to the text parameter.
@Composable
fun PlainText() {
    Text(text = "Hello, Compose!")
}

// 2. Styled Text
// fontSize uses sp units for text.
// fontWeight controls thickness (Normal, Medium, Bold, ExtraBold).
// color sets the text color.
@Composable
fun StyledText() {
    Text(
        text = "Welcome to Jetpack Compose",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF6650A4)
    )
}

// 3. Italic and letter spacing
@Composable
fun ItalicText() {
    Text(
        text = "Class session with Wanjiku and Otieno",
        fontStyle = FontStyle.Italic,
        letterSpacing = 2.sp
    )
}

// 4. MaterialTheme typography
// Uses the app theme sizes instead of writing sp manually.
@Composable
fun ThemedText() {
    Column {
        Text(text = "Headline", style = MaterialTheme.typography.headlineLarge)
        Text(text = "Title", style = MaterialTheme.typography.titleMedium)
        Text(text = "Body", style = MaterialTheme.typography.bodyMedium)
        Text(text = "Label", style = MaterialTheme.typography.labelSmall)
    }
}

// 5. Text alignment
// fillMaxWidth lets the text stretch so centering is visible.
@Composable
fun CenteredText() {
    Text(
        text = "This text is centered",
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}

// Previews

@Preview(showBackground = true, name = "Plain Text")
@Composable
fun PreviewPlainText() = PlainText()

@Preview(showBackground = true, name = "Styled Text")
@Composable
fun PreviewStyledText() = StyledText()

@Preview(showBackground = true, name = "Italic Text")
@Composable
fun PreviewItalicText() = ItalicText()

@Preview(showBackground = true, name = "Themed Text")
@Composable
fun PreviewThemedText() {
    Column(modifier = Modifier.padding(16.dp)) {
        ThemedText()
    }
}

@Preview(showBackground = true, name = "Centered Text")
@Composable
fun PreviewCenteredText() = CenteredText()
