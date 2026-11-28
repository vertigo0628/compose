package com.vertigo.compose.guides.session1

// Session 1 - Guide 04: Modifier
// Modifier lets you style, size, and add behavior to any composable.
// You chain calls with dots, and the order matters.

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. padding
// Adds space around the content.
@Composable
fun PaddingExample() {
    Text(
        text = "I have 16dp padding all around",
        modifier = Modifier
            .background(Color(0xFFE8DEF8))
            .padding(16.dp)
    )
}

// 2. size and fillMaxWidth
@Composable
fun SizeExample() {
    Column(modifier = Modifier.padding(16.dp)) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFF6650A4))
        )

        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp)
                .background(Color(0xFFCCC2DC))
        )
    }
}

// 3. background and clip (shapes)
@Composable
fun ShapeExample() {
    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(100.dp, 48.dp)
                .background(Color(0xFF6650A4), shape = RoundedCornerShape(24.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Rounded", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(Color(0xFFEFB8C8)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Circle", fontSize = 11.sp)
        }
    }
}

// 4. border
@Composable
fun BorderExample() {
    Box(
        modifier = Modifier
            .padding(16.dp)
            .size(120.dp, 56.dp)
            .border(2.dp, Color(0xFF6650A4), RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Bordered Box")
    }
}

// 5. clickable
// Makes any composable respond to taps.
@Composable
fun ClickableBox() {
    Box(
        modifier = Modifier
            .padding(16.dp)
            .size(160.dp, 56.dp)
            .background(Color(0xFF6650A4), RoundedCornerShape(12.dp))
            .clickable { /* handle tap */ },
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Tap Me", color = Color.White, fontWeight = FontWeight.Bold)
    }
}

// 6. Modifier order matters
// padding before background acts like outer margin.
// padding after background acts like inner spacing.
@Composable
fun ModifierOrderExample() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "padding then background", fontSize = 12.sp, color = Color.Gray)
        Box(
            modifier = Modifier
                .padding(16.dp)
                .background(Color(0xFFCCC2DC))
                .size(200.dp, 48.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "background then padding", fontSize = 12.sp, color = Color.Gray)
        Box(
            modifier = Modifier
                .background(Color(0xFF6650A4))
                .padding(16.dp)
                .size(200.dp, 48.dp)
        )
    }
}

// Previews

@Preview(showBackground = true, name = "Padding")
@Composable
fun PreviewPadding() {
    Box(modifier = Modifier.padding(16.dp)) {
        PaddingExample()
    }
}

@Preview(showBackground = true, name = "Size and fillMaxWidth")
@Composable
fun PreviewSize() = SizeExample()

@Preview(showBackground = true, name = "Shapes")
@Composable
fun PreviewShapes() = ShapeExample()

@Preview(showBackground = true, name = "Border")
@Composable
fun PreviewBorder() = BorderExample()

@Preview(showBackground = true, name = "Clickable Box")
@Composable
fun PreviewClickable() = ClickableBox()

@Preview(showBackground = true, name = "Modifier Order")
@Composable
fun PreviewModifierOrder() = ModifierOrderExample()
