package com.matrusneh.app.data.repository

import com.matrusneh.app.data.database.WaterDao
import com.matrusneh.app.data.database.WaterLog
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WaterRepository @Inject constructor(
    private val waterDao: WaterDao
) {
    fun getWaterLogForDate(date: String): Flow<WaterLog?> =
        waterDao.getWaterLogForDate(date)

    fun getAllWaterLogs(): Flow<List<WaterLog>> =
        waterDao.getAllWaterLogs()

    suspend fun saveWaterLog(log: WaterLog) =
        waterDao.insertWaterLog(log)
}