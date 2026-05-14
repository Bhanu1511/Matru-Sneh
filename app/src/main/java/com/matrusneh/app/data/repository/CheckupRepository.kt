package com.matrusneh.app.data.repository

import com.matrusneh.app.data.database.Checkup
import com.matrusneh.app.data.database.CheckupDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CheckupRepository @Inject constructor(
    private val checkupDao: CheckupDao
) {
    fun getUpcomingCheckups(): Flow<List<Checkup>> =
        checkupDao.getUpcomingCheckups()

    suspend fun addCheckup(checkup: Checkup) {
        checkupDao.addCheckup(checkup)
    }

    suspend fun updateCheckup(checkup: Checkup) {
        checkupDao.updateCheckup(checkup)
    }

    suspend fun deleteCheckup(checkup: Checkup) {
        checkupDao.deleteCheckup(checkup)
    }
}