package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_stats")
data class UserStatsEntity(
    @PrimaryKey val id: Int = 1,
    val xp: Int = 0,
    val todayXp: Int = 0,
    val dailyGoalXp: Int = 50,
    val streakDays: Int = 1,
    val lastStudyEpochDay: Long = 0L,
    val hearts: Int = 5,
    val showTransliteration: Boolean = true,
    val isDarkMode: Boolean = false,
    val learnerName: String = "Intern",
    val postingUnit: String = "Medicine OPD",
    val onboardingCompleted: Boolean = false,
    val marathiProficiency: String = "Beginner",
    val collegeYear: String = "Intern",
)

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val completed: Boolean = false,
    val bestAccuracy: Int = 0,
    val timesCompleted: Int = 0,
    val lastCompletedAt: Long = 0L,
)

@Entity(tableName = "phrase_review")
data class PhraseReviewEntity(
    @PrimaryKey val phraseId: String,
    val bookmarked: Boolean = false,
    val intervalDays: Int = 1,
    val nextReviewEpochDay: Long = 0L,
    val easeLevel: Int = 0, // 0=new/same session, 1=1d, 2=3d, 3=7d, 4=14d
    val correctCount: Int = 0,
    val missCount: Int = 0,
)
