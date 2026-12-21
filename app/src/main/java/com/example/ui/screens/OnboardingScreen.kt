package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.VaidyaCurriculum
import com.example.ui.components.AppFooter
import com.example.ui.components.ChunkyButton
import com.example.ui.components.ChunkyCard
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.MascotMood
import com.example.ui.components.VaidyaBadge
import com.example.ui.components.VaidyaMascot
import com.example.ui.theme.RoyalIndigo
import com.example.ui.theme.RoyalIndigoDeep
import com.example.ui.theme.VaidyaTheme

private data class ProficiencyOption(
    val id: String,
    val title: String,
    val description: String,
    val recommendation: String,
)

private val proficiencyOptions = listOf(
    ProficiencyOption(
        id = "Beginner",
        title = "Complete Beginner",
        description = "New to Marathi — start from Namaskar, respect & phonetic guides.",
        recommendation = "Starts at Stage 1 • Transliteration ON",
    ),
    ProficiencyOption(
        id = "Intermediate",
        title = "Understand a Little",
        description = "Catch familiar Hindi/Marathi words — build confident patient phrasing.",
        recommendation = "Highlights Stage 2 • Guided dialogues",
    ),
    ProficiencyOption(
        id = "Conversational",
        title = "Somewhat Conversational",
        description = "Can chat casually — sharpen rapid clinical history & diagnosis.",
        recommendation = "Unlocks Devanagari focus • Stage 3+",
    ),
)

