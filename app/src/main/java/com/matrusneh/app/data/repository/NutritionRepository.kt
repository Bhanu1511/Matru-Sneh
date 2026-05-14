package com.matrusneh.app.data.repository

import com.matrusneh.app.data.database.NutritionLog
import com.matrusneh.app.data.database.NutritionDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NutritionRepository @Inject constructor(
    private val nutritionDao: NutritionDao
) {
    fun getLogsForDate(date: String): Flow<List<NutritionLog>> =
        nutritionDao.getLogsForDate(date)

    suspend fun logFood(log: NutritionLog) {
        nutritionDao.logFood(log)
    }

    suspend fun clearLogsForDate(date: String) {
        nutritionDao.clearLogsForDate(date)
    }
}