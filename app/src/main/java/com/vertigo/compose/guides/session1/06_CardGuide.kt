package com.vertigo.compose.guides.session1

// Session 1 - Guide 06: Card
// Cards group related content inside a container.
// Card = filled background (default).
// ElevatedCard = has a shadow.
// OutlinedCard = has a border.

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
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

// 1. Basic Card
@Composable
fun BasicCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    ) {
        Text(
            text = "I am a basic Card",
            modifier = Modifier.padding(16.dp),
            fontSize = 16.sp
        )
    }
}

// 2. ElevatedCard (with shadow)
@Composable
fun ElevatedCardExample() {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp)
    ) {
        Text(
            text = "ElevatedCard with shadow",
            modifier = Modifier.padding(16.dp),
            fontSize = 16.sp
        )
    }
}

// 3. OutlinedCard (with border)
@Composable
fun OutlinedCardExample() {
    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "OutlinedCard with border",
            modifier = Modifier.padding(16.dp),
            fontSize = 16.sp
        )
    }
}

// 4. Clickable Card
@Composable
fun ClickableCard() {
    Card(
        onClick = { /* handle tap */ },
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Tap anywhere on this card",
            modifier = Modifier.padding(16.dp),
            fontWeight = FontWeight.Medium
        )
    }
}

// 5. Profile Card (Row + Column inside an ElevatedCard)
@Composable
fun ProfileCard() {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF6650A4)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "AW",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = "Amina Wanjiku",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = "Android - Kotlin - Compose",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }
    }
}

// 6. Custom Card Colors and Shape
@Composable
fun CustomColorCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF6650A4),
            contentColor = Color.White
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Custom Card", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Using CardDefaults.cardColors", fontSize = 12.sp)
        }
    }
}

// 7. Article Card
@Composable
fun ArticleCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "COMPOSE SESSION",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF6650A4),
                letterSpacing = 1.5.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Introduction to Jetpack Compose",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Compose replaces XML layouts with Kotlin functions that describe your UI.",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Text(
                    text = "Read more",
                    color = Color(0xFF6650A4),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                )
            }
        }
    }
}

// Previews

@Preview(showBackground = true, name = "Basic Card")
@Composable
fun PreviewBasicCard() = BasicCard()

@Preview(showBackground = true, name = "Elevated Card")
@Composable
fun PreviewElevatedCard() = ElevatedCardExample()

@Preview(showBackground = true, name = "Outlined Card")
@Composable
fun PreviewOutlinedCard() = OutlinedCardExample()

@Preview(showBackground = true, name = "Clickable Card")
@Composable
fun PreviewClickableCard() = ClickableCard()

@Preview(showBackground = true, name = "Profile Card")
@Composable
fun PreviewProfileCard() = ProfileCard()

@Preview(showBackground = true, name = "Custom Color Card")
@Composable
fun PreviewCustomColorCard() = CustomColorCard()

@Preview(showBackground = true, name = "Article Card")
@Composable
fun PreviewArticleCard() = ArticleCard()