private val collegeYears = listOf(
    "1st–2nd Year",
    "3rd Year MBBS",
    "Final Year MBBS",
    "Intern",
    "Junior Resident",
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
    initialName: String,
    initialProficiency: String,
    initialYear: String,
    onFinish: (name: String, proficiency: String, collegeYear: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var step by remember { mutableIntStateOf(0) }
    var name by remember { mutableStateOf(if (initialName == "Intern") "" else initialName) }
    var proficiency by remember { mutableStateOf(initialProficiency.ifBlank { "Beginner" }) }
    var collegeYear by remember { mutableStateOf(initialYear.ifBlank { "Intern" }) }

    val progress = (step + 1) / 3f

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.safeDrawing),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 580.dp)
                .align(Alignment.TopCenter),
        ) {
            // Top elegant step header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (step > 0) {
                    IconButton(onClick = { step -= 1 }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                } else {
                    Spacer(Modifier.width(48.dp))
                }
                GlossyProgressBar(
                    progress = progress,
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp),
                    height = 8.dp,
                )
                Text(
                    text = "${step + 1}/3",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(end = 12.dp),
                )
            }

            AnimatedContent(
                targetState = step,
                transitionSpec = {
                    if (targetState > initialState) {
                        (slideInHorizontally(spring(stiffness = Spring.StiffnessMediumLow)) { it / 2 } + fadeIn()) togetherWith
                            (slideOutHorizontally { -it / 2 } + fadeOut())
                    } else {
                        (slideInHorizontally(spring(stiffness = Spring.StiffnessMediumLow)) { -it / 2 } + fadeIn()) togetherWith
                            (slideOutHorizontally { it / 2 } + fadeOut())
                    }
                },
                modifier = Modifier.weight(1f),
                label = "onboarding_step",
            ) { currentStep ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 22.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    when (currentStep) {
                        0 -> {
                            // Royal dark sapphire hero medallion with mascot logo
                            Surface(
                                shape = RoundedCornerShape(28.dp),
                                color = RoyalIndigoDeep,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            Brush.verticalGradient(
                                                listOf(RoyalIndigoDeep, RoyalIndigo),
                                            ),
                                        )
                                        .padding(vertical = 26.dp, horizontal = 20.dp),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        VaidyaMascot(
                                            mood = MascotMood.HAPPY,
                                            size = 136.dp,
                                            showHalo = true,
                                        )
                                        Spacer(Modifier.height(10.dp))
                                        Text(
                                            text = "VAIDYA",
                                            style = MaterialTheme.typography.headlineLarge,
                                            color = Color(0xFFF6EFE2),
                                            letterSpacing = 5.sp,
                                        )
                                        Text(
                                            text = "CLINICAL MARATHI FOR DOCTORS",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = VaidyaTheme.colors.gold,
                                            letterSpacing = 1.8.sp,
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.height(24.dp))
                            Text(
                                text = "Namaskar, Doctor.",
                                style = MaterialTheme.typography.displaySmall,
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "Let us personalize your ward rounds & clinical Marathi path. What should we call you?",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(Modifier.height(20.dp))

                            OutlinedTextField(
                                value = name,
                                onValueChange = { name = it },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("onboarding_name_input"),
                                label = { Text("Your first name") },
                                placeholder = { Text("e.g., Aarav, Priya, Kabir") },
                                prefix = {
                                    Text(
                                        text = "Dr. ",
                                        fontWeight = FontWeight.Bold,
                                        color = VaidyaTheme.colors.saffron,
                                    )
                                },
                                singleLine = true,
                                shape = RoundedCornerShape(16.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                                    unfocusedBorderColor = VaidyaTheme.colors.cardBorder,
                                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                                ),
                            )
                        }

                        1 -> {
                            Spacer(Modifier.height(8.dp))
                            VaidyaMascot(mood = MascotMood.LISTENING, size = 96.dp, showHalo = true)
                            Spacer(Modifier.height(14.dp))
                            VaidyaBadge(
                                text = "LANGUAGE COMFORT",
                                backgroundColor = VaidyaTheme.colors.saffronTint,
                                contentColor = VaidyaTheme.colors.saffronLip,
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = "How comfortable are you with Marathi?",
                                style = MaterialTheme.typography.displaySmall,
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "We tailor transliteration hints and lesson depth to match you.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(Modifier.height(20.dp))

                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                proficiencyOptions.forEach { option ->
                                    val selected = proficiency == option.id
                                    ChunkyCard(
                                        containerColor = if (selected) VaidyaTheme.colors.skyTint else MaterialTheme.colorScheme.surface,
                                        borderColor = if (selected) MaterialTheme.colorScheme.primary else VaidyaTheme.colors.cardBorder,
                                        lipColor = if (selected) VaidyaTheme.colors.primaryLip else VaidyaTheme.colors.cardBorder,
                                        lipDepth = if (selected) 3.dp else 1.5.dp,
                                        onClick = { proficiency = option.id },
                                        modifier = Modifier.testTag("onboarding_prof_${option.id}"),
                                    ) {
                                        Row(verticalAlignment = Alignment.Top) {
                                            Icon(
                                                imageVector = if (selected) Icons.Rounded.CheckCircle else Icons.Rounded.Translate,
                                                contentDescription = null,
                                                tint = if (selected) VaidyaTheme.colors.saffron else MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(22.dp),
                                            )
                                            Spacer(Modifier.width(12.dp))
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = option.title,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    color = MaterialTheme.colorScheme.onSurface,
                                                )
                                                Spacer(Modifier.height(2.dp))
                                                Text(
                                                    text = option.description,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                )
                                                Spacer(Modifier.height(6.dp))
                                                Text(
                                                    text = option.recommendation,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.primary,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        2 -> {
                            Spacer(Modifier.height(8.dp))
                            VaidyaMascot(mood = MascotMood.ENCOURAGING, size = 96.dp, showHalo = true)
                            Spacer(Modifier.height(14.dp))
                            VaidyaBadge(
                                text = "CLINICAL STAGE",
                                backgroundColor = VaidyaTheme.colors.goldTint,
                                contentColor = VaidyaTheme.colors.goldLip,
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = "Which year of medical training are you in?",
                                style = MaterialTheme.typography.displaySmall,
                                color = MaterialTheme.colorScheme.onBackground,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "Helps prioritize the OPD, ward-round, and diagnostic phrasing you need most.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(Modifier.height(20.dp))

                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                collegeYears.forEach { yr ->
                                    val selected = collegeYear == yr
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(
                                            width = 1.2.dp,
                                            color = if (selected) VaidyaTheme.colors.primaryLip else VaidyaTheme.colors.cardBorder,
                                        ),
                                        modifier = Modifier
                                            .clickable { collegeYear = yr }
                                            .testTag("onboarding_year_$yr"),
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            Icon(
                                                imageVector = if (selected) Icons.Rounded.CheckCircle else Icons.Rounded.School,
                                                contentDescription = null,
                                                tint = if (selected) VaidyaTheme.colors.gold else MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(18.dp),
                                            )
                                            Spacer(Modifier.width(8.dp))
                                            Text(
                                                text = yr,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                                                fontWeight = FontWeight.Bold,
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(Modifier.height(24.dp))
                            // Personalized summary preview
                            ChunkyCard(
                                containerColor = VaidyaTheme.colors.saffronTint,
                                borderColor = VaidyaTheme.colors.saffron.copy(alpha = 0.35f),
                                lipDepth = 0.dp,
                            ) {
                                val displayName = name.trim().ifBlank { "Doctor" }
                                Text(
                                    text = "PERSONALIZED PATH READY",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = VaidyaTheme.colors.saffronLip,
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = "Welcome, Dr. $displayName ($collegeYear)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "Track: $proficiency • ${VaidyaCurriculum.allPhrases.size} clinical phrases • ${VaidyaCurriculum.allLessons.size} interactive lessons • 100% offline.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(40.dp))
                    AppFooter(modifier = Modifier.padding(horizontal = 2.dp))
                    Spacer(Modifier.height(84.dp))
                }
            }
        }

        // Bottom sticky action
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .widthIn(max = 580.dp)
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.96f))
                .navigationBarsPadding()
                .padding(horizontal = 22.dp, vertical = 14.dp),
        ) {
            ChunkyButton(
                text = if (step < 2) "CONTINUE" else "BEGIN MY CLINICAL PATH",
                onClick = {
                    if (step < 2) {
                        step += 1
                    } else {
                        onFinish(name.trim().ifBlank { "Doctor" }, proficiency, collegeYear)
                    }
                },
                containerColor = if (step < 2) MaterialTheme.colorScheme.primary else VaidyaTheme.colors.saffron,
                lipColor = if (step < 2) VaidyaTheme.colors.primaryLip else VaidyaTheme.colors.saffronLip,
                testTag = "onboarding_next_button",
            )
        }
    }
}
