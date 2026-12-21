package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.data.model.ClinicalPhrase
import com.example.data.model.PhraseCategory
import com.example.ui.components.AppFooter
import com.example.ui.components.AudioWaveBars
import com.example.ui.components.ChunkyCard
import com.example.ui.components.VaidyaBadge
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.VaidyaTheme

@Composable
fun QuickHospitalScreen(
    searchQuery: String,
    selectedCategory: PhraseCategory?,
    onlySaved: Boolean,
    showTransliteration: Boolean,
    phraseReviews: Map<String, PhraseReviewEntity>,
    audioState: AudioPlaybackState,
    onSearchChange: (String) -> Unit,
    onSelectCategory: (PhraseCategory?) -> Unit,
    onSelectSavedOnly: () -> Unit,
    onPlayAudio: (String, String, Boolean) -> Unit,
    onToggleBookmark: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expandedPhraseId by remember { mutableStateOf<String?>(null) }

    val filtered = remember(searchQuery, selectedCategory, onlySaved, phraseReviews) {
        val q = searchQuery.trim().lowercase()
        VaidyaCurriculum.allPhrases.filter { phrase ->
            val matchCat = when {
                onlySaved -> phraseReviews[phrase.id]?.bookmarked == true
                selectedCategory != null -> phrase.category == selectedCategory
                else -> true
            }
            val matchQuery = if (q.isEmpty()) {
                true
            } else {
                phrase.english.lowercase().contains(q) ||
                    phrase.clinicalIntent.lowercase().contains(q) ||
                    phrase.transliteration.lowercase().contains(q) ||
                    phrase.marathi.contains(q) ||
                    phrase.category.label.lowercase().contains(q)
            }
            matchCat && matchQuery
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 640.dp),
    ) {
        // Header
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text(
                        text = "Quick Hospital Mode",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.ExtraBold,
                    )
                    Text(
                        text = "Tap any phrase for instant audio & patient replies",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                VaidyaBadge(
                    text = "${filtered.size}",
                    backgroundColor = VaidyaTheme.colors.skyTint,
                    contentColor = VaidyaTheme.colors.skyLip,
                )
            }

            Spacer(Modifier.height(12.dp))

            // Instant search bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("hospital_search_input"),
                placeholder = {
                    Text("Search pain, fever, BP, allergy, Marathi...")
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { onSearchChange("") },
                            modifier = Modifier.testTag("hospital_clear_search"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Clear search",
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = VaidyaTheme.colors.cardBorder,
                ),
            )
        }

        // Category filter chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                FilterChip(
                    selected = !onlySaved && selectedCategory == null,
                    onClick = { onSelectCategory(null) },
                    label = { Text("All") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                    ),
                )
            }
            item {
                FilterChip(
                    selected = onlySaved,
                    onClick = onSelectSavedOnly,
                    label = { Text("Saved") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Bookmark,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = VaidyaTheme.colors.gold,
                        selectedLabelColor = MaterialTheme.colorScheme.onTertiary,
                        selectedLeadingIconColor = MaterialTheme.colorScheme.onTertiary,
                    ),
                )
            }
            items(PhraseCategory.entries) { cat ->
                FilterChip(
                    selected = !onlySaved && selectedCategory == cat,
                    onClick = { onSelectCategory(cat) },
                    label = { Text(cat.label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = VaidyaTheme.colors.sky,
                        selectedLabelColor = MaterialTheme.colorScheme.onSecondary,
                    ),
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        if (filtered.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(32.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.MedicalServices,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(30.dp),
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = if (onlySaved) "No saved phrases yet" else "No matching phrases",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (onlySaved) {
                            "Bookmark tricky ward phrases so they are one tap away."
                        } else {
                            "Try searching \"pain\", \"fever\", \"blood\", or \"slow\"."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(filtered, key = { it.id }) { phrase ->
                    QuickPhraseCard(
                        phrase = phrase,
                        expanded = expandedPhraseId == phrase.id,
                        showTransliteration = showTransliteration,
                        isBookmarked = phraseReviews[phrase.id]?.bookmarked == true,
                        isPlayingNormal = audioState.isPlaying && audioState.activePhraseId == phrase.id && !audioState.isSlow,
                        isPlayingSlow = audioState.isPlaying && audioState.activePhraseId == phrase.id && audioState.isSlow,
                        onToggleExpand = {
                            expandedPhraseId = if (expandedPhraseId == phrase.id) null else phrase.id
                        },
                        onPlayAudio = { slow -> onPlayAudio(phrase.id, phrase.marathi, slow) },
                        onPlayReply = { idx, text -> onPlayAudio("${phrase.id}_r$idx", text, false) },
                        onToggleBookmark = { onToggleBookmark(phrase.id) },
                    )
                }
                item { Spacer(Modifier.height(4.dp)) }
                item(key = "app_footer") { AppFooter() }
            }
        }
    }
}

@Composable
private fun QuickPhraseCard(
    phrase: ClinicalPhrase,
    expanded: Boolean,
    showTransliteration: Boolean,
    isBookmarked: Boolean,
    isPlayingNormal: Boolean,
    isPlayingSlow: Boolean,
    onToggleExpand: () -> Unit,
    onPlayAudio: (Boolean) -> Unit,
    onPlayReply: (Int, String) -> Unit,
    onToggleBookmark: () -> Unit,
) {
    ChunkyCard(
        cornerRadius = 20.dp,
        lipDepth = 3.dp,
        onClick = onToggleExpand,
        modifier = Modifier.testTag("phrase_card_${phrase.id}"),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                VaidyaBadge(
                    text = phrase.category.label.uppercase(),
                    backgroundColor = stageTintForPhrase(phrase.stageId),
                    contentColor = stageAccentColor(phrase.stageId),
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = phrase.marathi,
                    fontFamily = DevanagariFontFamily,
                    fontSize = 22.sp,
                    lineHeight = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                if (showTransliteration) {
                    Text(
                        text = phrase.transliteration,
                        style = MaterialTheme.typography.titleSmall,
                        color = VaidyaTheme.colors.skyLip,
                        fontWeight = FontWeight.Bold,
                    )
                }
                Spacer(Modifier.height(3.dp))
                Text(
                    text = phrase.english,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = "Toggle bookmark",
                        tint = if (isBookmarked) VaidyaTheme.colors.gold else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(onClick = { onPlayAudio(false) }) {
                    if (isPlayingNormal) {
                        AudioWaveBars(isPlaying = true, color = MaterialTheme.colorScheme.primary)
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.VolumeUp,
                            contentDescription = "Play Marathi pronunciation",
                            tint = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
            }
        }

        // Expandable clinical details
        AnimatedVisibility(
            visible = expanded,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut(),
        ) {
            Column(modifier = Modifier.padding(top = 12.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    AudioPillButton(
                        label = "Normal",
                        isPlaying = isPlayingNormal,
                        isSlow = false,
                        onClick = { onPlayAudio(false) },
                        modifier = Modifier.weight(1f),
                    )
                    AudioPillButton(
                        label = "Slow",
                        isPlaying = isPlayingSlow,
                        isSlow = true,
                        onClick = { onPlayAudio(true) },
                        modifier = Modifier.weight(1f),
                    )
                }

                if (phrase.patientReplies.isNotEmpty()) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "Likely patient replies",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.ExtraBold,
                    )
                    Spacer(Modifier.height(6.dp))
                    phrase.patientReplies.forEachIndexed { idx, reply ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 6.dp)
                                .clickable { onPlayReply(idx, reply.marathi) },
                            shape = RoundedCornerShape(14.dp),
                            color = VaidyaTheme.colors.violetTint,
                            border = BorderStroke(1.dp, VaidyaTheme.colors.violet.copy(alpha = 0.2f)),
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = reply.marathi,
                                        fontFamily = DevanagariFontFamily,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = "${reply.transliteration} — ${reply.english}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Rounded.VolumeUp,
                                    contentDescription = "Play reply",
                                    tint = VaidyaTheme.colors.violet,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(VaidyaTheme.colors.goldTint)
                        .padding(10.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = VaidyaTheme.colors.goldLip,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = phrase.usageNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                modifier = Modifier.size(18.dp),
            )
        }
    }
}

@Composable
private fun stageTintForPhrase(stageId: Int) = when (stageId) {
    1 -> VaidyaTheme.colors.successTint
    2 -> VaidyaTheme.colors.skyTint
    3 -> VaidyaTheme.colors.goldTint
    4 -> VaidyaTheme.colors.skyTint
    5 -> VaidyaTheme.colors.goldTint
    else -> VaidyaTheme.colors.violetTint
}
