package com.matrusneh.app.data.repository

import com.matrusneh.app.data.database.BpDao
import com.matrusneh.app.data.database.BpLog
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BpRepository @Inject constructor(
    private val bpDao: BpDao
) {
    fun getAllBpLogs(): Flow<List<BpLog>> = bpDao.getAllBpLogs()

    suspend fun insertBp(log: BpLog) = bpDao.insertBp(log)

    suspend fun deleteBp(log: BpLog) = bpDao.deleteBp(log)
}