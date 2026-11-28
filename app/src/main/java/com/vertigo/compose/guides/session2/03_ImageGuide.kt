package com.vertigo.compose.guides.session2

// Session 2 - Guide 03: Image and Shapes
// Image displays pictures in your app using painterResource(id = R.drawable.my_image).
// Because this guide project has no drawable images added yet, we show the exact same
// modifiers (size, clip, CircleShape, RoundedCornerShape, ContentScale) using simple
// drawable-style placeholders and Android's built-in ic_launcher_foreground.

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vertigo.compose.R

// 1. Basic Image from res/drawable
// painterResource loads a drawable resource from your app.
// contentDescription is read aloud by screen readers (pass null if decorative).
@Composable
fun BasicImage() {
    Image(
        painter = painterResource(id = R.drawable.ic_launcher_foreground),
        contentDescription = "App icon",
        modifier = Modifier
            .size(100.dp)
            .background(Color(0xFF6650A4), shape = RoundedCornerShape(16.dp))
    )
}

// 2. ContentScale
// ContentScale controls how the image fits its box:
//   ContentScale.Crop = fills the whole box, crops edges if needed
//   ContentScale.Fit  = fits completely inside without cropping
@Composable
fun ContentScaleDemo() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(16.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = "Crop example",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .background(Color(0xFFE8DEF8))
            )
            Text(text = "Crop", fontSize = 12.sp)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = "Fit example",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(80.dp)
                    .background(Color(0xFFE8DEF8))
            )
            Text(text = "Fit", fontSize = 12.sp)
        }
    }
}

// 3. Circular Image (avatar pattern)
// clip(CircleShape) cuts the image into a circle.
@Composable
fun CircularAvatar() {
    Image(
        painter = painterResource(id = R.drawable.ic_launcher_foreground),
        contentDescription = "User avatar",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(72.dp)
            .clip(CircleShape)
            .background(Color(0xFF6650A4))
    )
}

// 4. Rounded Image (thumbnail pattern)
@Composable
fun RoundedThumbnail() {
    Image(
        painter = painterResource(id = R.drawable.ic_launcher_foreground),
        contentDescription = "Thumbnail",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(120.dp, 80.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFCCC2DC))
    )
}

// 5. Profile row with circular avatar and text
@Composable
fun ProfileRowWithImage() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(Color(0xFF6650A4)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "BM",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(text = "Brian Mwangi", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = "Nairobi, Kenya", fontSize = 12.sp, color = Color.Gray)
        }
    }
}

// Previews

@Preview(showBackground = true, name = "Basic Image")
@Composable
fun PreviewBasicImage() {
    Box(modifier = Modifier.padding(16.dp)) {
        BasicImage()
    }
}

@Preview(showBackground = true, name = "ContentScale Demo")
@Composable
fun PreviewContentScale() = ContentScaleDemo()

@Preview(showBackground = true, name = "Circular Avatar")
@Composable
fun PreviewCircularAvatar() {
    Box(modifier = Modifier.padding(16.dp)) {
        CircularAvatar()
    }
}

@Preview(showBackground = true, name = "Rounded Thumbnail")
@Composable
fun PreviewRoundedThumbnail() {
    Box(modifier = Modifier.padding(16.dp)) {
        RoundedThumbnail()
    }
}

@Preview(showBackground = true, name = "Profile Row")
@Composable
fun PreviewProfileRow() = ProfileRowWithImage()
