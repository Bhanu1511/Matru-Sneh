package com.matrusneh.app

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.matrusneh.app.data.repository.CheckupRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class CheckupReminderWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val repository: CheckupRepository
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        repository.getUpcomingCheckups().collect { checkups ->
            checkups.forEach { checkup ->
                val daysLeft = (checkup.scheduledDate - System.currentTimeMillis()) /
                        (1000 * 60 * 60 * 24)
                if (daysLeft in 0..3) {
                    NotificationHelper.showCheckupNotification(
                        applicationContext,
                        checkup.title,
                        daysLeft
                    )
                }
            }
        }
        return Result.success()
    }
}