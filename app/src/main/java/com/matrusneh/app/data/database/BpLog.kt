package com.matrusneh.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bp_logs")
data class BpLog(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val systolic: Int = 0,
    val diastolic: Int = 0,
    val loggedAt: Long = System.currentTimeMillis(),
    val note: String = ""
)