package com.matrusneh.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: Int = 1,
    val motherName: String = "",
    val expectedDeliveryDate: Long = 0L,
    val gravida: Int = 1,
    val para: Int = 0,
    val ashaWorkerPhone: String = "",
    val createdAt: Long = System.currentTimeMillis()
)