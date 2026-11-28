package com.vertigo.compose.guides.session1

// Session 1 - Guide 03: Column, Row, and Box
// Column stacks items vertically (top to bottom).
// Row stacks items horizontally (left to right).
// Box stacks items on top of each other (layers).

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. Column (vertical stack)
@Composable
fun BasicColumn() {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(16.dp)
    ) {
        Text(text = "First")
        Text(text = "Second")
        Text(text = "Third")
    }
}

// 2. Row (horizontal stack)
@Composable
fun BasicRow() {
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(text = "Left")
        Text(text = "Center")
        Text(text = "Right")
    }
}

// 3. Box (overlapping layers)
// Use Modifier.align inside a Box to place each child.
@Composable
fun BasicBox() {
    Box(
        modifier = Modifier
            .size(150.dp)
            .background(Color(0xFFE8DEF8))
    ) {
        Text(
            text = "Top Start",
            modifier = Modifier.align(Alignment.TopStart)
        )
        Text(
            text = "CENTER",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )
        Text(
            text = "Bottom End",
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}

// 4. Spacer
// Adds empty space between two composables.
@Composable
fun SpacerExample() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Above the spacer", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Below the spacer", fontSize = 18.sp)
    }
}

// 5. Combining Row and Column
// Common pattern: circle initials on the left, name and role on the right.
@Composable
fun ProfileLayout() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(Color(0xFF6650A4), shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "KO",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(text = "Kevin Omondi", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = "Android Developer", fontSize = 13.sp, color = Color.Gray)
        }
    }
}

// Previews

@Preview(showBackground = true, name = "Column")
@Composable
fun PreviewBasicColumn() = BasicColumn()

@Preview(showBackground = true, name = "Row")
@Composable
fun PreviewBasicRow() = BasicRow()

@Preview(showBackground = true, name = "Box")
@Composable
fun PreviewBasicBox() {
    Box(modifier = Modifier.padding(16.dp)) {
        BasicBox()
    }
}

@Preview(showBackground = true, name = "Spacer Example")
@Composable
fun PreviewSpacerExample() = SpacerExample()

@Preview(showBackground = true, name = "Profile Layout")
@Composable
fun PreviewProfileLayout() = ProfileLayout()
