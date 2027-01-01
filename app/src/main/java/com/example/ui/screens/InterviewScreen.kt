package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import com.example.data.InterviewFeedback
import com.example.data.InterviewQuestion
import com.example.data.InterviewType
import com.example.data.UiState
import com.example.ui.components.ErrorStateCard
import com.example.ui.components.InfoBadge
import com.example.ui.components.LoadingStateCard
import com.example.ui.components.PrimaryActionPill
import com.example.ui.components.SampleModeBanner
import com.example.ui.components.ScreenTopHeader
import com.example.ui.components.SectionCard
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.MintTeal
import com.example.ui.theme.MintTealContainer
import com.example.ui.theme.OnAmberContainer
import com.example.ui.theme.OnMintTealContainer

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InterviewScreen(
    interviewType: InterviewType,
    questionState: UiState<InterviewQuestion>,
    studentAnswer: String,
    feedbackState: UiState<InterviewFeedback>,
    isSampleMode: Boolean,
    onSelectType: (InterviewType) -> Unit,
    onAnswerChange: (String) -> Unit,
    onGenerateQuestion: () -> Unit,
    onSubmitAnswer: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        ScreenTopHeader(
            title = "Interview Coach",
            subtitle = "HR & Technical practice with answer feedback",
            showBackButton = true,
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
                .align(Alignment.CenterHorizontally),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (isSampleMode) {
                item { SampleModeBanner(compact = true) }
            }

            // HR / Technical Toggle
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    InterviewType.entries.forEach { type ->
                        val selected = type == interviewType
                        Surface(
                            onClick = { onSelectType(type) },
                            shape = RoundedCornerShape(12.dp),
                            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(
                                1.dp,
                                if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("interview_type_${type.name.lowercase()}")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${type.label} Round",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // Question Area
            item {
                when (questionState) {
                    is UiState.Idle -> Unit
                    is UiState.Loading -> LoadingStateCard(message = questionState.message)
                    is UiState.Error -> ErrorStateCard(
                        message = questionState.message,
                        onRetry = onGenerateQuestion
                    )
                    is UiState.Success -> {
                        val q = questionState.data
                        SectionCard {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    InfoBadge(label = q.category, icon = null)
                                    OutlinedButton(
                                        onClick = onGenerateQuestion,
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.testTag("interview_new_question_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Refresh,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("New Prompt")
                                    }
                                }

                                Text(
                                    text = q.prompt,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh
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
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = "Coach Hint: ${q.hint}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }

                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    q.sampleKeyPoints.forEach { point ->
                                        InfoBadge(
                                            label = point,
                                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                            icon = null
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Answer Composer
            if (questionState is UiState.Success) {
                item {
                    SectionCard {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(
                                text = "Your Answer",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                            OutlinedTextField(
                                value = studentAnswer,
                                onValueChange = onAnswerChange,
                                placeholder = {
                                    Text("Type how you would answer this in an interview (at least 1–2 sentences)…")
                                },
                                minLines = 4,
                                maxLines = 8,
                                shape = RoundedCornerShape(14.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("interview_answer_input")
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${studentAnswer.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }.size} words",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                PrimaryActionPill(
                                    text = "Get Feedback",
                                    icon = Icons.Rounded.AutoAwesome,
                                    onClick = onSubmitAnswer,
                                    testTag = "interview_submit_button"
                                )
                            }
                        }
                    }
                }
            }

            // Feedback State
            item {
                AnimatedVisibility(
                    visible = feedbackState !is UiState.Idle,
                    enter = fadeIn() + expandVertically()
                ) {
                    when (feedbackState) {
                        is UiState.Idle -> Unit
                        is UiState.Loading -> LoadingStateCard(message = feedbackState.message)
                        is UiState.Error -> ErrorStateCard(
                            message = feedbackState.message,
                            onRetry = onSubmitAnswer
                        )
                        is UiState.Success -> FeedbackResultCard(feedback = feedbackState.data)
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun FeedbackResultCard(feedback: InterviewFeedback) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Score Header
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("interview_feedback_card"),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
        ) {
            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(62.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${feedback.scoreOutOfTen}/10",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    InfoBadge(
                        label = "Sample Evaluation",
                        containerColor = AmberContainer,
                        contentColor = OnAmberContainer,
                        icon = null
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = feedback.verdict,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Strengths
        SectionCard {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = MintTeal,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "What Worked Well",
                        style = MaterialTheme.typography.titleMedium,
                        color = OnMintTealContainer,
                        fontWeight = FontWeight.Bold
                    )
                }
                feedback.strengths.forEach { item ->
                    Text(
                        text = "• $item",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        // Improvements
        if (feedback.improvements.isNotEmpty()) {
            SectionCard {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.TrendingUp,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "How to Strengthen It",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    feedback.improvements.forEach { item ->
                        Text(
                            text = "• $item",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Model Answer
        SectionCard(containerColor = MintTealContainer.copy(alpha = 0.28f)) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Sample Strong Answer",
                    style = MaterialTheme.typography.titleMedium,
                    color = OnMintTealContainer,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = feedback.modelAnswer,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
