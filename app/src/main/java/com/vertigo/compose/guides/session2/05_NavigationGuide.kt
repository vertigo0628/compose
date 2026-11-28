package com.vertigo.compose.guides.session2

// Session 2 - Guide 05: Navigation Between Screens
// Each screen is just a composable function.
// The simplest way to switch screens is using a state variable.

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Simple screen names as constants
const val SCREEN_HOME = "home"
const val SCREEN_DETAIL = "detail"
const val SCREEN_ABOUT = "about"

// 1. State-based screen switcher
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleNavigation() {
    var currentScreen by remember { mutableStateOf(SCREEN_HOME) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when (currentScreen) {
                            SCREEN_HOME -> "Home"
                            SCREEN_DETAIL -> "Detail"
                            SCREEN_ABOUT -> "About"
                            else -> "App"
                        }
                    )
                },
                navigationIcon = {
                    if (currentScreen != SCREEN_HOME) {
                        TextButton(onClick = { currentScreen = SCREEN_HOME }) {
                            Text(text = "Back")
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        when (currentScreen) {
            SCREEN_HOME -> HomeScreen(
                onGoToDetail = { currentScreen = SCREEN_DETAIL },
                onGoToAbout = { currentScreen = SCREEN_ABOUT },
                modifier = Modifier.padding(paddingValues)
            )
            SCREEN_DETAIL -> DetailScreen(modifier = Modifier.padding(paddingValues))
            SCREEN_ABOUT -> AboutScreen(modifier = Modifier.padding(paddingValues))
        }
    }
}

@Composable
fun HomeScreen(
    onGoToDetail: () -> Unit,
    onGoToAbout: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Home",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Karibu! Choose a screen below.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onGoToDetail,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Go to Detail Screen")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = onGoToAbout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Go to About Screen")
        }
    }
}

@Composable
fun DetailScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Detail Screen", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "You navigated here from Home.\nTap Back in the top bar to return.",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun AboutScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "About", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Compose Session Guide\nKotlin Android Class",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

// Previews

@Preview(showBackground = true, name = "Full Navigation Demo", showSystemUi = true)
@Composable
fun PreviewSimpleNavigation() = SimpleNavigation()

@Preview(showBackground = true, name = "Home Screen Only")
@Composable
fun PreviewHomeScreen() {
    HomeScreen(onGoToDetail = {}, onGoToAbout = {})
}

@Preview(showBackground = true, name = "Detail Screen Only")
@Composable
fun PreviewDetailScreen() = DetailScreen()

@Preview(showBackground = true, name = "About Screen Only")
@Composable
fun PreviewAboutScreen() = AboutScreen()
