package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.RecordVoiceOver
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.AppDestination
import com.example.ui.screens.AptitudeScreen
import com.example.ui.screens.CareerGuideScreen
import com.example.ui.screens.CodingScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.InterviewScreen
import com.example.ui.screens.StudyPlannerScreen

private data class NavItem(
    val destination: AppDestination,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
fun PlacementMateApp(
    viewModel: PlacementMateViewModel = viewModel()
) {
    val currentDestination by viewModel.currentDestination.collectAsStateWithLifecycle()
    val stats by viewModel.stats.collectAsStateWithLifecycle()

    // Back handling for secondary screens
    BackHandler(enabled = currentDestination != AppDestination.Dashboard) {
        viewModel.navigateBack()
    }

    val compactNavItems = listOf(
        NavItem(
            destination = AppDestination.Dashboard,
            labelRes = R.string.nav_home,
            selectedIcon = Icons.Rounded.Home,
            unselectedIcon = Icons.Outlined.Home,
            testTag = "nav_home"
        ),
        NavItem(
            destination = AppDestination.Aptitude,
            labelRes = R.string.nav_aptitude,
            selectedIcon = Icons.Rounded.Calculate,
            unselectedIcon = Icons.Outlined.Calculate,
            testTag = "nav_aptitude"
        ),
        NavItem(
            destination = AppDestination.Coding,
            labelRes = R.string.nav_coding,
            selectedIcon = Icons.Rounded.Code,
            unselectedIcon = Icons.Outlined.Code,
            testTag = "nav_coding"
        ),
        NavItem(
            destination = AppDestination.Interview,
            labelRes = R.string.nav_interview,
            selectedIcon = Icons.Rounded.RecordVoiceOver,
            unselectedIcon = Icons.Outlined.RecordVoiceOver,
            testTag = "nav_interview"
        ),
        NavItem(
            destination = AppDestination.CareerGuide,
            labelRes = R.string.nav_career,
            selectedIcon = Icons.Rounded.Explore,
            unselectedIcon = Icons.Outlined.Explore,
            testTag = "nav_career"
        )
    )

    val railNavItems = compactNavItems.dropLast(1) + listOf(
        NavItem(
            destination = AppDestination.StudyPlanner,
            labelRes = R.string.nav_career, // Label overridden below for rail
            selectedIcon = Icons.Rounded.CalendarMonth,
            unselectedIcon = Icons.Outlined.CalendarMonth,
            testTag = "rail_planner"
        ),
        compactNavItems.last()
    )

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 700.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp
                    ) {
                        compactNavItems.forEach { item ->
                            val selected = currentDestination == item.destination ||
                                (item.destination == AppDestination.CareerGuide &&
                                    currentDestination == AppDestination.StudyPlanner)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.navigateTo(item.destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = stringResource(item.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(item.labelRes),
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag(item.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.windowInsetsPadding(WindowInsets(0))
                    ) {
                        railNavItems.forEach { item ->
                            val selected = currentDestination == item.destination
                            val label = if (item.destination == AppDestination.StudyPlanner) {
                                "Planner"
                            } else {
                                stringResource(item.labelRes)
                            }
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.navigateTo(item.destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label, maxLines = 1) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag(item.testTag)
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    Crossfade(
                        targetState = currentDestination,
                        animationSpec = tween(durationMillis = 200),
                        label = "screen_transition"
                    ) { destination ->
                        when (destination) {
                            AppDestination.Dashboard -> {
                                DashboardScreen(
                                    stats = stats,
                                    isSampleMode = viewModel.isSampleMode,
                                    onNavigate = { viewModel.navigateTo(it) }
                                )
                            }

                            AppDestination.Aptitude -> {
                                val difficulty by viewModel.aptitudeDifficulty.collectAsStateWithLifecycle()
                                val topic by viewModel.aptitudeTopic.collectAsStateWithLifecycle()
                                val state by viewModel.aptitudeState.collectAsStateWithLifecycle()
                                val selectedOption by viewModel.selectedOptionIndex.collectAsStateWithLifecycle()

                                AptitudeScreen(
                                    difficulty = difficulty,
                                    topic = topic,
                                    uiState = state,
                                    selectedOptionIndex = selectedOption,
                                    stats = stats,
                                    isSampleMode = viewModel.isSampleMode,
                                    onSelectDifficulty = viewModel::setAptitudeDifficulty,
                                    onSelectTopic = viewModel::setAptitudeTopic,
                                    onSelectOption = viewModel::selectAptitudeOption,
                                    onNextQuestion = viewModel::generateAptitudeQuestion,
                                    onBack = { viewModel.navigateBack() }
                                )
                            }

                            AppDestination.Coding -> {
                                val language by viewModel.selectedLanguage.collectAsStateWithLifecycle()
                                val problem by viewModel.selectedProblem.collectAsStateWithLifecycle()
                                val customQuery by viewModel.customCodingQuery.collectAsStateWithLifecycle()
                                val state by viewModel.codingState.collectAsStateWithLifecycle()

                                CodingScreen(
                                    selectedLanguage = language,
                                    problems = viewModel.codingProblems,
                                    selectedProblem = problem,
                                    customQuery = customQuery,
                                    uiState = state,
                                    isSampleMode = viewModel.isSampleMode,
                                    onSelectLanguage = viewModel::setProgrammingLanguage,
                                    onSelectProblem = viewModel::selectCodingProblem,
                                    onCustomQueryChange = viewModel::updateCustomCodingQuery,
                                    onExplain = viewModel::explainCodingProblem,
                                    onBack = { viewModel.navigateBack() }
                                )
                            }

                            AppDestination.Interview -> {
                                val type by viewModel.interviewType.collectAsStateWithLifecycle()
                                val questionState by viewModel.interviewQuestionState.collectAsStateWithLifecycle()
                                val answer by viewModel.studentAnswer.collectAsStateWithLifecycle()
                                val feedbackState by viewModel.feedbackState.collectAsStateWithLifecycle()

                                InterviewScreen(
                                    interviewType = type,
                                    questionState = questionState,
                                    studentAnswer = answer,
                                    feedbackState = feedbackState,
                                    isSampleMode = viewModel.isSampleMode,
                                    onSelectType = viewModel::setInterviewType,
                                    onAnswerChange = viewModel::updateStudentAnswer,
                                    onGenerateQuestion = viewModel::generateInterviewQuestion,
                                    onSubmitAnswer = viewModel::submitInterviewAnswer,
                                    onBack = { viewModel.navigateBack() }
                                )
                            }

                            AppDestination.StudyPlanner -> {
                                val skill by viewModel.skillLevel.collectAsStateWithLifecycle()
                                val role by viewModel.plannerRole.collectAsStateWithLifecycle()
                                val hours by viewModel.dailyHours.collectAsStateWithLifecycle()
                                val state by viewModel.studyPlanState.collectAsStateWithLifecycle()
                                val completed by viewModel.completedTaskIds.collectAsStateWithLifecycle()

                                StudyPlannerScreen(
                                    skillLevel = skill,
                                    selectedRole = role,
                                    dailyHours = hours,
                                    uiState = state,
                                    completedTaskIds = completed,
                                    isSampleMode = viewModel.isSampleMode,
                                    onSelectSkillLevel = viewModel::setSkillLevel,
                                    onSelectRole = viewModel::setPlannerRole,
                                    onSelectDailyHours = viewModel::setDailyHours,
                                    onGeneratePlan = viewModel::generateStudyPlan,
                                    onToggleTask = viewModel::toggleTaskComplete,
                                    onBack = { viewModel.navigateBack() }
                                )
                            }

                            AppDestination.CareerGuide -> {
                                val role by viewModel.selectedCareerRole.collectAsStateWithLifecycle()
                                val state by viewModel.careerGuideState.collectAsStateWithLifecycle()

                                CareerGuideScreen(
                                    selectedRole = role,
                                    uiState = state,
                                    isSampleMode = viewModel.isSampleMode,
                                    onSelectRole = viewModel::loadCareerGuide,
                                    onBack = { viewModel.navigateBack() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
