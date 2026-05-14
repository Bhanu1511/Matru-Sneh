package com.matrusneh.app.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface KickEventDao {
    @Insert
    suspend fun insertKick(kick: KickEvent)

    @Query("SELECT * FROM kick_events ORDER BY timestamp DESC")
    fun getAllKicks(): Flow<List<KickEvent>>

    @Query("SELECT * FROM kick_events WHERE timestamp >= :startTime ORDER BY timestamp ASC")
    fun getKicksSince(startTime: Long): Flow<List<KickEvent>>

    @Query("SELECT COUNT(*) FROM kick_events WHERE timestamp >= :startTime AND timestamp <= :endTime")
    fun getKickCountInRange(startTime: Long, endTime: Long): Flow<Int>
}