package com.example.jalsanchaytracker.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "rainfall_entries")
data class RainfallEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val dateMillis: Long,
    val rainfallMm: Double,
    val litersCollected: Double,
    val impactScore: Int
)
