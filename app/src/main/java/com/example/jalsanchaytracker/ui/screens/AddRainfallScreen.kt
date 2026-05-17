package com.example.jalsanchaytracker.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.jalsanchaytracker.ui.viewmodel.WaterViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRainfallScreen(viewModel: WaterViewModel) {
    val userSetup by viewModel.userSetup.collectAsState()
    var rainfallMm by remember { mutableStateOf("") }
    var roofArea by remember { mutableStateOf(userSetup?.roofAreaSqFt?.toString() ?: "") }
    var tankCapacity by remember { mutableStateOf(userSetup?.tankCapacityLiters?.toString() ?: "") }
    val context = LocalContext.current

    LaunchedEffect(userSetup) {
        if (roofArea.isEmpty() && userSetup != null) {
            roofArea = userSetup?.roofAreaSqFt?.toString() ?: ""
            tankCapacity = userSetup?.tankCapacityLiters?.toString() ?: ""
        }
    }

    val calculatedLiters = if (rainfallMm.isNotEmpty() && roofArea.isNotEmpty()) {
        val mm = rainfallMm.toDoubleOrNull() ?: 0.0
        val area = roofArea.toDoubleOrNull() ?: 0.0
        mm * area * 0.0929 * (userSetup?.runoffCoefficient ?: 0.8)
    } else {
        0.0
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Log Rainfall", color = MaterialTheme.colorScheme.onPrimary) },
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
            OutlinedTextField(
                value = roofArea,
                onValueChange = { roofArea = it },
                label = { Text("Roof Area (sq ft)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = tankCapacity,
                onValueChange = { tankCapacity = it },
                label = { Text("Tank Capacity (Liters)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = rainfallMm,
                onValueChange = { rainfallMm = it },
                label = { Text("Rainfall (mm)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Estimated Collection", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "${"%.2f".format(calculatedLiters)} Liters",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val mm = rainfallMm.toDoubleOrNull()
                    val area = roofArea.toDoubleOrNull()
                    val tank = tankCapacity.toDoubleOrNull()
                    if (mm != null && mm > 0 && area != null && tank != null) {
                        viewModel.saveSetup(area, tank, userSetup?.runoffCoefficient ?: 0.8)
                        viewModel.addRainfallEntry(mm)
                        Toast.makeText(context, "Rainfall logged successfully!", Toast.LENGTH_SHORT).show()
                        rainfallMm = ""
                    } else {
                        Toast.makeText(context, "Please enter valid amounts", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Entry")
            }
        }
    }
}
