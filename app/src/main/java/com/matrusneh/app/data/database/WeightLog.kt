package com.matrusneh.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "weight_logs")
data class WeightLog(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val weightKg: Float = 0f,
    val loggedAt: Long = System.currentTimeMillis(),
    val note: String = ""
)