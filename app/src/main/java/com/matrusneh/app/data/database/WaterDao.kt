package com.matrusneh.app.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface WaterDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWaterLog(log: WaterLog)

    @Query("SELECT * FROM water_logs WHERE date = :date ORDER BY loggedAt DESC LIMIT 1")
    fun getWaterLogForDate(date: String): Flow<WaterLog?>

    @Query("SELECT * FROM water_logs ORDER BY loggedAt DESC")
    fun getAllWaterLogs(): Flow<List<WaterLog>>
}