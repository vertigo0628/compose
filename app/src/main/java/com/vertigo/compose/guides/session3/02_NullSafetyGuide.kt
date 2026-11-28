package com.vertigo.compose.guides.session3

// ============================================================
// SESSION 3 - GUIDE 02: Null Safety
// ============================================================
// In Kotlin, variables cannot be null by default.
// You must explicitly mark a type as nullable with ?.
//
// This eliminates NullPointerException at compile time.
// The compiler forces you to handle nulls before they crash.
//
// Symbols to know:
//   ?       nullable type       (String? can be null)
//   ?.      safe call           (runs only if not null)
//   ?:      Elvis operator      (default value if null)
//   !!      force unwrap        (crashes if null, avoid)
//   let {}  run a block only if not null
// ============================================================

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ----------------------------------------------------------
// SNIPPET 1 - Nullable vs Non-nullable
//
// String  can never be null. Compiler enforces this.
// String? can be null. You must handle it.
//
// Key point: in Java everything could be null silently.
// Kotlin makes you declare your intent upfront.
// ----------------------------------------------------------
fun showNullableVsNonNullable(name: String, nullableName: String?) {
    // name is guaranteed to have a value, safe to use directly
    println("Name length: ${name.length}")

    // nullableName might be null, must handle it
    // println(nullableName.length)   // compiler error - not allowed
    println("Nullable length: ${nullableName?.length}")
}

// ----------------------------------------------------------
// SNIPPET 2 - Safe call operator ?.
// Calls the property or method only if the object is not null.
// Returns null instead of crashing when the value is null.
// ----------------------------------------------------------
fun showSafeCall(name: String?) {
    // If name is null, length is null. No crash.
    val length = name?.length
    println("Length: $length")

    // Chaining safe calls
    val upper = name?.uppercase()
    println("Upper: $upper")
}

// ----------------------------------------------------------
// SNIPPET 3 - Elvis operator ?:
// Provides a fallback when the value is null.
// Read it as: use this OR ELSE use that.
// ----------------------------------------------------------
fun showElvis(username: String?) {
    val display = username ?: "Guest"
    println("Display: $display")

    // Chaining with safe call
    val nameLength = username?.length ?: 0
    println("Length: $nameLength")
}

// ----------------------------------------------------------
// SNIPPET 4 - Combining ?. and ?:
// This is the most common null safety pattern in real apps.
// ----------------------------------------------------------
data class UserProfile(val bio: String?)

fun showCombined(profile: UserProfile?) {
    // profile might be null, profile.bio might be null
    // This handles both cases safely in one line
    val bioLength = profile?.bio?.length ?: 0
    println("Bio length: $bioLength")

    val bioText = profile?.bio ?: "No bio available"
    println("Bio: $bioText")
}

// ----------------------------------------------------------
// SNIPPET 5 - let {} block
// Runs only when the value is not null.
// The parameter inside the block is the guaranteed non-null value.
// ----------------------------------------------------------
fun showLetBlock(email: String?) {
    // This block runs only when email is not null
    email?.let { nonNullEmail ->
        println("Sending email to: $nonNullEmail")
        println("Domain: ${nonNullEmail.substringAfter("@")}")
    }

    // If email is null the block is skipped entirely
}

// ----------------------------------------------------------
// SNIPPET 6 - !! force unwrap
// Tells the compiler "trust me, this is not null."
// If you are wrong the app crashes at runtime.
// Use this rarely and only when truly certain.
// ----------------------------------------------------------
fun showForceUnwrap(value: String?) {
    // Only safe to use !! when you have already checked
    if (value != null) {
        val forced: String = value!!
        println(forced)
    }
}

// ----------------------------------------------------------
// SNIPPET 7 - Null safety in Composables
// Using parameters so the caller decides what is null.
// ----------------------------------------------------------
@Composable
fun NullSafetyDemo(
    username: String?,
    bio: String?,
    score: Int?
) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Elvis gives a fallback when username is null
        Text(
            text = "User: ${username ?: "Not logged in"}",
            fontWeight = FontWeight.Bold
        )

        // Elvis gives a fallback when bio is null
        Text(
            text = "Bio: ${bio ?: "No bio yet"}",
            color = Color.Gray
        )

        // Safe call + Elvis for the score
        Text(
            text = "Score: ${score?.toString() ?: "Not set"}"
        )
    }
}

// ----------------------------------------------------------
// SNIPPET 8 - Profile card with nullable fields
// ----------------------------------------------------------
@Composable
fun NullableProfileCard(username: String?, bio: String?) {
    Card(modifier = Modifier.padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = username ?: "Anonymous",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            // let block - renders only when bio is not null
            bio?.let { nonNullBio ->
                Text(
                    text = nonNullBio,
                    color = Color.Gray
                )
            }
        }
    }
}

// ============================================================
// PREVIEWS
// ============================================================

@Preview(showBackground = true, name = "All values present")
@Composable
fun PreviewNullSafetyAllValues() {
    NullSafetyDemo(
        username = "Amina Wanjiku",
        bio = "Android developer from Nairobi",
        score = 92
    )
}

@Preview(showBackground = true, name = "All values null")
@Composable
fun PreviewNullSafetyAllNull() {
    NullSafetyDemo(
        username = null,
        bio = null,
        score = null
    )
}

@Preview(showBackground = true, name = "Profile with bio")
@Composable
fun PreviewProfileWithBio() = NullableProfileCard(
    username = "Brian Otieno",
    bio = "Software engineer, Mombasa"
)

@Preview(showBackground = true, name = "Profile - null bio")
@Composable
fun PreviewProfileNoBio() = NullableProfileCard(
    username = null,
    bio = null
)
