package com.matrusneh.app.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WeightDao {
    @Insert
    suspend fun insertWeight(log: WeightLog)

    @Delete
    suspend fun deleteWeight(log: WeightLog)

    @Query("SELECT * FROM weight_logs ORDER BY loggedAt DESC")
    fun getAllWeightLogs(): Flow<List<WeightLog>>
}