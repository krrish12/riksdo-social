package com.riksdo.social

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private enum class Destination(val label: String, val symbol: String) {
    Home("Home", "⌂"), Search("Search", "⌕"), Create("Create", "+"),
    Reels("Reels", "▷"), Profile("Profile", "○")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RiksdoSocialApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RiksdoSocialApp() {
    var selected by remember { mutableStateOf(Destination.Home) }
    MaterialTheme(colorScheme = lightColorScheme()) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("riksdo", style = MaterialTheme.typography.headlineSmall) }
                )
            },
            bottomBar = {
                NavigationBar {
                    Destination.entries.forEach { destination ->
                        NavigationBarItem(
                            selected = selected == destination,
                            onClick = { selected = destination },
                            icon = { Text(destination.symbol) },
                            label = { Text(destination.label) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(selected.label, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(8.dp))
                Text(
                    when (selected) {
                        Destination.Home -> "Your social feed will appear here."
                        Destination.Search -> "Discover people, posts and topics."
                        Destination.Create -> "Create a post or share a moment."
                        Destination.Reels -> "Short videos will appear here."
                        Destination.Profile -> "Your profile and posts will appear here."
                    },
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(Modifier.height(12.dp))
                Text("Milestone 1 · App foundation", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}
