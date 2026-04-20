package com.iu.taskmasterpro.presentation.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit
) {
    var darkMode by remember { mutableStateOf(false) }
    var notifications by remember { mutableStateOf(true) }
    var soundEnabled by remember { mutableStateOf(true) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Einstellungen") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Zurück")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Allgemein
            SettingsSection(title = "Allgemein") {
                SettingItem(
                    title = "Dunkelmodus",
                    subtitle = "App-Dunkelmodus aktivieren",
                    icon = Icons.Default.DarkMode,
                    action = {
                        Switch(
                            checked = darkMode,
                            onCheckedChange = { darkMode = it }
                        )
                    }
                )
                
                SettingItem(
                    title = "Sprache",
                    subtitle = "Deutsch",
                    icon = Icons.Default.Language,
                    action = {
                        IconButton(onClick = { /* Language */ }) {
                            Icon(Icons.Default.ArrowForward, contentDescription = "Ändern")
                        }
                    }
                )
            }
            
            // Benachrichtigungen
            SettingsSection(title = "Benachrichtigungen") {
                SettingItem(
                    title = "Push-Benachrichtigungen",
                    subtitle = "Aufgaben-Erinnerungen aktivieren",
                    icon = Icons.Default.Notifications,
                    action = {
                        Switch(
                            checked = notifications,
                            onCheckedChange = { notifications = it }
                        )
                    }
                )
                
                SettingItem(
                    title = "Ton",
                    subtitle = "Benachrichtigungston abspielen",
                    icon = Icons.Default.VolumeUp,
                    action = {
                        Switch(
                            checked = soundEnabled,
                            onCheckedChange = { soundEnabled = it }
                        )
                    }
                )
            }
            
            // Daten & Speicher
            SettingsSection(title = "Daten & Speicher") {
                SettingItem(
                    title = "Daten exportieren",
                    subtitle = "Aufgaben als CSV exportieren",
                    icon = Icons.Default.FileDownload,
                    action = {
                        IconButton(onClick = { /* Export */ }) {
                            Icon(Icons.Default.ArrowForward, contentDescription = "Exportieren")
                        }
                    }
                )
                
                SettingItem(
                    title = "Daten löschen",
                    subtitle = "Alle Aufgaben löschen",
                    icon = Icons.Default.Delete,
                    action = {
                        IconButton(onClick = { /* Delete */ }) {
                            Icon(Icons.Default.ArrowForward, contentDescription = "Löschen")
                        }
                    }
                )
            }
            
            // Über
            SettingsSection(title = "Über") {
                SettingItem(
                    title = "Version",
                    subtitle = "TaskMaster Pro v1.0.0",
                    icon = Icons.Default.Info,
                    action = { }
                )
                
                SettingItem(
                    title = "Hilfe & Support",
                    subtitle = "Hilfe und Kontakt",
                    icon = Icons.Default.Help,
                    action = {
                        IconButton(onClick = { /* Help */ }) {
                            Icon(Icons.Default.ArrowForward, contentDescription = "Hilfe")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun SettingsSection(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(16.dp))
            content()
        }
    }
}

@Composable
fun SettingItem(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    action: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        action()
    }
}
