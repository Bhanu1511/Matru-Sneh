package com.matrusneh.app.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface NutritionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun logFood(log: NutritionLog)

    @Query("SELECT * FROM nutrition_logs WHERE date = :date")
    fun getLogsForDate(date: String): Flow<List<NutritionLog>>

    @Query("DELETE FROM nutrition_logs WHERE date = :date")
    suspend fun clearLogsForDate(date: String)
}