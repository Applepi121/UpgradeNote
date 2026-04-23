package com.fanisa.upgradenote.data.repository

import com.fanisa.upgradenote.data.database.DatabaseDriverFactory
import com.fanisa.upgradenote.db.NotesDatabase // GANTI: pastikan pakai package fanisa, bukan itera
import com.fanisa.upgradenote.domain.model.Note
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class NoteRepository(driverFactory: DatabaseDriverFactory) {

    private val database = NotesDatabase(driverFactory.createDriver())
    private val queries = database.noteQueries

    fun getAllNotes(): Flow<List<com.fanisa.upgradenote.db.NoteEntity>> {
        return queries.selectAll().asFlow().mapToList(Dispatchers.IO)
    }
}