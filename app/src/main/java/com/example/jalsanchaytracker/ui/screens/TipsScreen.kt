package com.example.jalsanchaytracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Tip(val title: String, val description: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TipsScreen() {
    val tips = listOf(
        Tip("Clean Rooftop Before Monsoon", "Ensure your catchment area is free of leaves and dirt before the rains start to avoid clogging."),
        Tip("Maintain Filters Regularly", "Clean the mesh filters once a month during the rainy season for optimal water quality."),
        Tip("Use First-Flush Diverters", "Divert the first spell of rain to wash away the initial pollutants from the roof."),
        Tip("Reuse for Gardening", "Collected rainwater is excellent for plants as it is free from harsh chemicals like chlorine."),
        Tip("Reduce Household Wastage", "Fix leaking taps and use water-efficient fixtures to maximize your stored water's utility.")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Eco Tips", color = MaterialTheme.colorScheme.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(tips) { tip ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            Icon(Icons.Default.Eco, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(tip.title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(tip.description, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
