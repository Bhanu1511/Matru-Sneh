package com.matrusneh.app.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserProfile::class,
        KickEvent::class,
        NutritionLog::class,
        Checkup::class,
        DangerSignLog::class,
        WeightLog::class,
        BpLog::class,
        WaterLog::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userProfileDao(): UserProfileDao
    abstract fun kickEventDao(): KickEventDao
    abstract fun nutritionDao(): NutritionDao
    abstract fun checkupDao(): CheckupDao
    abstract fun dangerSignDao(): DangerSignDao
    abstract fun weightDao(): WeightDao
    abstract fun bpDao(): BpDao
    abstract fun waterDao(): WaterDao
}