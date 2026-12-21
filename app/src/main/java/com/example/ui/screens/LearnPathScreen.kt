package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Hearing
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Medication
import androidx.compose.material.icons.rounded.MonitorHeart
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.WavingHand
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.VaidyaCurriculum
import com.example.data.local.LessonProgressEntity
import com.example.data.local.UserStatsEntity
import com.example.data.model.CurriculumStage
import com.example.data.model.Lesson
import com.example.ui.components.AppFooter
import com.example.ui.components.ChunkyCard
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.MascotMood
import com.example.ui.components.VaidyaBadge
import com.example.ui.components.VaidyaMascot
import com.example.ui.theme.VaidyaTheme

@Composable
fun LearnPathScreen(
    stats: UserStatsEntity,
    progressMap: Map<String, LessonProgressEntity>,
    dueReviewCount: Int,
    onStartLesson: (Lesson) -> Unit,
    onOpenReview: () -> Unit,
    onOpenHospitalMode: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val allLessons = VaidyaCurriculum.allLessons
    val nextLesson = remember(progressMap) {
        allLessons.firstOrNull { progressMap[it.id]?.completed != true } ?: allLessons.first()
    }
    val completedCount = remember(progressMap) {
        allLessons.count { progressMap[it.id]?.completed == true }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 620.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // 1. Top Duolingo-style gamification HUD bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = "VAIDYA",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.primary,
                        letterSpacing = 2.sp,
                    )
                    VaidyaBadge(
                        text = "OFFLINE",
                        backgroundColor = VaidyaTheme.colors.saffronTint,
                        contentColor = VaidyaTheme.colors.saffronLip,
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    StatPill(
                        icon = Icons.Rounded.LocalFireDepartment,
                        value = "${stats.streakDays}",
                        tint = VaidyaTheme.colors.saffron,
                        bg = VaidyaTheme.colors.saffronTint,
                    )
                    StatPill(
                        icon = Icons.Rounded.Bolt,
                        value = "${stats.xp}",
                        tint = VaidyaTheme.colors.sky,
                        bg = VaidyaTheme.colors.skyTint,
                    )
                    StatPill(
                        icon = Icons.Rounded.Favorite,
                        value = "${stats.hearts}",
                        tint = VaidyaTheme.colors.coral,
                        bg = VaidyaTheme.colors.coralTint,
                    )
                }
            }
        }

        // 2. Hero Daily Goal + Mascot Welcome Card
        item {
            AnimatedVisibility(
                visible = true,
                enter = fadeIn() + slideInVertically { -20 },
            ) {
                val dailyFrac = (stats.todayXp.toFloat() / stats.dailyGoalXp.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
                ChunkyCard(
                    containerColor = MaterialTheme.colorScheme.surface,
                    borderColor = VaidyaTheme.colors.gold.copy(alpha = 0.45f),
                    lipColor = VaidyaTheme.colors.cardBorder,
                    lipDepth = 3.dp,
                    cornerRadius = 22.dp,
                    onClick = { onStartLesson(nextLesson) },
                    modifier = Modifier.testTag("hero_continue_card"),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        VaidyaMascot(
                            mood = if (dailyFrac >= 1f) MascotMood.CELEBRATING else MascotMood.HAPPY,
                            size = 84.dp,
                            showHalo = true,
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            VaidyaBadge(
                                text = "${stats.collegeYear.uppercase()} • ${stats.marathiProficiency.uppercase()}",
                                backgroundColor = VaidyaTheme.colors.goldTint,
                                contentColor = VaidyaTheme.colors.goldLip,
                            )
                            Spacer(Modifier.height(5.dp))
                            Text(
                                text = if (dailyFrac >= 1f) "Splendid rounds, Dr. ${stats.learnerName}" else "Namaskar, Dr. ${stats.learnerName}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.ExtraBold,
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = "${stats.todayXp} / ${stats.dailyGoalXp} XP today • $completedCount/${allLessons.size} lessons",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Spacer(Modifier.height(10.dp))
                            GlossyProgressBar(
                                progress = dailyFrac,
                                height = 10.dp,
                                fillColor = VaidyaTheme.colors.saffron,
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .clickable { onOpenHospitalMode() }
                                .testTag("quick_hospital_shortcut"),
                            shape = RoundedCornerShape(14.dp),
                            color = VaidyaTheme.colors.skyTint,
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MedicalServices,
                                    contentDescription = null,
                                    tint = VaidyaTheme.colors.skyLip,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "Pocket Mode",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = VaidyaTheme.colors.skyLip,
                                    fontWeight = FontWeight.ExtraBold,
                                )
                            }
                        }

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .clickable { onOpenReview() }
                                .testTag("quick_review_shortcut"),
                            shape = RoundedCornerShape(14.dp),
                            color = VaidyaTheme.colors.goldTint,
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = VaidyaTheme.colors.goldLip,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = if (dueReviewCount > 0) "Review ($dueReviewCount)" else "Review",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = VaidyaTheme.colors.goldLip,
                                    fontWeight = FontWeight.ExtraBold,
                                )
                            }
                        }
                    }
                }
            }
        }

        // 3. Winding Duolingo-style Skill Path organized by Curriculum Stage
        VaidyaCurriculum.stages.forEach { stage ->
            item(key = "stage_header_${stage.id}") {
                Spacer(Modifier.height(6.dp))
                StageBanner(
                    stage = stage,
                    completedCount = stage.lessons.count { progressMap[it.id]?.completed == true },
                )
            }

            item(key = "stage_nodes_${stage.id}") {
                val stageColor = stageAccentColor(stage.id)
                val stageLip = stageLipColor(stage.id)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    stage.lessons.forEachIndexed { idx, lesson ->
                        val isCompleted = progressMap[lesson.id]?.completed == true
                        val isCurrent = lesson.id == nextLesson.id
                        val offsetX = when (idx % 4) {
                            0 -> 0.dp
                            1 -> 58.dp
                            2 -> 0.dp
                            else -> (-58).dp
                        }
                        val nextOffsetX = when ((idx + 1) % 4) {
                            0 -> 0.dp
                            1 -> 58.dp
                            2 -> 0.dp
                            else -> (-58).dp
                        }

                        LessonPathNodeRow(
                            lesson = lesson,
                            isCompleted = isCompleted,
                            isCurrent = isCurrent,
                            accentColor = stageColor,
                            lipColor = stageLip,
                            horizontalOffset = offsetX,
                            onClick = { onStartLesson(lesson) },
                        )

                        if (idx < stage.lessons.lastIndex) {
                            Canvas(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(34.dp),
                            ) {
                                val centerX = size.width / 2f
                                val start = Offset(centerX + offsetX.toPx(), 0f)
                                val end = Offset(centerX + nextOffsetX.toPx(), size.height)
                                drawLine(
                                    color = if (isCompleted) stageColor.copy(alpha = 0.65f) else Color(0xFFCBD5E1),
                                    start = start,
                                    end = end,
                                    strokeWidth = 10f,
                                    cap = StrokeCap.Round,
                                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 16f), 0f),
                                )
                            }
                        }
                    }
                }
            }
        }

        // Bottom clinical safeguard note
        item {
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Rounded.CloudDone,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    text = "All lessons, dialogues & spaced repetition work offline. Always follow your supervising clinician.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Spacer(Modifier.height(18.dp))
        }

        item(key = "app_footer") {
            AppFooter()
        }
    }
}

