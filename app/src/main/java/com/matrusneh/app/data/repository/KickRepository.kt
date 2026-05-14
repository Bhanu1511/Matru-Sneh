package com.matrusneh.app.data.repository

import com.matrusneh.app.data.database.KickEvent
import com.matrusneh.app.data.database.KickEventDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class KickRepository @Inject constructor(
    private val kickEventDao: KickEventDao
) {
    suspend fun recordKick(sessionId: String) {
        kickEventDao.insertKick(KickEvent(sessionId = sessionId))
    }

    fun getAllKicks(): Flow<List<KickEvent>> = kickEventDao.getAllKicks()

    fun getKicksSince(startTime: Long): Flow<List<KickEvent>> =
        kickEventDao.getKicksSince(startTime)

    fun getKickCountInRange(startTime: Long, endTime: Long): Flow<Int> =
        kickEventDao.getKickCountInRange(startTime, endTime)
}