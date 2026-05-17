package com.example.jalsanchaytracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.jalsanchaytracker.ui.components.AnimatedWaterTank
import com.example.jalsanchaytracker.ui.components.StatCard
import com.example.jalsanchaytracker.ui.viewmodel.WaterViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(viewModel: WaterViewModel) {
    val totalSaved by viewModel.totalWaterSaved.collectAsState()
    val setup by viewModel.userSetup.collectAsState()

    val waterDays = (totalSaved / 135).toInt()
    val waterWealthScore = (totalSaved / 10).toInt()
    val tankCapacity = setup?.tankCapacityLiters ?: 1.0
    val currentTankLevel = totalSaved.coerceAtMost(tankCapacity)
    val fillPercentage = if (tankCapacity > 0) (currentTankLevel / tankCapacity).toFloat() else 0f

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard", color = MaterialTheme.colorScheme.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Water Wealth Score",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(
                text = "$waterWealthScore",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            AnimatedWaterTank(fillPercentage = fillPercentage)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "${"%.1f".format(currentTankLevel)} / ${"%.1f".format(tankCapacity)} Liters",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(32.dp))

            StatCard(title = "Total Water Saved", value = "${"%.1f".format(totalSaved)} L")
            Spacer(modifier = Modifier.height(16.dp))
            StatCard(title = "Household Water Days", value = "$waterDays Days")
        }
    }
}
