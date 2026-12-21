package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.LearnPathScreen
import com.example.ui.screens.LessonPlayerScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuickHospitalScreen
import com.example.ui.screens.ReviewScreen
import com.example.ui.theme.VaidyaAppTheme
import com.example.ui.theme.VaidyaTheme
import com.example.ui.viewmodel.AppTab
import com.example.ui.viewmodel.VaidyaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: VaidyaViewModel = viewModel()
            val stats by viewModel.userStats.collectAsStateWithLifecycle()

            VaidyaAppTheme(darkTheme = stats.isDarkMode) {
                VaidyaRootApp(viewModel = viewModel)
            }
        }
    }
}

private data class NavItemSpec(
    val tab: AppTab,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

private val navItems = listOf(
    NavItemSpec(AppTab.LEARN, "Learn", Icons.Rounded.School, Icons.Outlined.School, "nav_learn"),
    NavItemSpec(AppTab.HOSPITAL, "Hospital", Icons.Rounded.MedicalServices, Icons.Outlined.MedicalServices, "nav_hospital"),
    NavItemSpec(AppTab.REVIEW, "Review", Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_review"),
    NavItemSpec(AppTab.PROFILE, "Profile", Icons.Rounded.Person, Icons.Outlined.Person, "nav_profile"),
)

@Composable
fun VaidyaRootApp(viewModel: VaidyaViewModel) {
    val stats by viewModel.userStats.collectAsStateWithLifecycle()
    val progressMap by viewModel.lessonProgress.collectAsStateWithLifecycle()
    val phraseReviews by viewModel.phraseReviews.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val activeLesson by viewModel.activeLesson.collectAsStateWithLifecycle()

    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val onlySavedFilter by viewModel.onlySavedFilter.collectAsStateWithLifecycle()

    val todayEpochDay = remember { viewModel.currentEpochDay() }
    val dueReviewCount = remember(phraseReviews, todayEpochDay) {
        phraseReviews.values.count { it.nextReviewEpochDay <= todayEpochDay }
    }

    var showSplash by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf(true) }
    androidx.compose.runtime.LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(1350L)
        showSplash = false
    }

    AnimatedContent(
        targetState = when {
            showSplash -> "splash"
            !stats.onboardingCompleted -> "onboarding"
            activeLesson != null -> "lesson"
            else -> "main"
        },
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "root_screen_state",
    ) { mode ->
        when (mode) {
            "splash" -> com.example.ui.components.RoyalSplashScreen()
            "onboarding" -> com.example.ui.screens.OnboardingScreen(
                initialName = stats.learnerName,
                initialProficiency = stats.marathiProficiency,
                initialYear = stats.collegeYear,
                onFinish = { name, prof, yr ->
                    viewModel.completeOnboarding(name, prof, yr)
                },
            )
            "lesson" -> activeLesson?.let { session ->
                LessonPlayerScreen(
                    session = session,
                    showTransliteration = stats.showTransliteration,
                    audioState = audioState,
                    phraseReviews = phraseReviews,
                    onClose = { viewModel.closeLesson() },
                    onPlayAudio = { id, text, slow -> viewModel.speak(id, text, slow) },
                    onToggleBookmark = { viewModel.toggleBookmark(it) },
                    onSelectListenOption = { viewModel.selectListenOption(it) },
                    onToggleWordToken = { viewModel.toggleWordToken(it) },
                    onCheckListen = { viewModel.checkListenAnswer() },
                    onCheckBuild = { viewModel.checkBuildAnswer() },
                    onCheckDialogue = { viewModel.checkDialogueAnswer() },
                    onContinue = { viewModel.advanceLessonStep() },
                )
            }
            else -> {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 600.dp

                if (useRail) {
                    Scaffold(
                        containerColor = MaterialTheme.colorScheme.background,
                        contentWindowInsets = WindowInsets.statusBars,
                    ) { innerPadding ->
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding),
                        ) {
                            NavigationRail(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .windowInsetsPadding(WindowInsets.navigationBars),
                                containerColor = MaterialTheme.colorScheme.surface,
                            ) {
                                navItems.forEach { item ->
                                    val selected = selectedTab == item.tab
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { viewModel.selectTab(item.tab) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                contentDescription = item.label,
                                            )
                                        },
                                        label = { Text(item.label, fontWeight = FontWeight.Bold) },
                                        colors = NavigationRailItemDefaults.colors(
                                            selectedIconColor = VaidyaTheme.colors.saffronLip,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            indicatorColor = VaidyaTheme.colors.saffronTint,
                                        ),
                                        modifier = Modifier.testTag(item.testTag),
                                    )
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .windowInsetsPadding(WindowInsets.navigationBars),
                                contentAlignment = Alignment.TopCenter,
                            ) {
                                TabScreenHost(
                                    selectedTab = selectedTab,
                                    stats = stats,
                                    progressMap = progressMap,
                                    phraseReviews = phraseReviews,
                                    dueReviewCount = dueReviewCount,
                                    todayEpochDay = todayEpochDay,
                                    audioState = audioState,
                                    searchQuery = searchQuery,
                                    selectedCategory = selectedCategory,
                                    onlySavedFilter = onlySavedFilter,
                                    viewModel = viewModel,
                                )
                            }
                        }
                    }
                } else {
                    Scaffold(
                        containerColor = MaterialTheme.colorScheme.background,
                        bottomBar = {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface,
                                tonalElevation = 0.dp,
                            ) {
                                navItems.forEach { item ->
                                    val selected = selectedTab == item.tab
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { viewModel.selectTab(item.tab) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                contentDescription = item.label,
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = item.label,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold,
                                            )
                                        },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = VaidyaTheme.colors.saffronLip,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                            indicatorColor = VaidyaTheme.colors.saffronTint,
                                        ),
                                        modifier = Modifier.testTag(item.testTag),
                                    )
                                }
                            }
                        },
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding),
                            contentAlignment = Alignment.TopCenter,
                        ) {
                            TabScreenHost(
                                selectedTab = selectedTab,
                                stats = stats,
                                progressMap = progressMap,
                                phraseReviews = phraseReviews,
                                dueReviewCount = dueReviewCount,
                                todayEpochDay = todayEpochDay,
                                audioState = audioState,
                                searchQuery = searchQuery,
                                selectedCategory = selectedCategory,
                                onlySavedFilter = onlySavedFilter,
                                viewModel = viewModel,
                            )
                        }
                    }
                }
            }
            }
        }
    }
}

