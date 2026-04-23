package com.fanisa.upgradenote.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itera.notes.presentation.viewmodel.NotesViewModel

/**
 * Settings Screen - Manage aplikasi preferences
 */
@Composable
fun SettingsScreen(
    viewModel: NotesViewModel,
    onNavigateBack: () -> Unit
) {
    val currentTheme by viewModel.theme.collectAsState()
    val currentSortOrder by viewModel.sortOrder.collectAsState()

    var selectedTheme by remember { mutableStateOf(currentTheme) }
    var selectedSortOrder by remember { mutableStateOf(currentSortOrder) }
    var autoSync by remember { mutableStateOf(true) }
    var fontSize by remember { mutableStateOf(16f) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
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
                .verticalScroll(rememberScrollState())
        ) {
            // Theme Settings
            SettingSection(title = "Theme") {
                ThemeOption(
                    name = "Light",
                    value = "light",
                    selected = selectedTheme == "light",
                    onSelect = {
                        selectedTheme = it
                        viewModel.changeTheme(it)
                    }
                )

                ThemeOption(
                    name = "Dark",
                    value = "dark",
                    selected = selectedTheme == "dark",
                    onSelect = {
                        selectedTheme = it
                        viewModel.changeTheme(it)
                    }
                )

                ThemeOption(
                    name = "System",
                    value = "system",
                    selected = selectedTheme == "system",
                    onSelect = {
                        selectedTheme = it
                        viewModel.changeTheme(it)
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Sort Order Settings
            SettingSection(title = "Sort Notes By") {
                SortOrderOption(
                    name = "Newest First",
                    value = "newest",
                    selected = selectedSortOrder == "newest",
                    onSelect = {
                        selectedSortOrder = it
                        viewModel.changeSortOrder(it)
                    }
                )

                SortOrderOption(
                    name = "Oldest First",
                    value = "oldest",
                    selected = selectedSortOrder == "oldest",
                    onSelect = {
                        selectedSortOrder = it
                        viewModel.changeSortOrder(it)
                    }
                )

                SortOrderOption(
                    name = "Alphabetical",
                    value = "alphabetical",
                    selected = selectedSortOrder == "alphabetical",
                    onSelect = {
                        selectedSortOrder = it
                        viewModel.changeSortOrder(it)
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Auto Sync Setting
            SettingSection(title = "Sync") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Auto Sync",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Sync notes with server automatically",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }

                    Switch(
                        checked = autoSync,
                        onCheckedChange = { autoSync = it }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Font Size Setting
            SettingSection(title = "Display") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Font Size",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "${fontSize.toInt()}sp",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }

                    Slider(
                        value = fontSize,
                        onValueChange = { fontSize = it },
                        valueRange = 12f..24f,
                        steps = 11,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    )

                    Text(
                        text = "This is how your notes will look",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = fontSize.sp),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // App Info
            SettingSection(title = "About") {
                InfoItem(label = "App Name", value = "Notes App")
                InfoItem(label = "Version", value = "1.0.0")
                InfoItem(label = "Database", value = "SQLDelight")
                InfoItem(label = "Type", value = "Offline-First")
            }
        }
    }
}

/**
 * Setting Section Container
 */
@Composable
fun SettingSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp)
        ) {
            content()
        }
    }
}

/**
 * Theme Option with Radio Button
 */
@Composable
fun ThemeOption(
    name: String,
    value: String,
    selected: Boolean,
    onSelect: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(
                selected = selected,
                onClick = { onSelect(value) },
                role = Role.RadioButton
            )
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = { onSelect(value) },
            modifier = Modifier.padding(end = 12.dp)
        )

        Text(
            text = name,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

/**
 * Sort Order Option with Radio Button
 */
@Composable
fun SortOrderOption(
    name: String,
    value: String,
    selected: Boolean,
    onSelect: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(
                selected = selected,
                onClick = { onSelect(value) },
                role = Role.RadioButton
            )
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = { onSelect(value) },
            modifier = Modifier.padding(end = 12.dp)
        )

        Text(
            text = name,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

/**
 * Info Item untuk display app info
 */
@Composable
fun InfoItem(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
    }
}