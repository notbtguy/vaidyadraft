package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.AudioPlaybackState
import com.example.data.local.PhraseReviewEntity
import com.example.data.model.ClinicalPhrase
import com.example.data.model.LessonStep
import com.example.ui.components.AudioWaveBars
import com.example.ui.components.ChunkyButton
import com.example.ui.components.ChunkyCard
import com.example.ui.components.ConfettiOverlay
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.MascotMood
import com.example.ui.components.VaidyaBadge
import com.example.ui.components.VaidyaMascot
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.VaidyaTheme
import com.example.ui.viewmodel.LessonSessionState

@Composable
fun LessonPlayerScreen(
    session: LessonSessionState,
    showTransliteration: Boolean,
    audioState: AudioPlaybackState,
    phraseReviews: Map<String, PhraseReviewEntity>,
    onClose: () -> Unit,
    onPlayAudio: (phraseId: String, marathi: String, slow: Boolean) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onSelectListenOption: (String) -> Unit,
    onToggleWordToken: (Int) -> Unit,
    onCheckListen: () -> Unit,
    onCheckBuild: () -> Unit,
    onCheckDialogue: () -> Unit,
    onContinue: () -> Unit,
) {
    BackHandler { onClose() }

    val step = session.currentStep
    val isSummary = step is LessonStep.SummaryReward

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.safeDrawing),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter),
        ) {
            // Top bar with close button, glossy progress bar, and hearts
            if (!isSummary) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.testTag("lesson_close_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Close lesson",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    GlossyProgressBar(
                        progress = session.progress,
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 8.dp),
                        height = 15.dp,
                    )
                    Row(
                        modifier = Modifier.padding(end = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = "Hearts remaining",
                            tint = VaidyaTheme.colors.coral,
                            modifier = Modifier.size(20.dp),
                        )
                        Text(
                            text = "${session.heartsRemaining}",
                            style = MaterialTheme.typography.titleSmall,
                            color = VaidyaTheme.colors.coral,
                            fontWeight = FontWeight.ExtraBold,
                        )
                    }
                }
            }

            // Animated Step Body
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
            ) {
                AnimatedContent(
                    targetState = session.currentIndex,
                    transitionSpec = {
                        (slideInHorizontally(spring(stiffness = Spring.StiffnessMediumLow)) { it / 2 } + fadeIn()) togetherWith
                            (slideOutHorizontally { -it / 2 } + fadeOut())
                    },
                    label = "lesson_step_anim",
                ) { index ->
                    val current = session.steps[index]
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 12.dp),
                    ) {
                        when (current) {
                            is LessonStep.ContextIntro -> ContextIntroStep(current)
                            is LessonStep.LearnPhrase -> LearnPhraseStep(
                                step = current,
                                showTransliteration = showTransliteration,
                                audioState = audioState,
                                isBookmarked = phraseReviews[current.phrase.id]?.bookmarked == true,
                                onPlayAudio = onPlayAudio,
                                onToggleBookmark = onToggleBookmark,
                            )
                            is LessonStep.ListenMatch -> ListenMatchStep(
                                step = current,
                                selectedId = session.selectedOptionId,
                                showFeedback = session.showFeedbackBanner,
                                audioState = audioState,
                                onPlayAudio = onPlayAudio,
                                onSelect = onSelectListenOption,
                            )
                            is LessonStep.BuildPhrase -> BuildPhraseStep(
                                step = current,
                                selectedIndices = session.selectedWordTokens,
                                showFeedback = session.showFeedbackBanner,
                                onToggleToken = onToggleWordToken,
                            )
                            is LessonStep.ContextDialogue -> DialogueStep(
                                step = current,
                                selectedId = session.selectedOptionId,
                                showTransliteration = showTransliteration,
                                showFeedback = session.showFeedbackBanner,
                                audioState = audioState,
                                onPlayAudio = onPlayAudio,
                                onSelect = onSelectListenOption,
                            )
                            is LessonStep.SummaryReward -> SummaryRewardStep(current)
                        }
                        Spacer(Modifier.height(110.dp))
                    }
                }
            }
        }

        // Bottom Sticky CTA / Feedback Sheet
        AnimatedVisibility(
            visible = session.showFeedbackBanner,
            enter = slideInVertically(spring(dampingRatio = Spring.DampingRatioMediumBouncy)) { it },
            exit = slideOutVertically { it },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .widthIn(max = 640.dp),
        ) {
            val isOk = session.feedbackCorrect
            val bg = if (isOk) VaidyaTheme.colors.successTint else VaidyaTheme.colors.coralTint
            val fg = if (isOk) MaterialTheme.colorScheme.primary else VaidyaTheme.colors.coral
            val lip = if (isOk) VaidyaTheme.colors.primaryLip else VaidyaTheme.colors.coralLip

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                    .background(bg)
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (isOk) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                        contentDescription = null,
                        tint = fg,
                        modifier = Modifier.size(28.dp),
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = if (isOk) "Nice! Natural Marathi" else "Good try — let's review it",
                        style = MaterialTheme.typography.titleLarge,
                        color = fg,
                        fontWeight = FontWeight.ExtraBold,
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    text = session.feedbackMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.height(16.dp))
                ChunkyButton(
                    text = "CONTINUE",
                    onClick = onContinue,
                    containerColor = fg,
                    lipColor = lip,
                    testTag = "lesson_feedback_continue",
                )
            }
        }

        if (!session.showFeedbackBanner) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
                    .background(MaterialTheme.colorScheme.background.copy(alpha = 0.96f))
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
            ) {
                when (step) {
                    is LessonStep.ContextIntro -> ChunkyButton(
                        text = "START LESSON",
                        onClick = onContinue,
                        testTag = "lesson_start_button",
                    )
                    is LessonStep.LearnPhrase -> ChunkyButton(
                        text = "GOT IT",
                        onClick = onContinue,
                        testTag = "lesson_got_it_button",
                    )
                    is LessonStep.ListenMatch -> ChunkyButton(
                        text = "CHECK",
                        enabled = session.selectedOptionId != null,
                        onClick = onCheckListen,
                        testTag = "lesson_check_listen",
                    )
                    is LessonStep.BuildPhrase -> ChunkyButton(
                        text = "CHECK",
                        enabled = session.selectedWordTokens.isNotEmpty(),
                        onClick = onCheckBuild,
                        testTag = "lesson_check_build",
                    )
                    is LessonStep.ContextDialogue -> ChunkyButton(
                        text = "CHECK RESPONSE",
                        enabled = session.selectedOptionId != null,
                        onClick = onCheckDialogue,
                        testTag = "lesson_check_dialogue",
                    )
                    is LessonStep.SummaryReward -> ChunkyButton(
                        text = "BACK TO PATH",
                        onClick = onClose,
                        containerColor = VaidyaTheme.colors.gold,
                        lipColor = VaidyaTheme.colors.goldLip,
                        contentColor = Color(0xFF332100),
                        testTag = "lesson_finish_button",
                    )
                }
            }
        }

        if (isSummary) {
            ConfettiOverlay(triggerKey = session.lesson.id)
        }
    }
}

