package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        UserStatsEntity::class,
        LessonProgressEntity::class,
        PhraseReviewEntity::class,
    ],
    version = 2,
    exportSchema = false,
)
abstract class VaidyaDatabase : RoomDatabase() {
    abstract fun vaidyaDao(): VaidyaDao

    companion object {
        @Volatile
        private var INSTANCE: VaidyaDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE user_stats ADD COLUMN onboardingCompleted INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE user_stats ADD COLUMN marathiProficiency TEXT NOT NULL DEFAULT 'Beginner'")
                db.execSQL("ALTER TABLE user_stats ADD COLUMN collegeYear TEXT NOT NULL DEFAULT 'Intern'")
            }
        }

        fun getInstance(context: Context): VaidyaDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    VaidyaDatabase::class.java,
                    "vaidya_offline.db",
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
