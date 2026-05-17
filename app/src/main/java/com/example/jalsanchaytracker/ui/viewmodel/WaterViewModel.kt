package com.example.jalsanchaytracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jalsanchaytracker.data.database.RainfallEntry
import com.example.jalsanchaytracker.data.database.UserSetup
import com.example.jalsanchaytracker.data.repository.WaterRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class WaterViewModel(private val repository: WaterRepository) : ViewModel() {

    val userSetup: StateFlow<UserSetup?> = repository.userSetup
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val totalWaterSaved: StateFlow<Double> = repository.totalWaterSaved
        .map { it ?: 0.0 }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val allEntries: StateFlow<List<RainfallEntry>> = repository.allEntries
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun saveSetup(roofArea: Double, tankCapacity: Double, runoffCoefficient: Double) {
        viewModelScope.launch {
            repository.insertSetup(
                UserSetup(
                    roofAreaSqFt = roofArea,
                    tankCapacityLiters = tankCapacity,
                    runoffCoefficient = runoffCoefficient
                )
            )
        }
    }

    fun addRainfallEntry(rainfallMm: Double) {
        val setup = userSetup.value ?: return
        
        // Formula: Roof Area × Rainfall × 0.0929 × Runoff Coefficient
        val litersCollected = setup.roofAreaSqFt * rainfallMm * 0.0929 * setup.runoffCoefficient
        val impactScore = (litersCollected / 10).toInt() // Example simple score

        viewModelScope.launch {
            repository.insertEntry(
                RainfallEntry(
                    dateMillis = System.currentTimeMillis(),
                    rainfallMm = rainfallMm,
                    litersCollected = litersCollected,
                    impactScore = impactScore
                )
            )
        }
    }

    fun deleteEntry(entry: RainfallEntry) {
        viewModelScope.launch {
            repository.deleteEntry(entry)
        }
    }

    fun deleteAllData() {
        viewModelScope.launch {
            repository.deleteAllEntries()
            repository.deleteSetup()
        }
    }
}
