package com.fanisa.upgradenote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.fanisa.upgradenote.data.database.DatabaseDriverFactory
import com.fanisa.upgradenote.data.repository.NoteRepository
import com.fanisa.upgradenote.presentation.viewmodel.NotesViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val driverFactory = DatabaseDriverFactory(this)

        val repository = NoteRepository(driverFactory)

        val viewModel = NotesViewModel(repository)

        setContent {
            App(viewModel = viewModel)
        }
    }
}