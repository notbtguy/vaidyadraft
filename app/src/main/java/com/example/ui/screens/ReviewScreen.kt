package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.AudioPlaybackState
import com.example.data.curriculum.VaidyaCurriculum
import com.example.data.local.PhraseReviewEntity
import com.example.ui.components.AppFooter
import com.example.ui.components.ChunkyButton
import com.example.ui.components.ChunkyCard
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.MascotMood
import com.example.ui.components.VaidyaBadge
import com.example.ui.components.VaidyaMascot
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.VaidyaTheme

@Composable
fun ReviewScreen(
    phraseReviews: Map<String, PhraseReviewEntity>,
    todayEpochDay: Long,
    showTransliteration: Boolean,
    audioState: AudioPlaybackState,
    onPlayAudio: (String, String, Boolean) -> Unit,
    onRecordReview: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    // Build spaced repetition deck: due phrases first, then bookmarked, then fallback starter practice
    val deck = remember(phraseReviews, todayEpochDay) {
        val dueIds = phraseReviews.values
            .filter { it.nextReviewEpochDay <= todayEpochDay }
            .sortedBy { it.easeLevel }
            .map { it.phraseId }
        val savedIds = phraseReviews.values
            .filter { it.bookmarked && it.phraseId !in dueIds }
            .map { it.phraseId }
        val combined = (dueIds + savedIds).mapNotNull { VaidyaCurriculum.getPhrase(it) }
        if (combined.isNotEmpty()) combined.take(10) else VaidyaCurriculum.allPhrases.take(6)
    }

    var cardIndex by remember { mutableIntStateOf(0) }
    var revealed by remember { mutableStateOf(false) }
    var sessionDone by remember { mutableStateOf(false) }
    var masteredCount by remember { mutableIntStateOf(0) }

    val safeIndex = cardIndex.coerceIn(0, (deck.size - 1).coerceAtLeast(0))
    val currentPhrase = deck.getOrNull(safeIndex)
    val reviewMeta = currentPhrase?.let { phraseReviews[it.id] }

    Column(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 600.dp)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text(
                    text = "Spaced Review",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.ExtraBold,
                )
                Text(
                    text = "1d → 3d → 7d → 14d clinical retention loop",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            VaidyaBadge(
                text = "${deck.size} CARDS",
                backgroundColor = VaidyaTheme.colors.goldTint,
                contentColor = VaidyaTheme.colors.goldLip,
            )
        }

        Spacer(Modifier.height(16.dp))

        if (sessionDone || currentPhrase == null) {
            Spacer(Modifier.height(28.dp))
            VaidyaMascot(mood = MascotMood.CELEBRATING, size = 140.dp, showHalo = true)
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Memory Locked In!",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "You recalled $masteredCount/${deck.size} phrases cleanly. Each card is scheduled at its optimal interval.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(24.dp))
            ChunkyButton(
                text = "PRACTICE ANOTHER SET",
                onClick = {
                    cardIndex = 0
                    masteredCount = 0
                    revealed = false
                    sessionDone = false
                },
                leadingIcon = {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(20.dp))
                },
                testTag = "review_restart_button",
            )
        } else {
            GlossyProgressBar(
                progress = (safeIndex.toFloat()) / deck.size.coerceAtLeast(1).toFloat(),
                height = 14.dp,
                fillColor = VaidyaTheme.colors.gold,
            )
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "Card ${safeIndex + 1} of ${deck.size}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                val intervalLabel = when (reviewMeta?.intervalDays ?: 0) {
                    0 -> "Due now"
                    1 -> "Next day"
                    3 -> "3-day interval"
                    7 -> "7-day interval"
                    else -> "14-day interval"
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = VaidyaTheme.colors.goldLip,
                        modifier = Modifier.size(14.dp),
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = intervalLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = VaidyaTheme.colors.goldLip,
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            AnimatedContent(
                targetState = Pair(currentPhrase.id, revealed),
                transitionSpec = {
                    (fadeIn() + scaleIn(spring(dampingRatio = Spring.DampingRatioMediumBouncy), initialScale = 0.94f)) togetherWith fadeOut()
                },
                label = "flashcard_flip",
            ) { (_, isRevealed) ->
                ChunkyCard(
                    cornerRadius = 28.dp,
                    lipDepth = 5.dp,
                    borderColor = if (isRevealed) MaterialTheme.colorScheme.primary else VaidyaTheme.colors.cardBorder,
                    lipColor = if (isRevealed) VaidyaTheme.colors.primaryLip else VaidyaTheme.colors.cardBorder,
                    onClick = { revealed = !revealed },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("review_flashcard"),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        VaidyaBadge(
                            text = currentPhrase.category.label.uppercase(),
                            backgroundColor = VaidyaTheme.colors.skyTint,
                            contentColor = VaidyaTheme.colors.skyLip,
                        )
                        Spacer(Modifier.height(20.dp))

                        if (!isRevealed) {
                            Text(
                                text = "HOW DO YOU SAY:",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.ExtraBold,
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = currentPhrase.english,
                                style = MaterialTheme.typography.displaySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = currentPhrase.clinicalIntent,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(Modifier.height(26.dp))
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                                    .padding(horizontal = 14.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Visibility,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "Tap card to reveal Marathi",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        } else {
                            Text(
                                text = currentPhrase.marathi,
                                fontFamily = DevanagariFontFamily,
                                fontSize = 30.sp,
                                lineHeight = 40.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center,
                            )
                            if (showTransliteration) {
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    text = currentPhrase.transliteration,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = VaidyaTheme.colors.skyLip,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center,
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = currentPhrase.english,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(Modifier.height(18.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                AudioPillButton(
                                    label = "Listen",
                                    isPlaying = audioState.isPlaying && audioState.activePhraseId == currentPhrase.id && !audioState.isSlow,
                                    isSlow = false,
                                    onClick = { onPlayAudio(currentPhrase.id, currentPhrase.marathi, false) },
                                    modifier = Modifier.weight(1f),
                                )
                                AudioPillButton(
                                    label = "Slow",
                                    isPlaying = audioState.isPlaying && audioState.activePhraseId == currentPhrase.id && audioState.isSlow,
                                    isSlow = true,
                                    onClick = { onPlayAudio(currentPhrase.id, currentPhrase.marathi, true) },
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(22.dp))

            if (!revealed) {
                ChunkyButton(
                    text = "REVEAL ANSWER",
                    onClick = {
                        revealed = true
                        onPlayAudio(currentPhrase.id, currentPhrase.marathi, false)
                    },
                    containerColor = VaidyaTheme.colors.sky,
                    lipColor = VaidyaTheme.colors.skyLip,
                    testTag = "review_reveal_button",
                )
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    ChunkyButton(
                        text = "AGAIN",
                        onClick = {
                            onRecordReview(currentPhrase.id, false)
                            revealed = false
                            if (safeIndex + 1 >= deck.size) {
                                sessionDone = true
                            } else {
                                cardIndex = safeIndex + 1
                            }
                        },
                        containerColor = VaidyaTheme.colors.coral,
                        lipColor = VaidyaTheme.colors.coralLip,
                        modifier = Modifier.weight(1f),
                        testTag = "review_again_button",
                    )
                    ChunkyButton(
                        text = "GOT IT +5",
                        onClick = {
                            onRecordReview(currentPhrase.id, true)
                            masteredCount += 1
                            revealed = false
                            if (safeIndex + 1 >= deck.size) {
                                sessionDone = true
                            } else {
                                cardIndex = safeIndex + 1
                            }
                        },
                        leadingIcon = {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        },
                        modifier = Modifier.weight(1f),
                        testTag = "review_got_it_button",
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Retention schedule guide pill
            ChunkyCard(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                lipDepth = 0.dp,
                cornerRadius = 18.dp,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = VaidyaTheme.colors.goldLip,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = "Missed phrases return right away. Mastered phrases space out to 1, 3, 7, and 14 days automatically.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        AppFooter()
    }
}
