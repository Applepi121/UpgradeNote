package com.fanisa.upgradenote.data.settings

import com.russhwolf.settings.Settings
import com.russhwolf.settings.get
import com.russhwolf.settings.set

class SettingsManager(private val settings: Settings) {
    companion object {
        private const val KEY_THEME = "app_theme"
        private const val KEY_SORT_BY_DATE = "sort_by_date"
    }

    // Default theme adalah "system", simpan preferensi user di sini
    var theme: String
        get() = settings[KEY_THEME, "system"]
        set(value) { settings[KEY_THEME] = value }

    var isSortDescending: Boolean
        get() = settings[KEY_SORT_BY_DATE, true]
        set(value) { settings[KEY_SORT_BY_DATE] = value }
}