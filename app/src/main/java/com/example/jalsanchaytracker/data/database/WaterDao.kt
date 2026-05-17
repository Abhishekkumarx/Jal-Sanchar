package com.example.jalsanchaytracker.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WaterDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSetup(setup: UserSetup)

    @Query("SELECT * FROM user_setup WHERE id = 1")
    fun getSetup(): Flow<UserSetup?>

    @Insert
    suspend fun insertEntry(entry: RainfallEntry)

    @Delete
    suspend fun deleteEntry(entry: RainfallEntry)

    @Query("DELETE FROM rainfall_entries")
    suspend fun deleteAllEntries()

    @Query("DELETE FROM user_setup")
    suspend fun deleteSetup()

    @Query("SELECT * FROM rainfall_entries ORDER BY dateMillis DESC")
    fun getAllEntries(): Flow<List<RainfallEntry>>

    @Query("SELECT * FROM rainfall_entries WHERE dateMillis >= :startMillis AND dateMillis <= :endMillis ORDER BY dateMillis DESC")
    fun getMonthlyData(startMillis: Long, endMillis: Long): Flow<List<RainfallEntry>>

    @Query("SELECT SUM(litersCollected) FROM rainfall_entries")
    fun getTotalWaterSaved(): Flow<Double?>
}
