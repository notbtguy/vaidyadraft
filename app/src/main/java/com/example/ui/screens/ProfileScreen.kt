package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.VaidyaCurriculum
import com.example.data.local.LessonProgressEntity
import com.example.data.local.PhraseReviewEntity
import com.example.data.local.UserStatsEntity
import com.example.ui.components.AppFooter
import com.example.ui.components.ChunkyCard
import com.example.ui.components.MascotMood
import com.example.ui.components.VaidyaBadge
import com.example.ui.components.VaidyaMascot
import com.example.ui.theme.VaidyaTheme

@Composable
fun ProfileScreen(
    stats: UserStatsEntity,
    progressMap: Map<String, LessonProgressEntity>,
    phraseReviews: Map<String, PhraseReviewEntity>,
    onToggleTransliteration: (Boolean) -> Unit,
    onToggleDarkMode: (Boolean) -> Unit,
    onUpdateDailyGoal: (Int) -> Unit,
    onUpdateProfile: (String, String) -> Unit,
    onReopenOnboarding: () -> Unit = {},
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val completedLessons = progressMap.values.count { it.completed }
    val savedCount = phraseReviews.values.count { it.bookmarked }
    val totalLessons = VaidyaCurriculum.allLessons.size

    var showEditDialog by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 600.dp)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(
            text = "Intern Profile",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.ExtraBold,
        )

        // Hero identity card
        ChunkyCard(cornerRadius = 24.dp, lipDepth = 4.dp) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                VaidyaMascot(mood = MascotMood.HAPPY, size = 76.dp)
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Dr. ${stats.learnerName}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.ExtraBold,
                    )
                    Text(
                        text = "${stats.collegeYear} • ${stats.postingUnit}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(6.dp))
                    VaidyaBadge(
                        text = stats.marathiProficiency.uppercase(),
                        backgroundColor = VaidyaTheme.colors.saffronTint,
                        contentColor = VaidyaTheme.colors.saffronLip,
                    )
                }
                IconButton(
                    onClick = { showEditDialog = true },
                    modifier = Modifier.testTag("profile_edit_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Edit,
                        contentDescription = "Edit profile",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        // 2x2 stats grid
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ProfileStatTile(
                label = "Streak",
                value = "${stats.streakDays} days",
                icon = Icons.Rounded.LocalFireDepartment,
                tint = VaidyaTheme.colors.gold,
                bg = VaidyaTheme.colors.goldTint,
                modifier = Modifier.weight(1f),
            )
            ProfileStatTile(
                label = "Total XP",
                value = "${stats.xp}",
                icon = Icons.Rounded.Bolt,
                tint = VaidyaTheme.colors.sky,
                bg = VaidyaTheme.colors.skyTint,
                modifier = Modifier.weight(1f),
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ProfileStatTile(
                label = "Lessons",
                value = "$completedLessons/$totalLessons",
                icon = Icons.Rounded.CheckCircle,
                tint = MaterialTheme.colorScheme.primary,
                bg = VaidyaTheme.colors.successTint,
                modifier = Modifier.weight(1f),
            )
            ProfileStatTile(
                label = "Saved",
                value = "$savedCount phrases",
                icon = Icons.Rounded.Bookmark,
                tint = VaidyaTheme.colors.violet,
                bg = VaidyaTheme.colors.violetTint,
                modifier = Modifier.weight(1f),
            )
        }

        // Daily XP goal picker
        ChunkyCard(cornerRadius = 22.dp, lipDepth = 3.dp) {
            Text(
                text = "Daily Goal",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
            )
            Text(
                text = "Keep your habit realistic during long hospital shifts.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(25 to "Casual", 50 to "Steady", 100 to "Ward Pro").forEach { (goal, label) ->
                    FilterChip(
                        selected = stats.dailyGoalXp == goal,
                        onClick = { onUpdateDailyGoal(goal) },
                        label = { Text("$label ($goal)") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = Color.White,
                        ),
                    )
                }
            }
        }

        // Preferences
        ChunkyCard(cornerRadius = 22.dp, lipDepth = 3.dp) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Translate,
                    contentDescription = null,
                    tint = VaidyaTheme.colors.skyLip,
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Show Transliteration",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "Turn off when reading Devanagari confidently",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(
                    checked = stats.showTransliteration,
                    onCheckedChange = onToggleTransliteration,
                    modifier = Modifier.testTag("toggle_transliteration"),
                )
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Rounded.DarkMode,
                    contentDescription = null,
                    tint = VaidyaTheme.colors.violet,
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Night Shift Dark Mode",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = "Easier on the eyes during late ward duties",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(
                    checked = stats.isDarkMode,
                    onCheckedChange = onToggleDarkMode,
                    modifier = Modifier.testTag("toggle_dark_mode"),
                )
            }
        }

        // Safeguard card
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(VaidyaTheme.colors.successTint)
                .padding(14.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Icon(
                imageVector = Icons.Rounded.Shield,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp),
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = "Clinical safeguard: Vaidya helps you communicate clearly and respectfully in Marathi. Never diagnose or prescribe independently — always confirm with your supervising doctor.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }

        // Re-run personalization
        TextButton(
            onClick = onReopenOnboarding,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .testTag("profile_reopen_onboarding"),
        ) {
            Text(
                text = "Update proficiency & training year",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
            )
        }

        // Reset progress
        TextButton(
            onClick = { showResetDialog = true },
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .testTag("profile_reset_button"),
        ) {
            Icon(
                imageVector = Icons.Rounded.RestartAlt,
                contentDescription = null,
                tint = VaidyaTheme.colors.coral,
                modifier = Modifier.size(18.dp),
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = "Reset local progress",
                color = VaidyaTheme.colors.coral,
                fontWeight = FontWeight.Bold,
            )
        }
        Spacer(Modifier.height(6.dp))
        AppFooter()
        Spacer(Modifier.height(10.dp))
    }

    if (showEditDialog) {
        var nameInput by remember { mutableStateOf(stats.learnerName) }
        var postingInput by remember { mutableStateOf(stats.postingUnit) }
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Edit Intern Profile") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { nameInput = it },
                        label = { Text("First name") },
                        singleLine = true,
                    )
                    OutlinedTextField(
                        value = postingInput,
                        onValueChange = { postingInput = it },
                        label = { Text("Current posting (e.g., Medicine OPD)") },
                        singleLine = true,
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onUpdateProfile(nameInput.trim(), postingInput.trim())
                        showEditDialog = false
                    },
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) { Text("Cancel") }
            },
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset all progress?") },
            text = { Text("This clears local XP, completed lessons, streaks, and bookmarked phrases.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    },
                ) { Text("Reset", color = VaidyaTheme.colors.coral) }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) { Text("Cancel") }
            },
        )
    }
}

@Composable
private fun ProfileStatTile(
    label: String,
    value: String,
    icon: ImageVector,
    tint: Color,
    bg: Color,
    modifier: Modifier = Modifier,
) {
    ChunkyCard(
        modifier = modifier,
        cornerRadius = 20.dp,
        lipDepth = 3.dp,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(bg),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(22.dp))
            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.ExtraBold,
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
