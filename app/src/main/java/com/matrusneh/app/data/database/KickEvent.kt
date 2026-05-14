package com.matrusneh.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kick_events")
data class KickEvent(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val sessionId: String = ""
)