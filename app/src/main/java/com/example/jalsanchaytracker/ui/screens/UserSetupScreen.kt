package com.example.jalsanchaytracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.jalsanchaytracker.ui.viewmodel.WaterViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserSetupScreen(
    viewModel: WaterViewModel,
    onSetupComplete: () -> Unit
) {
    val userSetup by viewModel.userSetup.collectAsState()

    var roofArea by remember { mutableStateOf("") }
    var tankCapacity by remember { mutableStateOf("") }
    var runoffCoeff by remember { mutableStateOf("0.8") }
    var showError by remember { mutableStateOf(false) }
    
    // Pre-fill if exists
    LaunchedEffect(userSetup) {
        userSetup?.let {
            roofArea = it.roofAreaSqFt.toString()
            tankCapacity = it.tankCapacityLiters.toString()
            runoffCoeff = it.runoffCoefficient.toString()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("App Setup", color = MaterialTheme.colorScheme.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Welcome to Jal-Sanchay Tracker!",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            OutlinedTextField(
                value = roofArea,
                onValueChange = { roofArea = it },
                label = { Text("Roof Area (sq ft)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = tankCapacity,
                onValueChange = { tankCapacity = it },
                label = { Text("Water Tank Capacity (Liters)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = runoffCoeff,
                onValueChange = { runoffCoeff = it },
                label = { Text("Runoff Coefficient") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                trailingIcon = {
                    IconButton(onClick = { /* Could show a dialog/tooltip here */ }) {
                        Icon(Icons.Default.Info, contentDescription = "Info")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = "Runoff coefficient is the fraction of rainfall that becomes runoff. Typical is 0.8 for concrete roofs.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
            )

            if (showError) {
                Text("Please enter valid numeric values", color = MaterialTheme.colorScheme.error)
            }

            Button(
                onClick = {
                    val roof = roofArea.toDoubleOrNull()
                    val tank = tankCapacity.toDoubleOrNull()
                    val runoff = runoffCoeff.toDoubleOrNull()

                    if (roof != null && tank != null && runoff != null && roof > 0 && tank > 0) {
                        viewModel.saveSetup(roof, tank, runoff)
                        onSetupComplete()
                    } else {
                        showError = true
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Configuration")
            }
        }
    }
}
