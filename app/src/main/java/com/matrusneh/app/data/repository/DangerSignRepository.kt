package com.matrusneh.app.data.repository

import com.matrusneh.app.data.database.DangerSignLog
import com.matrusneh.app.data.database.DangerSignDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DangerSignRepository @Inject constructor(
    private val dangerSignDao: DangerSignDao
) {
    fun getAllLogs(): Flow<List<DangerSignLog>> =
        dangerSignDao.getAllLogs()

    suspend fun logDangerSign(symptom: String) {
        dangerSignDao.logDangerSign(DangerSignLog(symptom = symptom))
    }
}