@Composable
private fun TabScreenHost(
    selectedTab: AppTab,
    stats: com.example.data.local.UserStatsEntity,
    progressMap: Map<String, com.example.data.local.LessonProgressEntity>,
    phraseReviews: Map<String, com.example.data.local.PhraseReviewEntity>,
    dueReviewCount: Int,
    todayEpochDay: Long,
    audioState: com.example.audio.AudioPlaybackState,
    searchQuery: String,
    selectedCategory: com.example.data.model.PhraseCategory?,
    onlySavedFilter: Boolean,
    viewModel: VaidyaViewModel,
) {
    AnimatedContent(
        targetState = selectedTab,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "tab_content_transition",
    ) { tab ->
        when (tab) {
            AppTab.LEARN -> LearnPathScreen(
                stats = stats,
                progressMap = progressMap,
                dueReviewCount = dueReviewCount,
                onStartLesson = { viewModel.startLesson(it) },
                onOpenReview = { viewModel.selectTab(AppTab.REVIEW) },
                onOpenHospitalMode = { viewModel.selectTab(AppTab.HOSPITAL) },
            )
            AppTab.HOSPITAL -> QuickHospitalScreen(
                searchQuery = searchQuery,
                selectedCategory = selectedCategory,
                onlySaved = onlySavedFilter,
                showTransliteration = stats.showTransliteration,
                phraseReviews = phraseReviews,
                audioState = audioState,
                onSearchChange = { viewModel.updateSearchQuery(it) },
                onSelectCategory = { viewModel.selectCategory(it) },
                onSelectSavedOnly = { viewModel.selectSavedOnly() },
                onPlayAudio = { id, text, slow -> viewModel.speak(id, text, slow) },
                onToggleBookmark = { viewModel.toggleBookmark(it) },
            )
            AppTab.REVIEW -> ReviewScreen(
                phraseReviews = phraseReviews,
                todayEpochDay = todayEpochDay,
                showTransliteration = stats.showTransliteration,
                audioState = audioState,
                onPlayAudio = { id, text, slow -> viewModel.speak(id, text, slow) },
                onRecordReview = { id, knew -> viewModel.recordFlashcardReview(id, knew) },
            )
            AppTab.PROFILE -> ProfileScreen(
                stats = stats,
                progressMap = progressMap,
                phraseReviews = phraseReviews,
                onToggleTransliteration = { viewModel.toggleTransliteration(it) },
                onToggleDarkMode = { viewModel.toggleDarkMode(it) },
                onUpdateDailyGoal = { viewModel.updateDailyGoal(it) },
                onUpdateProfile = { name, unit -> viewModel.updateProfile(name, unit) },
                onReopenOnboarding = { viewModel.reopenOnboarding() },
                onResetProgress = { viewModel.resetProgress() },
            )
        }
    }
}
