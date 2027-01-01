package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.unit.dp
import com.example.data.AptitudeQuestion
import com.example.data.AptitudeTopic
import com.example.data.DifficultyLevel
import com.example.data.PlacementStats
import com.example.data.UiState
import com.example.ui.components.ErrorStateCard
import com.example.ui.components.InfoBadge
import com.example.ui.components.LoadingStateCard
import com.example.ui.components.PrimaryActionPill
import com.example.ui.components.SampleModeBanner
import com.example.ui.components.ScreenTopHeader
import com.example.ui.components.SectionCard
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberWarning
import com.example.ui.theme.CrimsonContainer
import com.example.ui.theme.CrimsonError
import com.example.ui.theme.MintTeal
import com.example.ui.theme.MintTealContainer
import com.example.ui.theme.OnAmberContainer
import com.example.ui.theme.OnCrimsonContainer
import com.example.ui.theme.OnMintTealContainer

@Composable
fun AptitudeScreen(
    difficulty: DifficultyLevel,
    topic: AptitudeTopic,
    uiState: UiState<AptitudeQuestion>,
    selectedOptionIndex: Int?,
    stats: PlacementStats,
    isSampleMode: Boolean,
    onSelectDifficulty: (DifficultyLevel) -> Unit,
    onSelectTopic: (AptitudeTopic) -> Unit,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        ScreenTopHeader(
            title = "Aptitude Assistant",
            subtitle = "MCQs with step-by-step explanations",
            showBackButton = true,
            onBack = onBack,
            trailing = {
                InfoBadge(
                    label = "${stats.aptitudeCorrect}/${stats.aptitudeAnswered} Correct",
                    containerColor = MintTealContainer,
                    contentColor = OnMintTealContainer,
                    icon = Icons.Rounded.CheckCircle
                )
            }
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .align(Alignment.CenterHorizontally),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (isSampleMode) {
                item { SampleModeBanner(compact = true) }
            }

            // Difficulty Segmented Chips
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Difficulty Level",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        DifficultyLevel.entries.forEach { level ->
                            val selected = level == difficulty
                            Surface(
                                onClick = { onSelectDifficulty(level) },
                                shape = RoundedCornerShape(12.dp),
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    1.dp,
                                    if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("aptitude_diff_${level.name.lowercase()}")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = level.label,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Topic Filter Chips
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AptitudeTopic.entries.forEach { item ->
                        FilterChip(
                            selected = item == topic,
                            onClick = { onSelectTopic(item) },
                            label = { Text(item.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.testTag("aptitude_topic_${item.name.lowercase()}")
                        )
                    }
                }
            }

            // Main State Content
            item {
                when (uiState) {
                    is UiState.Idle -> {
                        PrimaryActionPill(
                            text = "Generate Question",
                            icon = Icons.Rounded.AutoAwesome,
                            onClick = onNextQuestion,
                            testTag = "aptitude_generate_btn",
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    is UiState.Loading -> {
                        LoadingStateCard(message = uiState.message)
                    }
                    is UiState.Error -> {
                        ErrorStateCard(
                            message = uiState.message,
                            onRetry = onNextQuestion
                        )
                    }
                    is UiState.Success -> {
                        AptitudeQuestionContent(
                            question = uiState.data,
                            selectedIndex = selectedOptionIndex,
                            onSelectOption = onSelectOption,
                            onNextQuestion = onNextQuestion
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun AptitudeQuestionContent(
    question: AptitudeQuestion,
    selectedIndex: Int?,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit
) {
    val answered = selectedIndex != null
    val optionLabels = listOf("A", "B", "C", "D")

    val diffColor = when (question.difficulty) {
        DifficultyLevel.EASY -> MintTealContainer to OnMintTealContainer
        DifficultyLevel.MEDIUM -> AmberContainer to OnAmberContainer
        DifficultyLevel.HARD -> CrimsonContainer to OnCrimsonContainer
    }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        SectionCard {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    InfoBadge(
                        label = question.topic.label,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        icon = null
                    )
                    InfoBadge(
                        label = question.difficulty.label,
                        containerColor = diffColor.first,
                        contentColor = diffColor.second,
                        icon = null
                    )
                }

                Text(
                    text = question.question,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    question.options.forEachIndexed { index, optionText ->
                        val isSelected = selectedIndex == index
                        val isCorrect = index == question.correctIndex

                        val bgColor: Color
                        val borderColor: Color
                        val badgeColor: Color
                        val badgeTextColor: Color

                        when {
                            !answered -> {
                                bgColor = MaterialTheme.colorScheme.surfaceContainerLow
                                borderColor = MaterialTheme.colorScheme.outlineVariant
                                badgeColor = MaterialTheme.colorScheme.primaryContainer
                                badgeTextColor = MaterialTheme.colorScheme.onPrimaryContainer
                            }
                            isCorrect -> {
                                bgColor = MintTealContainer.copy(alpha = 0.7f)
                                borderColor = MintTeal
                                badgeColor = MintTeal
                                badgeTextColor = Color.White
                            }
                            isSelected -> {
                                bgColor = CrimsonContainer.copy(alpha = 0.7f)
                                borderColor = CrimsonError
                                badgeColor = CrimsonError
                                badgeTextColor = Color.White
                            }
                            else -> {
                                bgColor = MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.5f)
                                borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                                badgeColor = MaterialTheme.colorScheme.surfaceVariant
                                badgeTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        }

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable(enabled = !answered) { onSelectOption(index) }
                                .testTag("aptitude_option_$index"),
                            shape = RoundedCornerShape(14.dp),
                            color = bgColor,
                            border = BorderStroke(if (answered && (isCorrect || isSelected)) 1.5.dp else 1.dp, borderColor)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(CircleShape)
                                        .background(badgeColor),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = optionLabels.getOrElse(index) { "${index + 1}" },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = badgeTextColor,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = optionText,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                if (answered && isCorrect) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Correct answer",
                                        tint = MintTeal,
                                        modifier = Modifier.size(22.dp)
                                    )
                                } else if (answered && isSelected) {
                                    Icon(
                                        imageVector = Icons.Rounded.Cancel,
                                        contentDescription = "Incorrect answer",
                                        tint = CrimsonError,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = answered,
            enter = fadeIn() + expandVertically()
        ) {
            val isCorrect = selectedIndex == question.correctIndex
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("aptitude_explanation_card"),
                shape = RoundedCornerShape(20.dp),
                color = if (isCorrect) MintTealContainer.copy(alpha = 0.4f) else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                border = BorderStroke(
                    1.dp,
                    if (isCorrect) MintTeal.copy(alpha = 0.4f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Lightbulb,
                            contentDescription = null,
                            tint = if (isCorrect) OnMintTealContainer else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = if (isCorrect) "Spot on! Explanation" else "Answer: ${question.options[question.correctIndex]}",
                            style = MaterialTheme.typography.titleMedium,
                            color = if (isCorrect) OnMintTealContainer else MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = question.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = null,
                                tint = AmberWarning,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Shortcut: ${question.shortcutTip}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        PrimaryActionPill(
            text = if (answered) "Next Question" else "Generate New Question",
            icon = Icons.Rounded.Refresh,
            onClick = onNextQuestion,
            testTag = "aptitude_next_button",
            modifier = Modifier.fillMaxWidth()
        )
    }
}
