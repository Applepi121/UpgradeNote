package com.fanisa.upgradenote

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fanisa.upgradenote.presentation.ui.NotesScreen
import com.fanisa.upgradenote.presentation.ui.AddEditNoteScreen
import com.fanisa.upgradenote.presentation.ui.SettingsScreen

@Composable
fun App(viewModel: NotesViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "notes_list") {
        composable("notes_list") {
            NotesScreen(
                viewModel = viewModel,
                onAddNote = { navController.navigate("add_note") },
                onSettingsClick = { navController.navigate("settings") }
            )
        }
        composable("add_note") {
            AddEditNoteScreen(onBack = { navController.popBackStack() })
        }
        composable("settings") {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}