package com.matrusneh.app

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

object WorkScheduler {

    fun scheduleDailyNutritionReminder(context: Context) {
        val request = PeriodicWorkRequestBuilder<NutritionReminderWorker>(
            1, TimeUnit.DAYS
        )
            .setConstraints(
                Constraints.Builder()
                    .setRequiresBatteryNotLow(true)
                    .build()
            )
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "nutrition_reminder",
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }

    fun scheduleDailyCheckupReminder(context: Context) {
        val request = PeriodicWorkRequestBuilder<CheckupReminderWorker>(
            1, TimeUnit.DAYS
        )
            .setConstraints(
                Constraints.Builder()
                    .setRequiresBatteryNotLow(true)
                    .build()
            )
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "checkup_reminder",
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }
}