@Composable
private fun StatPill(
    icon: ImageVector,
    value: String,
    tint: Color,
    bg: Color,
) {
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(bg)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(18.dp),
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium,
            color = tint,
            fontWeight = FontWeight.ExtraBold,
        )
    }
}

@Composable
private fun StageBanner(
    stage: CurriculumStage,
    completedCount: Int,
) {
    val accent = stageAccentColor(stage.id)
    val lip = stageLipColor(stage.id)
    val total = stage.lessons.size

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = 4.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(lip),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 4.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(accent)
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${stage.numberLabel}  •  $completedCount/$total DONE",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.88f),
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.8.sp,
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    text = stage.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = stage.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.90f),
                )
            }
            Spacer(Modifier.width(10.dp))
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.White.copy(alpha = 0.22f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(26.dp),
                )
            }
        }
    }
}

@Composable
private fun LessonPathNodeRow(
    lesson: Lesson,
    isCompleted: Boolean,
    isCurrent: Boolean,
    accentColor: Color,
    lipColor: Color,
    horizontalOffset: androidx.compose.ui.unit.Dp,
    onClick: () -> Unit,
) {
    val haptic = LocalHapticFeedback.current
    val interaction = remember { MutableInteractionSource() }
    val isPressed by interaction.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed) 6.dp else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "node_press",
    )

    val infinite = rememberInfiniteTransition(label = "pulse_ring")
    val ringScale by infinite.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            tween(950, easing = FastOutSlowInEasing),
            RepeatMode.Reverse,
        ),
        label = "ring_scale",
    )

    val nodeColor = when {
        isCompleted -> VaidyaTheme.colors.gold
        isCurrent -> accentColor
        else -> accentColor.copy(alpha = 0.88f)
    }
    val nodeLip = when {
        isCompleted -> VaidyaTheme.colors.goldLip
        else -> lipColor
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.offset(x = horizontalOffset),
    ) {
        if (isCurrent) {
            VaidyaBadge(
                text = "START",
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentColor = accentColor,
                borderColor = VaidyaTheme.colors.cardBorder,
                modifier = Modifier.padding(bottom = 6.dp),
            )
        }

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(86.dp)
                .clickable(
                    interactionSource = interaction,
                    indication = null,
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onClick()
                    },
                )
                .testTag("lesson_node_${lesson.id}"),
        ) {
            if (isCurrent) {
                Box(
                    modifier = Modifier
                        .size((76 * ringScale).dp)
                        .clip(CircleShape)
                        .border(4.dp, accentColor.copy(alpha = 0.30f), CircleShape),
                )
            }
            // 3D bottom circle lip
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .offset(y = 6.dp)
                    .clip(CircleShape)
                    .background(nodeLip),
            )
            // Pressable face
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .offset(y = pressOffset)
                    .clip(CircleShape)
                    .background(nodeColor),
                contentAlignment = Alignment.Center,
            ) {
                // Specular crescent highlight
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .offset(y = (-6).dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.14f)),
                )
                Icon(
                    imageVector = if (isCompleted) Icons.Rounded.Check else lessonIcon(lesson.iconKey),
                    contentDescription = lesson.title,
                    tint = Color.White,
                    modifier = Modifier.size(34.dp),
                )
            }
        }

        Spacer(Modifier.height(6.dp))
        Text(
            text = lesson.title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
        )
        Text(
            text = "+${lesson.xpReward} XP • ${lesson.estimatedMinutes} min",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
fun stageAccentColor(stageId: Int): Color = when (stageId) {
    1 -> MaterialTheme.colorScheme.primary
    2 -> VaidyaTheme.colors.sky
    3 -> VaidyaTheme.colors.saffron
    4 -> VaidyaTheme.colors.teal
    5 -> VaidyaTheme.colors.gold
    else -> VaidyaTheme.colors.violet
}

@Composable
fun stageLipColor(stageId: Int): Color = when (stageId) {
    1 -> VaidyaTheme.colors.primaryLip
    2 -> VaidyaTheme.colors.skyLip
    3 -> VaidyaTheme.colors.saffronLip
    4 -> VaidyaTheme.colors.tealLip
    5 -> VaidyaTheme.colors.goldLip
    else -> VaidyaTheme.colors.violetLip
}

private fun lessonIcon(key: String): ImageVector = when (key) {
    "wave" -> Icons.Rounded.WavingHand
    "badge" -> Icons.Rounded.Badge
    "clock" -> Icons.Rounded.Schedule
    "chat" -> Icons.Rounded.Forum
    "ear" -> Icons.Rounded.Hearing
    "heart" -> Icons.Rounded.Favorite
    "bolt" -> Icons.Rounded.Bolt
    "lungs" -> Icons.Rounded.MonitorHeart
    "stomach" -> Icons.Rounded.MedicalServices
    "pill" -> Icons.Rounded.Medication
    "shield" -> Icons.Rounded.Shield
    "stethoscope" -> Icons.Rounded.MonitorHeart
    "clipboard" -> Icons.Rounded.PlayArrow
    else -> Icons.Rounded.Star
}
