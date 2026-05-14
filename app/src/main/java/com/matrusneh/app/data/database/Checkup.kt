package com.matrusneh.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "checkups")
data class Checkup(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String = "",
    val scheduledDate: Long = 0L,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)