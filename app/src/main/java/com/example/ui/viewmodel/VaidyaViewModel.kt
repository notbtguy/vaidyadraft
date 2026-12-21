package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AudioPlaybackState
import com.example.audio.MarathiAudioManager
import com.example.data.curriculum.VaidyaCurriculum
import com.example.data.local.LessonProgressEntity
import com.example.data.local.PhraseReviewEntity
import com.example.data.local.UserStatsEntity
import com.example.data.local.VaidyaDatabase
import com.example.data.model.ClinicalPhrase
import com.example.data.model.Lesson
import com.example.data.model.LessonStep
import com.example.data.model.PhraseCategory
import com.example.data.repository.VaidyaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppTab {
    LEARN,
    HOSPITAL,
    REVIEW,
    PROFILE,
}

data class LessonSessionState(
    val lesson: Lesson,
    val steps: List<LessonStep>,
    val currentIndex: Int = 0,
    val heartsRemaining: Int = 5,
    val totalChecks: Int = 0,
    val correctChecks: Int = 0,
    val missedPhraseIds: Set<String> = emptySet(),
    val showFeedbackBanner: Boolean = false,
    val feedbackCorrect: Boolean = false,
    val feedbackMessage: String = "",
    val selectedOptionId: String? = null,
    val selectedWordTokens: List<Int> = emptyList(),
) {
    val currentStep: LessonStep get() = steps[currentIndex.coerceIn(0, steps.lastIndex)]
    val progress: Float
        get() = if (steps.size <= 1) 1f else currentIndex.toFloat() / (steps.size - 1).toFloat()
}

class VaidyaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = VaidyaRepository(VaidyaDatabase.getInstance(application).vaidyaDao())
    private val audioManager = MarathiAudioManager(application)

    val userStats: StateFlow<UserStatsEntity> = repository.userStatsFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserStatsEntity(),
    )

    val lessonProgress: StateFlow<Map<String, LessonProgressEntity>> =
        repository.lessonProgressFlow.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyMap(),
        )

    val phraseReviews: StateFlow<Map<String, PhraseReviewEntity>> =
        repository.phraseReviewsFlow.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyMap(),
        )

    val audioState: StateFlow<AudioPlaybackState> = audioManager.state

    private val _selectedTab = MutableStateFlow(AppTab.LEARN)
    val selectedTab: StateFlow<AppTab> = _selectedTab.asStateFlow()

    private val _activeLesson = MutableStateFlow<LessonSessionState?>(null)
    val activeLesson: StateFlow<LessonSessionState?> = _activeLesson.asStateFlow()

    // Hospital Quick Mode filters
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow<PhraseCategory?>(null)
    val selectedCategory: StateFlow<PhraseCategory?> = _selectedCategory.asStateFlow()

    private val _onlySavedFilter = MutableStateFlow(false)
    val onlySavedFilter: StateFlow<Boolean> = _onlySavedFilter.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureInitialized()
        }
    }

    fun selectTab(tab: AppTab) {
        audioManager.stop()
        _selectedTab.value = tab
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategory(category: PhraseCategory?) {
        _onlySavedFilter.value = false
        _selectedCategory.value = category
    }

    fun selectSavedOnly() {
        _selectedCategory.value = null
        _onlySavedFilter.value = true
    }

    fun speak(phraseId: String, marathiText: String, slow: Boolean = false) {
        audioManager.speak(phraseId, marathiText, slow)
    }

    fun toggleBookmark(phraseId: String) {
        viewModelScope.launch {
            repository.toggleBookmark(phraseId)
        }
    }

    fun toggleTransliteration(enabled: Boolean) {
        viewModelScope.launch {
            repository.toggleTransliteration(enabled)
        }
    }

    fun toggleDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            repository.toggleDarkMode(enabled)
        }
    }

    fun updateDailyGoal(goalXp: Int) {
        viewModelScope.launch {
            repository.updateDailyGoal(goalXp)
        }
    }

    fun updateProfile(name: String, postingUnit: String) {
        viewModelScope.launch {
            repository.updateProfile(name, postingUnit)
        }
    }

    fun completeOnboarding(name: String, proficiency: String, collegeYear: String) {
        viewModelScope.launch {
            repository.completeOnboarding(name, proficiency, collegeYear)
        }
    }

    fun reopenOnboarding() {
        viewModelScope.launch {
            repository.reopenOnboarding()
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
        }
    }

    fun recordFlashcardReview(phraseId: String, knewIt: Boolean) {
        viewModelScope.launch {
            repository.recordPhraseAttempt(phraseId, knewIt)
            if (knewIt) {
                repository.addReviewXp(5)
            }
        }
    }

    fun currentEpochDay(): Long = repository.currentEpochDay()

    fun startLesson(lesson: Lesson) {
        audioManager.stop()
        val phrases = VaidyaCurriculum.getPhrasesForLesson(lesson)
        if (phrases.isEmpty()) return

        val steps = mutableListOf<LessonStep>()
        // 1. Clinical context
        steps += LessonStep.ContextIntro(lesson)
        // 2. Learn 3-5 phrases
        phrases.forEachIndexed { idx, phrase ->
            steps += LessonStep.LearnPhrase(phrase, idx + 1, phrases.size)
        }
        // 3. Listen & recognise
        val listenTarget = phrases.first()
        steps += LessonStep.ListenMatch(
            phrase = listenTarget,
            options = VaidyaCurriculum.buildListenOptions(listenTarget),
        )
        // 4. Build or recall (arrange word tokens)
        val buildTarget = if (phrases.size >= 2) phrases[1] else phrases.first()
        steps += LessonStep.BuildPhrase(
            phrase = buildTarget,
            shuffledTokens = VaidyaCurriculum.buildWordBank(buildTarget),
        )
        // 5. Scripted patient dialogue turn
        steps += LessonStep.ContextDialogue(lesson.dialogue)
        // 6. Placeholder summary (populated dynamically on finish)
        steps += LessonStep.SummaryReward(
            lesson = lesson,
            earnedXp = lesson.xpReward,
            accuracyPercent = 100,
            missedCount = 0,
            streakDays = userStats.value.streakDays,
        )

        _activeLesson.value = LessonSessionState(
            lesson = lesson,
            steps = steps,
            heartsRemaining = 5,
        )
    }

    fun closeLesson() {
        audioManager.stop()
        _activeLesson.value = null
    }

    fun selectListenOption(optionId: String) {
        val session = _activeLesson.value ?: return
        if (session.showFeedbackBanner) return
        _activeLesson.value = session.copy(selectedOptionId = optionId)
    }

    fun toggleWordToken(tokenIndex: Int) {
        val session = _activeLesson.value ?: return
        if (session.showFeedbackBanner) return
        val current = session.selectedWordTokens.toMutableList()
        if (current.contains(tokenIndex)) {
            current.remove(tokenIndex)
        } else {
            current.add(tokenIndex)
        }
        _activeLesson.value = session.copy(selectedWordTokens = current)
    }

    fun checkListenAnswer() {
        val session = _activeLesson.value ?: return
        val step = session.currentStep as? LessonStep.ListenMatch ?: return
        val picked = session.selectedOptionId ?: return
        val isCorrect = picked == step.phrase.id

        _activeLesson.value = session.copy(
            totalChecks = session.totalChecks + 1,
            correctChecks = session.correctChecks + if (isCorrect) 1 else 0,
            heartsRemaining = (session.heartsRemaining - if (isCorrect) 0 else 1).coerceAtLeast(1),
            missedPhraseIds = if (isCorrect) session.missedPhraseIds else session.missedPhraseIds + step.phrase.id,
            showFeedbackBanner = true,
            feedbackCorrect = isCorrect,
            feedbackMessage = if (isCorrect) {
                "\"${step.phrase.marathi}\" means \"${step.phrase.english}\"."
            } else {
                "Correct answer: \"${step.phrase.english}\" — ${step.phrase.transliteration}"
            },
        )
    }

    fun checkBuildAnswer() {
        val session = _activeLesson.value ?: return
        val step = session.currentStep as? LessonStep.BuildPhrase ?: return
        val expected = VaidyaCurriculum.targetTokens(step.phrase)
        val built = session.selectedWordTokens.mapNotNull { step.shuffledTokens.getOrNull(it) }
        val isCorrect = built == expected

        _activeLesson.value = session.copy(
            totalChecks = session.totalChecks + 1,
            correctChecks = session.correctChecks + if (isCorrect) 1 else 0,
            heartsRemaining = (session.heartsRemaining - if (isCorrect) 0 else 1).coerceAtLeast(1),
            missedPhraseIds = if (isCorrect) session.missedPhraseIds else session.missedPhraseIds + step.phrase.id,
            showFeedbackBanner = true,
            feedbackCorrect = isCorrect,
            feedbackMessage = if (isCorrect) {
                "Natural spoken Marathi! \"${step.phrase.transliteration}\""
            } else {
                "Expected: ${step.phrase.marathi} (${step.phrase.transliteration})"
            },
        )
    }

    fun checkDialogueAnswer() {
        val session = _activeLesson.value ?: return
        val step = session.currentStep as? LessonStep.ContextDialogue ?: return
        val picked = session.selectedOptionId ?: return
        val option = step.dialogue.options.firstOrNull { it.phraseId == picked } ?: return
        val isCorrect = option.isBest

        _activeLesson.value = session.copy(
            totalChecks = session.totalChecks + 1,
            correctChecks = session.correctChecks + if (isCorrect) 1 else 0,
            heartsRemaining = (session.heartsRemaining - if (isCorrect) 0 else 1).coerceAtLeast(1),
            missedPhraseIds = if (isCorrect) session.missedPhraseIds else session.missedPhraseIds + option.phraseId,
            showFeedbackBanner = true,
            feedbackCorrect = isCorrect,
            feedbackMessage = option.feedback,
        )
    }

    fun advanceLessonStep() {
        audioManager.stop()
        val session = _activeLesson.value ?: return
        val nextIndex = session.currentIndex + 1

        if (nextIndex >= session.steps.size) {
            closeLesson()
            return
        }

        val nextStep = session.steps[nextIndex]
        if (nextStep is LessonStep.SummaryReward) {
            val accuracy = if (session.totalChecks == 0) {
                100
            } else {
                ((session.correctChecks.toFloat() / session.totalChecks.toFloat()) * 100f).toInt()
            }
            val bonusXp = if (accuracy == 100) 10 else 0
            val totalEarned = session.lesson.xpReward + bonusXp

            viewModelScope.launch {
                val updatedStats = repository.completeLesson(
                    lessonId = session.lesson.id,
                    earnedXp = totalEarned,
                    accuracyPercent = accuracy,
                    practicedPhraseIds = session.lesson.phraseIds,
                    missedPhraseIds = session.missedPhraseIds,
                )
                val updatedSteps = session.steps.toMutableList()
                updatedSteps[nextIndex] = LessonStep.SummaryReward(
                    lesson = session.lesson,
                    earnedXp = totalEarned,
                    accuracyPercent = accuracy,
                    missedCount = session.missedPhraseIds.size,
                    streakDays = updatedStats.streakDays,
                )
                _activeLesson.value = session.copy(
                    steps = updatedSteps,
                    currentIndex = nextIndex,
                    showFeedbackBanner = false,
                    selectedOptionId = null,
                    selectedWordTokens = emptyList(),
                )
            }
        } else {
            _activeLesson.value = session.copy(
                currentIndex = nextIndex,
                showFeedbackBanner = false,
                selectedOptionId = null,
                selectedWordTokens = emptyList(),
            )
            // Auto-speak audio when landing on a Listen & Match or Learn phrase card
            if (nextStep is LessonStep.ListenMatch) {
                audioManager.speak(nextStep.phrase.id, nextStep.phrase.marathi, slow = false)
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioManager.release()
    }
}
