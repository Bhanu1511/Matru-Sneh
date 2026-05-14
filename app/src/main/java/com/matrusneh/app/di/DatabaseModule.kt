package com.matrusneh.app.di

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.matrusneh.app.data.database.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                "CREATE TABLE IF NOT EXISTS `weight_logs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `weightKg` REAL NOT NULL, `loggedAt` INTEGER NOT NULL, `note` TEXT NOT NULL)"
            )
            db.execSQL(
                "CREATE TABLE IF NOT EXISTS `bp_logs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `systolic` INTEGER NOT NULL, `diastolic` INTEGER NOT NULL, `loggedAt` INTEGER NOT NULL, `note` TEXT NOT NULL)"
            )
        }
    }

    private val MIGRATION_2_3 = object : Migration(2, 3) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                "CREATE TABLE IF NOT EXISTS `water_logs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `glasses` INTEGER NOT NULL, `date` TEXT NOT NULL, `loggedAt` INTEGER NOT NULL)"
            )
        }
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "matrusneh_db"
        )
            .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
            .build()
    }

    @Provides @Singleton
    fun provideUserProfileDao(db: AppDatabase): UserProfileDao = db.userProfileDao()

    @Provides @Singleton
    fun provideKickEventDao(db: AppDatabase): KickEventDao = db.kickEventDao()

    @Provides @Singleton
    fun provideNutritionDao(db: AppDatabase): NutritionDao = db.nutritionDao()

    @Provides @Singleton
    fun provideCheckupDao(db: AppDatabase): CheckupDao = db.checkupDao()

    @Provides @Singleton
    fun provideDangerSignDao(db: AppDatabase): DangerSignDao = db.dangerSignDao()

    @Provides @Singleton
    fun provideWeightDao(db: AppDatabase): WeightDao = db.weightDao()

    @Provides @Singleton
    fun provideBpDao(db: AppDatabase): BpDao = db.bpDao()

    @Provides @Singleton
    fun provideWaterDao(db: AppDatabase): WaterDao = db.waterDao()
}