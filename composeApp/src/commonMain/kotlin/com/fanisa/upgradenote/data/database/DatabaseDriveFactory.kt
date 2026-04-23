package com.fanisa.upgradenote.data.database

import app.cash.sqldelight.db.sqlDriver

expect class DatabaseDriverFactory {
    fun createDriver(): sqlDriver
}