package com.example.data.model

enum class PhraseCategory(val label: String) {
    GREETINGS("Greetings"),
    CONSULTATION("Consultation"),
    HISTORY("History"),
    PAIN("Pain & Fever"),
    SYSTEMS("Systems"),
    EXAM("Examination"),
    COUNSELLING("Tests & Meds"),
    ESCALATION("Safety & Help"),
}

data class PatientReply(
    val marathi: String,
    val transliteration: String,
    val english: String,
)

/**
 * Reusable clinical phrase matching Vaidya Curriculum §4.
 */
data class ClinicalPhrase(
    val id: String,
    val stageId: Int,
    val category: PhraseCategory,
    val clinicalIntent: String,
    val marathi: String,
    val transliteration: String,
    val english: String,
    val patientReplies: List<PatientReply>,
    val usageNote: String,
    val wordBankDistractors: List<String> = emptyList(),
)

data class DialogueOption(
    val phraseId: String,
    val marathi: String,
    val transliteration: String,
    val english: String,
    val isBest: Boolean,
    val feedback: String,
)

data class DialogueTurn(
    val patientLineMarathi: String,
    val patientLineTranslit: String,
    val patientLineEnglish: String,
    val prompt: String,
    val options: List<DialogueOption>,
)

data class Lesson(
    val id: String,
    val lessonNumber: Int,
    val stageId: Int,
    val title: String,
    val subtitle: String,
    val iconKey: String,
    val clinicalContext: String,
    val phraseIds: List<String>,
    val dialogue: DialogueTurn,
    val xpReward: Int = 25,
    val estimatedMinutes: Int = 4,
    val isMvpCore: Boolean = true,
)

data class CurriculumStage(
    val id: Int,
    val numberLabel: String,
    val title: String,
    val subtitle: String,
    val accentHex: String,
    val lessons: List<Lesson>,
)

sealed interface LessonStep {
    data class ContextIntro(val lesson: Lesson) : LessonStep
    data class LearnPhrase(val phrase: ClinicalPhrase, val index: Int, val total: Int) : LessonStep
    data class MeaningMatch(
        val phrase: ClinicalPhrase,
        val options: List<ClinicalPhrase>,
    ) : LessonStep
    data class BuildPhrase(
        val phrase: ClinicalPhrase,
        val shuffledTokens: List<String>,
    ) : LessonStep
    data class ContextDialogue(
        val dialogue: DialogueTurn,
    ) : LessonStep
    data class SummaryReward(
        val lesson: Lesson,
        val earnedXp: Int,
        val accuracyPercent: Int,
        val missedCount: Int,
        val streakDays: Int,
    ) : LessonStep
}