@Composable
private fun ContextIntroStep(step: LessonStep.ContextIntro) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(22.dp))
        VaidyaBadge(
            text = "CLINICAL SCENARIO • ${step.lesson.estimatedMinutes} MIN",
            backgroundColor = VaidyaTheme.colors.skyTint,
            contentColor = VaidyaTheme.colors.skyLip,
        )
        Spacer(Modifier.height(16.dp))
        VaidyaMascot(mood = MascotMood.ENCOURAGING, size = 132.dp, showHalo = true)
        Spacer(Modifier.height(18.dp))
        Text(
            text = step.lesson.title,
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(16.dp))
        ChunkyCard(
            cornerRadius = 24.dp,
            lipDepth = 4.dp,
        ) {
            Text(
                text = "Imagine this moment:",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.ExtraBold,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = step.lesson.clinicalContext,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text = "You'll learn ${step.lesson.phraseIds.size} practical phrases, listen, build one yourself, and practice with a patient.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun LearnPhraseStep(
    step: LessonStep.LearnPhrase,
    showTransliteration: Boolean,
    audioState: AudioPlaybackState,
    isBookmarked: Boolean,
    onPlayAudio: (String, String, Boolean) -> Unit,
    onToggleBookmark: (String) -> Unit,
) {
    val phrase = step.phrase
    val isPlayingNormal = audioState.isPlaying && audioState.activePhraseId == phrase.id && !audioState.isSlow
    val isPlayingSlow = audioState.isPlaying && audioState.activePhraseId == phrase.id && audioState.isSlow

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            VaidyaBadge(
                text = "NEW PHRASE ${step.index}/${step.total}",
                backgroundColor = VaidyaTheme.colors.successTint,
                contentColor = MaterialTheme.colorScheme.primary,
            )
            IconButton(
                onClick = { onToggleBookmark(phrase.id) },
                modifier = Modifier.testTag("lesson_bookmark_phrase"),
            ) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                    contentDescription = "Save phrase",
                    tint = if (isBookmarked) VaidyaTheme.colors.gold else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        Spacer(Modifier.height(8.dp))
        Text(
            text = phrase.clinicalIntent,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Spacer(Modifier.height(14.dp))
        ChunkyCard(
            cornerRadius = 26.dp,
            lipDepth = 4.dp,
        ) {
            Text(
                text = phrase.marathi,
                fontFamily = DevanagariFontFamily,
                fontSize = 30.sp,
                lineHeight = 40.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            if (showTransliteration) {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = phrase.transliteration,
                    style = MaterialTheme.typography.titleMedium,
                    color = VaidyaTheme.colors.skyLip,
                    fontWeight = FontWeight.Bold,
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = phrase.english,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                AudioPillButton(
                    label = "Listen",
                    isPlaying = isPlayingNormal,
                    isSlow = false,
                    onClick = { onPlayAudio(phrase.id, phrase.marathi, false) },
                    modifier = Modifier.weight(1f),
                )
                AudioPillButton(
                    label = "Slow",
                    isPlaying = isPlayingSlow,
                    isSlow = true,
                    onClick = { onPlayAudio(phrase.id, phrase.marathi, true) },
                    modifier = Modifier.weight(1f),
                )
            }
        }

        if (phrase.patientReplies.isNotEmpty()) {
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Likely patient reply",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(8.dp))
            val reply = phrase.patientReplies.first()
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = VaidyaTheme.colors.violetTint,
                border = BorderStroke(1.dp, VaidyaTheme.colors.violet.copy(alpha = 0.25f)),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = reply.marathi,
                            fontFamily = DevanagariFontFamily,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        if (showTransliteration) {
                            Text(
                                text = reply.transliteration,
                                style = MaterialTheme.typography.bodySmall,
                                color = VaidyaTheme.colors.violet,
                            )
                        }
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = reply.english,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    IconButton(onClick = { onPlayAudio("${phrase.id}_reply", reply.marathi, false) }) {
                        Icon(
                            imageVector = Icons.Rounded.VolumeUp,
                            contentDescription = "Play patient reply",
                            tint = VaidyaTheme.colors.violet,
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(14.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(VaidyaTheme.colors.goldTint)
                .padding(14.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Icon(
                imageVector = Icons.Rounded.Lightbulb,
                contentDescription = null,
                tint = VaidyaTheme.colors.goldLip,
                modifier = Modifier.size(20.dp),
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = phrase.usageNote,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
private fun ListenMatchStep(
    step: LessonStep.ListenMatch,
    selectedId: String?,
    showFeedback: Boolean,
    audioState: AudioPlaybackState,
    onPlayAudio: (String, String, Boolean) -> Unit,
    onSelect: (String) -> Unit,
) {
    val phrase = step.phrase
    val isPlaying = audioState.isPlaying && audioState.activePhraseId == phrase.id

    Column(modifier = Modifier.fillMaxWidth()) {
        VaidyaBadge(
            text = "LISTEN & RECOGNISE",
            backgroundColor = VaidyaTheme.colors.skyTint,
            contentColor = VaidyaTheme.colors.skyLip,
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = "What is the doctor saying?",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            VaidyaMascot(mood = MascotMood.LISTENING, size = 76.dp)
            AudioPillButton(
                label = "Tap to hear",
                isPlaying = isPlaying && !audioState.isSlow,
                isSlow = false,
                onClick = { onPlayAudio(phrase.id, phrase.marathi, false) },
                modifier = Modifier.weight(1f),
            )
            Surface(
                modifier = Modifier
                    .size(54.dp)
                    .clickable { onPlayAudio(phrase.id, phrase.marathi, true) },
                shape = RoundedCornerShape(16.dp),
                color = VaidyaTheme.colors.skyTint,
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.SlowMotionVideo,
                        contentDescription = "Slow playback",
                        tint = VaidyaTheme.colors.skyLip,
                    )
                }
            }
        }

        if (!audioState.marathiVoiceAvailable) {
            Spacer(Modifier.height(10.dp))
            Text(
                text = "Read aloud cue: ${phrase.transliteration}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        Spacer(Modifier.height(22.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            step.options.forEach { option: ClinicalPhrase ->
                val isSelected = selectedId == option.id
                val border = when {
                    showFeedback && option.id == phrase.id -> MaterialTheme.colorScheme.primary
                    showFeedback && isSelected && option.id != phrase.id -> VaidyaTheme.colors.coral
                    isSelected -> VaidyaTheme.colors.sky
                    else -> VaidyaTheme.colors.cardBorder
                }
                val bg = when {
                    showFeedback && option.id == phrase.id -> VaidyaTheme.colors.successTint
                    showFeedback && isSelected && option.id != phrase.id -> VaidyaTheme.colors.coralTint
                    isSelected -> VaidyaTheme.colors.skyTint
                    else -> MaterialTheme.colorScheme.surface
                }
                ChunkyCard(
                    containerColor = bg,
                    borderColor = border,
                    lipColor = border,
                    lipDepth = 3.dp,
                    onClick = { onSelect(option.id) },
                ) {
                    Text(
                        text = option.english,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BuildPhraseStep(
    step: LessonStep.BuildPhrase,
    selectedIndices: List<Int>,
    showFeedback: Boolean,
    onToggleToken: (Int) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        VaidyaBadge(
            text = "BUILD THE PHRASE",
            backgroundColor = VaidyaTheme.colors.violetTint,
            contentColor = VaidyaTheme.colors.violet,
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = "Tap words to say this in Marathi:",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(Modifier.height(14.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            VaidyaMascot(mood = MascotMood.THINKING, size = 72.dp)
            Spacer(Modifier.width(10.dp))
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.5.dp, VaidyaTheme.colors.cardBorder),
                modifier = Modifier.weight(1f),
            ) {
                Text(
                    text = step.phrase.english,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(14.dp),
                )
            }
        }

        Spacer(Modifier.height(22.dp))
        // Assembled answer tray
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
            border = BorderStroke(1.5.dp, VaidyaTheme.colors.cardBorder),
        ) {
            FlowRow(
                modifier = Modifier.padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (selectedIndices.isEmpty()) {
                    Text(
                        text = "Your Marathi phrase appears here...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(6.dp),
                    )
                } else {
                    selectedIndices.forEach { tokenIdx ->
                        val word = step.shuffledTokens.getOrNull(tokenIdx).orEmpty()
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.5.dp, VaidyaTheme.colors.sky),
                            modifier = Modifier.clickable(enabled = !showFeedback) { onToggleToken(tokenIdx) },
                        ) {
                            Text(
                                text = word,
                                fontFamily = DevanagariFontFamily,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            )
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(22.dp))
        // Shuffled word bank
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            step.shuffledTokens.forEachIndexed { idx, word ->
                val isUsed = idx in selectedIndices
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isUsed) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.5.dp, VaidyaTheme.colors.cardBorder),
                    modifier = Modifier.clickable(enabled = !showFeedback) { onToggleToken(idx) },
                ) {
                    Text(
                        text = word,
                        fontFamily = DevanagariFontFamily,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isUsed) Color.Transparent else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 11.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun DialogueStep(
    step: LessonStep.ContextDialogue,
    selectedId: String?,
    showTransliteration: Boolean,
    showFeedback: Boolean,
    audioState: AudioPlaybackState,
    onPlayAudio: (String, String, Boolean) -> Unit,
    onSelect: (String) -> Unit,
) {
    val dialogue = step.dialogue
    Column(modifier = Modifier.fillMaxWidth()) {
        VaidyaBadge(
            text = "USE IT IN CONTEXT",
            backgroundColor = VaidyaTheme.colors.goldTint,
            contentColor = VaidyaTheme.colors.goldLip,
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = dialogue.prompt,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(Modifier.height(14.dp))

        // Patient bubble
        ChunkyCard(
            containerColor = VaidyaTheme.colors.violetTint,
            borderColor = VaidyaTheme.colors.violet.copy(alpha = 0.35f),
            lipColor = VaidyaTheme.colors.violet.copy(alpha = 0.35f),
            cornerRadius = 22.dp,
            lipDepth = 3.dp,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "PATIENT SAYS",
                        style = MaterialTheme.typography.labelSmall,
                        color = VaidyaTheme.colors.violet,
                        fontWeight = FontWeight.ExtraBold,
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = dialogue.patientLineMarathi,
                        fontFamily = DevanagariFontFamily,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    if (showTransliteration) {
                        Text(
                            text = dialogue.patientLineTranslit,
                            style = MaterialTheme.typography.bodySmall,
                            color = VaidyaTheme.colors.violet,
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "\"${dialogue.patientLineEnglish}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(onClick = { onPlayAudio("dlg_patient", dialogue.patientLineMarathi, false) }) {
                    if (audioState.isPlaying && audioState.activePhraseId == "dlg_patient") {
                        AudioWaveBars(isPlaying = true, color = VaidyaTheme.colors.violet)
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.VolumeUp,
                            contentDescription = "Play patient audio",
                            tint = VaidyaTheme.colors.violet,
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(18.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            dialogue.options.forEach { option ->
                val isSelected = selectedId == option.phraseId
                val border = when {
                    showFeedback && option.isBest -> MaterialTheme.colorScheme.primary
                    showFeedback && isSelected && !option.isBest -> VaidyaTheme.colors.coral
                    isSelected -> VaidyaTheme.colors.sky
                    else -> VaidyaTheme.colors.cardBorder
                }
                val bg = when {
                    showFeedback && option.isBest -> VaidyaTheme.colors.successTint
                    showFeedback && isSelected && !option.isBest -> VaidyaTheme.colors.coralTint
                    isSelected -> VaidyaTheme.colors.skyTint
                    else -> MaterialTheme.colorScheme.surface
                }
                ChunkyCard(
                    containerColor = bg,
                    borderColor = border,
                    lipColor = border,
                    lipDepth = 3.dp,
                    onClick = { onSelect(option.phraseId) },
                ) {
                    Text(
                        text = option.marathi,
                        fontFamily = DevanagariFontFamily,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    if (showTransliteration) {
                        Text(
                            text = option.transliteration,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = option.english,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun SummaryRewardStep(step: LessonStep.SummaryReward) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(34.dp))
        VaidyaMascot(mood = MascotMood.CELEBRATING, size = 156.dp, showHalo = true)
        Spacer(Modifier.height(16.dp))
        Text(
            text = "Shabbash, Doctor",
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = "You completed \"${step.lesson.title}\". Ready to try one line on your next round!",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(28.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            RewardStatBox(
                title = "TOTAL XP",
                value = "+${step.earnedXp}",
                icon = Icons.Rounded.Bolt,
                accent = VaidyaTheme.colors.gold,
                bg = VaidyaTheme.colors.goldTint,
                modifier = Modifier.weight(1f),
            )
            RewardStatBox(
                title = "ACCURACY",
                value = "${step.accuracyPercent}%",
                icon = Icons.Rounded.CheckCircle,
                accent = MaterialTheme.colorScheme.primary,
                bg = VaidyaTheme.colors.successTint,
                modifier = Modifier.weight(1f),
            )
            RewardStatBox(
                title = "STREAK",
                value = "${step.streakDays}d",
                icon = Icons.Rounded.LocalFireDepartment,
                accent = VaidyaTheme.colors.coral,
                bg = VaidyaTheme.colors.coralTint,
                modifier = Modifier.weight(1f),
            )
        }

        if (step.missedCount > 0) {
            Spacer(Modifier.height(16.dp))
            Text(
                text = "${step.missedCount} phrase(s) added to your Review queue for spaced repetition.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun RewardStatBox(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    bg: Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(accent)
            .padding(2.5.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.padding(vertical = 5.dp),
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(17.dp))
                .background(bg)
                .padding(vertical = 14.dp),
            contentAlignment = Alignment.Center,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(20.dp))
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineMedium,
                    color = accent,
                    fontWeight = FontWeight.ExtraBold,
                )
            }
        }
    }
}

@Composable
fun AudioPillButton(
    label: String,
    isPlaying: Boolean,
    isSlow: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bg = if (isSlow) VaidyaTheme.colors.skyTint else VaidyaTheme.colors.sky
    val lip = if (isSlow) VaidyaTheme.colors.sky.copy(alpha = 0.35f) else VaidyaTheme.colors.skyLip
    val fg = if (isSlow) VaidyaTheme.colors.skyLip else Color.White

    ChunkyButton(
        text = label,
        onClick = onClick,
        containerColor = bg,
        lipColor = lip,
        contentColor = fg,
        height = 48.dp,
        lipDepth = 3.dp,
        cornerRadius = 15.dp,
        modifier = modifier,
        leadingIcon = {
            if (isPlaying) {
                AudioWaveBars(isPlaying = true, color = fg)
            } else {
                Icon(
                    imageVector = if (isSlow) Icons.Rounded.SlowMotionVideo else Icons.Rounded.VolumeUp,
                    contentDescription = null,
                    tint = fg,
                    modifier = Modifier.size(20.dp),
                )
            }
        },
    )
}
