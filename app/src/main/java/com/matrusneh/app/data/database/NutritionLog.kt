package com.matrusneh.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "nutrition_logs")
data class NutritionLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: String = "",
    val foodItem: String = "",
    val category: String = "",
    val checkedAt: Long = System.currentTimeMillis()
)