package com.matrusneh.app.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BpDao {
    @Insert
    suspend fun insertBp(log: BpLog)

    @Delete
    suspend fun deleteBp(log: BpLog)

    @Query("SELECT * FROM bp_logs ORDER BY loggedAt DESC")
    fun getAllBpLogs(): Flow<List<BpLog>>
}