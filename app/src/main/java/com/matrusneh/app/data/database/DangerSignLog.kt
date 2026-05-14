package com.matrusneh.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "danger_sign_logs")
data class DangerSignLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val symptom: String = "",
    val loggedAt: Long = System.currentTimeMillis(),
    val actionTaken: Boolean = false
)