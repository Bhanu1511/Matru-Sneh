package com.matrusneh.app.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface DangerSignDao {
    @Insert
    suspend fun logDangerSign(log: DangerSignLog)

    @Query("SELECT * FROM danger_sign_logs ORDER BY loggedAt DESC")
    fun getAllLogs(): Flow<List<DangerSignLog>>
}