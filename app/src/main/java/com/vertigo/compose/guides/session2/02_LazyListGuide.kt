package com.vertigo.compose.guides.session2

// Session 2 - Guide 02: LazyColumn and LazyRow
// LazyColumn is a scrollable vertical list.
// LazyRow is a scrollable horizontal list.
// They only render items currently visible on screen.

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val townList = listOf(
    "Nairobi", "Mombasa", "Kisumu", "Nakuru", "Eldoret",
    "Thika", "Nyeri", "Machakos", "Malindi", "Kitale"
)

// 1. Basic LazyColumn
@Composable
fun BasicLazyColumn() {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(townList) { town ->
            Text(
                text = town,
                fontSize = 18.sp,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
    }
}

// 2. LazyColumn with Cards
@Composable
fun CardLazyColumn() {
    val students = listOf(
        "Amina Wanjiku", "Brian Otieno", "Cynthia Chebet", "Daniel Mwangi",
        "Eunice Achieng", "Felix Kiprop", "Grace Njeri", "Hassan Juma"
    )

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(students) { student ->
            StudentCard(name = student)
        }
    }
}

@Composable
fun StudentCard(name: String) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.elevatedCardElevation(2.dp)
    ) {
        Text(
            text = name,
            modifier = Modifier.padding(16.dp),
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

// 3. LazyColumn with index
// itemsIndexed gives both the position index and the item.
@Composable
fun NumberedLazyColumn() {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(townList) { index, town ->
            Text(
                text = "${index + 1}. $town",
                fontSize = 16.sp
            )
        }
    }
}

// 4. LazyRow (horizontal scrolling)
val colorCards = listOf(
    "Red" to Color(0xFFEF5350),
    "Purple" to Color(0xFF7E57C2),
    "Blue" to Color(0xFF42A5F5),
    "Green" to Color(0xFF66BB6A),
    "Orange" to Color(0xFFFFA726)
)

@Composable
fun BasicLazyRow() {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(colorCards) { (label, color) ->
            Card(
                modifier = Modifier.width(100.dp),
                colors = CardDefaults.cardColors(containerColor = color)
            ) {
                Text(
                    text = label,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

// Previews

@Preview(showBackground = true, name = "Basic LazyColumn", heightDp = 400)
@Composable
fun PreviewBasicLazyColumn() = BasicLazyColumn()

@Preview(showBackground = true, name = "Card LazyColumn", heightDp = 400)
@Composable
fun PreviewCardLazyColumn() = CardLazyColumn()

@Preview(showBackground = true, name = "Numbered LazyColumn", heightDp = 400)
@Composable
fun PreviewNumberedLazyColumn() = NumberedLazyColumn()

@Preview(showBackground = true, name = "LazyRow")
@Composable
fun PreviewLazyRow() = BasicLazyRow()
