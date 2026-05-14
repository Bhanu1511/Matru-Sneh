package com.matrusneh.app.data.repository

import com.matrusneh.app.data.database.WeightDao
import com.matrusneh.app.data.database.WeightLog
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WeightRepository @Inject constructor(
    private val weightDao: WeightDao
) {
    fun getAllWeightLogs(): Flow<List<WeightLog>> = weightDao.getAllWeightLogs()

    suspend fun insertWeight(log: WeightLog) = weightDao.insertWeight(log)

    suspend fun deleteWeight(log: WeightLog) = weightDao.deleteWeight(log)
}