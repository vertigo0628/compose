package com.vertigo.compose.guides.session2

// Session 2 - Guide 04: Scaffold and TopAppBar
// Scaffold is the standard screen layout structure in Material 3.
// It provides slots for topBar, bottomBar, floatingActionButton, and main content.

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. Scaffold with TopAppBar
// Always pass paddingValues to your content so nothing hides under the top bar.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BasicScaffold() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "My App") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(text = "Hello from inside Scaffold!", fontSize = 18.sp)
        }
    }
}

// 2. TopAppBar with navigation button and action button
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarWithActions() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Session 2") },
                navigationIcon = {
                    TextButton(onClick = { /* go back */ }) {
                        Text(text = "Back")
                    }
                },
                actions = {
                    TextButton(onClick = { /* save */ }) {
                        Text(text = "Save")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(text = "TopAppBar with buttons", fontSize = 18.sp)
        }
    }
}

// 3. CenterAlignedTopAppBar with custom colors
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CenteredTopBar() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Compose Guide",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(text = "Centered top bar", fontSize = 18.sp)
        }
    }
}

// 4. Scaffold with FloatingActionButton (FAB)
// FAB sits in the bottom-right corner for the primary screen action.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldWithFAB() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("My Notes") })
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* add new note */ }
            ) {
                Text(text = "+", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Tap + to add a note", color = Color.Gray, fontSize = 16.sp)
        }
    }
}

// 5. Scaffold with BottomAppBar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldWithBottomBar() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Home") })
        },
        bottomBar = {
            BottomAppBar {
                Text(
                    text = "Bottom Bar - navigation goes here",
                    modifier = Modifier.padding(16.dp),
                    color = Color.Gray
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(text = "Main content area", fontSize = 18.sp)
        }
    }
}

// Previews

@Preview(showBackground = true, name = "Basic Scaffold", showSystemUi = true)
@Composable
fun PreviewBasicScaffold() = BasicScaffold()

@Preview(showBackground = true, name = "TopBar with Actions", showSystemUi = true)
@Composable
fun PreviewTopBarWithActions() = TopAppBarWithActions()

@Preview(showBackground = true, name = "Centered TopBar", showSystemUi = true)
@Composable
fun PreviewCenteredTopBar() = CenteredTopBar()

@Preview(showBackground = true, name = "Scaffold + FAB", showSystemUi = true)
@Composable
fun PreviewScaffoldFAB() = ScaffoldWithFAB()

@Preview(showBackground = true, name = "Scaffold + BottomBar", showSystemUi = true)
@Composable
fun PreviewScaffoldBottomBar() = ScaffoldWithBottomBar()
