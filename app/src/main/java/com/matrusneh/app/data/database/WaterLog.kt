package com.matrusneh.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "water_logs")
data class WaterLog(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val glasses: Int = 0,
    val date: String = "",
    val loggedAt: Long = System.currentTimeMillis()
)