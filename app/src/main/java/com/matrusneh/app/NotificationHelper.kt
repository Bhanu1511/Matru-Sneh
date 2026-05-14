package com.matrusneh.app

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat

object NotificationHelper {

    const val CHANNEL_CHECKUP = "checkup_reminders"
    const val CHANNEL_NUTRITION = "nutrition_reminders"

    fun createChannels(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = context.getSystemService(NotificationManager::class.java)

            manager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL_CHECKUP,
                    context.getString(R.string.checkup_title),
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = context.getString(R.string.checkup_subtitle)
                }
            )

            manager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL_NUTRITION,
                    context.getString(R.string.nutrition_title),
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply {
                    description = context.getString(R.string.nutrition_subtitle)
                }
            )
        }
    }

    fun showCheckupNotification(context: Context, title: String, daysLeft: Long) {
        val manager = context.getSystemService(NotificationManager::class.java)
        val notification = NotificationCompat.Builder(context, CHANNEL_CHECKUP)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(context.getString(R.string.notif_checkup_title))
            .setContentText("$title — $daysLeft ${context.getString(R.string.checkup_days)}")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()
        manager.notify(title.hashCode(), notification)
    }

    fun showNutritionNotification(context: Context) {
        val manager = context.getSystemService(NotificationManager::class.java)
        val notification = NotificationCompat.Builder(context, CHANNEL_NUTRITION)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(context.getString(R.string.notif_nutrition_title))
            .setContentText(context.getString(R.string.notif_nutrition_msg))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()
        manager.notify(1001, notification)
    }
}