package com.example.jalsanchaytracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jalsanchaytracker.ui.viewmodel.WaterViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(viewModel: WaterViewModel) {
    val allEntries by viewModel.allEntries.collectAsState()
    val totalSaved = allEntries.sumOf { it.litersCollected }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reports", color = MaterialTheme.colorScheme.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {
                        Text("Total All Time", style = MaterialTheme.typography.titleMedium)
                        TextButton(onClick = { viewModel.deleteAllData() }) {
                            Text("Clear All Data", color = MaterialTheme.colorScheme.error)
                        }
                    }
                    Text(
                        text = "${"%.1f".format(totalSaved)} Liters",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text("Total Entries: ${allEntries.size}", style = MaterialTheme.typography.bodyMedium)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("History", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            if (allEntries.isEmpty()) {
                Text("No rainfall entries yet.")
            } else {
                LazyColumn {
                    items(allEntries) { entry ->
                        val date = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date(entry.dateMillis))
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(date, style = MaterialTheme.typography.labelMedium)
                                    Text("${entry.rainfallMm} mm", style = MaterialTheme.typography.bodyMedium)
                                }
                                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                                    Column(horizontalAlignment = androidx.compose.ui.Alignment.End, modifier = Modifier.padding(end = 8.dp)) {
                                        Text("+${"%.1f".format(entry.litersCollected)} L", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                                        Text("Score: ${entry.impactScore}", style = MaterialTheme.typography.labelSmall)
                                    }
                                    IconButton(onClick = { viewModel.deleteEntry(entry) }) {
                                        Icon(Icons.Filled.Delete, contentDescription = "Delete Entry", tint = MaterialTheme.colorScheme.error)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
