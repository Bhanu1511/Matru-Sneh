package com.matrusneh.app.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CheckupDao {
    @Insert
    suspend fun addCheckup(checkup: Checkup)

    @Update
    suspend fun updateCheckup(checkup: Checkup)

    @Delete
    suspend fun deleteCheckup(checkup: Checkup)

    @Query("SELECT * FROM checkups WHERE isCompleted = 0 ORDER BY scheduledDate ASC")
    fun getUpcomingCheckups(): Flow<List<Checkup>>
}