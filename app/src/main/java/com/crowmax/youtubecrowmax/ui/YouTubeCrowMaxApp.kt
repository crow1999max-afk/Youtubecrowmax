package com.crowmax.youtubecrowmax.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.crowmax.youtubecrowmax.ui.screens.DownloadScreen
import com.crowmax.youtubecrowmax.ui.screens.HistoryScreen
import com.crowmax.youtubecrowmax.ui.screens.PlayerScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun YouTubeCrowMaxApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute != "player") {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Download, contentDescription = "تحميل") },
                        label = { Text("تحميل") },
                        selected = currentRoute == "download",
                        onClick = {
                            if (currentRoute != "download") navController.navigate("download") {
                                popUpTo("download") { inclusive = true }
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.History, contentDescription = "السجل") },
                        label = { Text("السجل") },
                        selected = currentRoute == "history",
                        onClick = {
                            if (currentRoute != "history") navController.navigate("history") {
                                popUpTo("history") { inclusive = true }
                            }
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "download",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("download") { DownloadScreen(navController) }
            composable("history") { HistoryScreen(navController) }
            composable("player/{videoId}/{title}") { backStackEntry ->
                val videoId = backStackEntry.arguments?.getString("videoId") ?: ""
                val title = backStackEntry.arguments?.getString("title") ?: ""
                PlayerScreen(videoId, title, navController)
            }
        }
    }
}