package com.example.jalsanchaytracker.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_setup")
data class UserSetup(
    @PrimaryKey val id: Int = 1, // Only one configuration expected
    val roofAreaSqFt: Double,
    val tankCapacityLiters: Double,
    val runoffCoefficient: Double = 0.8
)
