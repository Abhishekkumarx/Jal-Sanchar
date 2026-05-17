package com.example.jalsanchaytracker.data.repository

import com.example.jalsanchaytracker.data.database.RainfallEntry
import com.example.jalsanchaytracker.data.database.UserSetup
import com.example.jalsanchaytracker.data.database.WaterDao
import kotlinx.coroutines.flow.Flow

class WaterRepository(private val waterDao: WaterDao) {

    val userSetup: Flow<UserSetup?> = waterDao.getSetup()
    val allEntries: Flow<List<RainfallEntry>> = waterDao.getAllEntries()
    val totalWaterSaved: Flow<Double?> = waterDao.getTotalWaterSaved()

    suspend fun insertSetup(setup: UserSetup) {
        waterDao.insertSetup(setup)
    }

    suspend fun insertEntry(entry: RainfallEntry) {
        waterDao.insertEntry(entry)
    }

    suspend fun deleteEntry(entry: RainfallEntry) {
        waterDao.deleteEntry(entry)
    }

    suspend fun deleteAllEntries() {
        waterDao.deleteAllEntries()
    }

    suspend fun deleteSetup() {
        waterDao.deleteSetup()
    }

    fun getMonthlyData(startMillis: Long, endMillis: Long): Flow<List<RainfallEntry>> {
        return waterDao.getMonthlyData(startMillis, endMillis)
    }
}
