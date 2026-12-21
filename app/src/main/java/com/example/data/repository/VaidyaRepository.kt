package com.example.data.repository

import com.example.data.local.LessonProgressEntity
import com.example.data.local.PhraseReviewEntity
import com.example.data.local.UserStatsEntity
import com.example.data.local.VaidyaDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.concurrent.TimeUnit

class VaidyaRepository(private val dao: VaidyaDao) {

    val userStatsFlow: Flow<UserStatsEntity> = dao.observeUserStats().map { it ?: UserStatsEntity() }
    val lessonProgressFlow: Flow<Map<String, LessonProgressEntity>> =
        dao.observeLessonProgress().map { list -> list.associateBy { it.lessonId } }
    val phraseReviewsFlow: Flow<Map<String, PhraseReviewEntity>> =
        dao.observePhraseReviews().map { list -> list.associateBy { it.phraseId } }

    fun currentEpochDay(): Long = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())

    suspend fun ensureInitialized() {
        if (dao.getUserStatsOnce() == null) {
            dao.upsertUserStats(
                UserStatsEntity(
                    id = 1,
                    xp = 0,
                    todayXp = 0,
                    dailyGoalXp = 50,
                    streakDays = 1,
                    lastStudyEpochDay = currentEpochDay(),
                    hearts = 5,
                    showTransliteration = true,
                    isDarkMode = false,
                    onboardingCompleted = false,
                    marathiProficiency = "Beginner",
                    collegeYear = "Intern",
                ),
            )
        }
    }

    suspend fun completeOnboarding(
        name: String,
        proficiency: String,
        collegeYear: String,
    ) {
        val current = dao.getUserStatsOnce() ?: UserStatsEntity()
        val defaultPosting = when (collegeYear) {
            "1st–2nd Year" -> "Pre-Clinical Wards"
            "3rd Year MBBS" -> "Medicine Clinics"
            "Final Year MBBS" -> "OPD & Bedside"
            "Junior Resident" -> "Emergency & Ward"
            else -> "Medicine OPD"
        }
        val showTranslit = proficiency != "Conversational"
        dao.upsertUserStats(
            current.copy(
                learnerName = name.trim().ifBlank { "Doctor" },
                marathiProficiency = proficiency,
                collegeYear = collegeYear,
                postingUnit = defaultPosting,
                showTransliteration = showTranslit,
                onboardingCompleted = true,
                lastStudyEpochDay = currentEpochDay(),
            ),
        )
    }

    suspend fun reopenOnboarding() {
        val current = dao.getUserStatsOnce() ?: UserStatsEntity()
        dao.upsertUserStats(current.copy(onboardingCompleted = false))
    }

    suspend fun toggleTransliteration(enabled: Boolean) {
        val current = dao.getUserStatsOnce() ?: UserStatsEntity()
        dao.upsertUserStats(current.copy(showTransliteration = enabled))
    }

    suspend fun toggleDarkMode(enabled: Boolean) {
        val current = dao.getUserStatsOnce() ?: UserStatsEntity()
        dao.upsertUserStats(current.copy(isDarkMode = enabled))
    }

    suspend fun updateDailyGoal(goalXp: Int) {
        val current = dao.getUserStatsOnce() ?: UserStatsEntity()
        dao.upsertUserStats(current.copy(dailyGoalXp = goalXp))
    }

    suspend fun updateProfile(name: String, postingUnit: String) {
        val current = dao.getUserStatsOnce() ?: UserStatsEntity()
        dao.upsertUserStats(
            current.copy(
                learnerName = name.ifBlank { "Doctor" },
                postingUnit = postingUnit.ifBlank { "Medicine OPD" },
            ),
        )
    }

    suspend fun refillHearts() {
        val current = dao.getUserStatsOnce() ?: UserStatsEntity()
        dao.upsertUserStats(current.copy(hearts = 5))
    }

    suspend fun toggleBookmark(phraseId: String) {
        val existing = dao.getPhraseReviewOnce(phraseId)
        val updated = existing?.copy(bookmarked = !existing.bookmarked)
            ?: PhraseReviewEntity(
                phraseId = phraseId,
                bookmarked = true,
                intervalDays = 1,
                nextReviewEpochDay = currentEpochDay(),
            )
        dao.upsertPhraseReview(updated)
    }

    suspend fun recordPhraseAttempt(phraseId: String, correct: Boolean) {
        val today = currentEpochDay()
        val existing = dao.getPhraseReviewOnce(phraseId) ?: PhraseReviewEntity(phraseId = phraseId)
        val newEase = if (correct) (existing.easeLevel + 1).coerceAtMost(4) else 0
        val newInterval = when (newEase) {
            0 -> 0
            1 -> 1
            2 -> 3
            3 -> 7
            else -> 14
        }
        dao.upsertPhraseReview(
            existing.copy(
                easeLevel = newEase,
                intervalDays = newInterval,
                nextReviewEpochDay = today + newInterval,
                correctCount = existing.correctCount + if (correct) 1 else 0,
                missCount = existing.missCount + if (correct) 0 else 1,
            ),
        )
    }

    suspend fun completeLesson(
        lessonId: String,
        earnedXp: Int,
        accuracyPercent: Int,
        practicedPhraseIds: List<String>,
        missedPhraseIds: Set<String>,
    ): UserStatsEntity {
        val today = currentEpochDay()
        val currentStats = dao.getUserStatsOnce() ?: UserStatsEntity()

        val newStreak = when {
            currentStats.lastStudyEpochDay == today -> currentStats.streakDays.coerceAtLeast(1)
            currentStats.lastStudyEpochDay == today - 1 -> currentStats.streakDays + 1
            currentStats.lastStudyEpochDay == 0L -> 1
            else -> 1
        }
        val newTodayXp = if (currentStats.lastStudyEpochDay == today) {
            currentStats.todayXp + earnedXp
        } else {
            earnedXp
        }

        val updatedStats = currentStats.copy(
            xp = currentStats.xp + earnedXp,
            todayXp = newTodayXp,
            streakDays = newStreak,
            lastStudyEpochDay = today,
            hearts = 5,
        )
        dao.upsertUserStats(updatedStats)

        val prev = dao.getLessonProgressOnce(lessonId)
        dao.upsertLessonProgress(
            LessonProgressEntity(
                lessonId = lessonId,
                completed = true,
                bestAccuracy = maxOf(prev?.bestAccuracy ?: 0, accuracyPercent),
                timesCompleted = (prev?.timesCompleted ?: 0) + 1,
                lastCompletedAt = System.currentTimeMillis(),
            ),
        )

        practicedPhraseIds.forEach { pid ->
            recordPhraseAttempt(pid, correct = pid !in missedPhraseIds)
        }
        return updatedStats
    }

    suspend fun addReviewXp(xp: Int) {
        val today = currentEpochDay()
        val current = dao.getUserStatsOnce() ?: UserStatsEntity()
        val newTodayXp = if (current.lastStudyEpochDay == today) current.todayXp + xp else xp
        val newStreak = if (current.lastStudyEpochDay == today - 1) current.streakDays + 1 else current.streakDays.coerceAtLeast(1)
        dao.upsertUserStats(
            current.copy(
                xp = current.xp + xp,
                todayXp = newTodayXp,
                streakDays = newStreak,
                lastStudyEpochDay = today,
            ),
        )
    }

    suspend fun resetAllProgress() {
        dao.clearLessonProgress()
        dao.clearPhraseReviews()
        val current = dao.getUserStatsOnce() ?: UserStatsEntity()
        dao.upsertUserStats(
            current.copy(
                xp = 0,
                todayXp = 0,
                streakDays = 1,
                hearts = 5,
                lastStudyEpochDay = currentEpochDay(),
            ),
        )
    }
}
