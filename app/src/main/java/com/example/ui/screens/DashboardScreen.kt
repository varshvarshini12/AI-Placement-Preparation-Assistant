package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AppDestination
import com.example.data.PlacementStats
import com.example.ui.components.InfoBadge
import com.example.ui.components.SampleModeBanner
import com.example.ui.theme.CeruleanSky
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.GlacierContainer
import com.example.ui.theme.IceBlueContainer
import com.example.ui.theme.MintTeal
import com.example.ui.theme.MintTealContainer
import com.example.ui.theme.OnGlacierContainer
import com.example.ui.theme.OnIceBlueContainer
import com.example.ui.theme.OnMintTealContainer
import com.example.ui.theme.RoyalBlue

private data class FeatureCardSpec(
    val destination: AppDestination,
    val title: String,
    val subtitle: String,
    val tag: String,
    val icon: ImageVector,
    val iconBg: Color,
    val iconTint: Color,
    val testTag: String
)

@Composable
fun DashboardScreen(
    stats: PlacementStats,
    isSampleMode: Boolean,
    onNavigate: (AppDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    val features = listOf(
        FeatureCardSpec(
            destination = AppDestination.Aptitude,
            title = "Aptitude Assistant",
            subtitle = "MCQs in Easy, Medium & Hard levels with instant explanations.",
            tag = "Quant • Logic • Verbal",
            icon = Icons.Rounded.Calculate,
            iconBg = IceBlueContainer,
            iconTint = OnIceBlueContainer,
            testTag = "feature_card_aptitude"
        ),
        FeatureCardSpec(
            destination = AppDestination.Coding,
            title = "Coding Assistant",
            subtitle = "Step-by-step beginner logic & examples in C, Python & Java.",
            tag = "C • Python • Java",
            icon = Icons.Rounded.Code,
            iconBg = GlacierContainer,
            iconTint = OnGlacierContainer,
            testTag = "feature_card_coding"
        ),
        FeatureCardSpec(
            destination = AppDestination.Interview,
            title = "Interview Coach",
            subtitle = "Practice HR & technical questions with structured answer feedback.",
            tag = "HR • Technical • STAR",
            icon = Icons.Rounded.RecordVoiceOver,
            iconBg = MintTealContainer,
            iconTint = OnMintTealContainer,
            testTag = "feature_card_interview"
        ),
        FeatureCardSpec(
            destination = AppDestination.StudyPlanner,
            title = "Study Planner",
            subtitle = "Generate a tailored 7-day placement prep timetable by role & level.",
            tag = "Weekly Timetable",
            icon = Icons.Rounded.CalendarMonth,
            iconBg = IceBlueContainer,
            iconTint = RoyalBlue,
            testTag = "feature_card_planner"
        ),
        FeatureCardSpec(
            destination = AppDestination.CareerGuide,
            title = "Career Guide",
            subtitle = "Skill roadmaps for Data Analyst, SDE, AI/ML & Data Scientist.",
            tag = "4 Career Tracks",
            icon = Icons.Rounded.Explore,
            iconBg = GlacierContainer,
            iconTint = CeruleanSky,
            testTag = "feature_card_career"
        )
    )

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 600.dp

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 920.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Brand Bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    Brush.linearGradient(
                                        listOf(RoyalBlue, CeruleanSky)
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.School,
                                contentDescription = stringResource(R.string.app_name),
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Column {
                            Text(
                                text = stringResource(R.string.app_name),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = stringResource(R.string.tagline),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    InfoBadge(
                        label = if (isSampleMode) "Sample Mode" else "Gemini Live",
                        containerColor = if (isSampleMode) MaterialTheme.colorScheme.surfaceVariant else IceBlueContainer,
                        contentColor = if (isSampleMode) MaterialTheme.colorScheme.onSurfaceVariant else RoyalBlue
                    )
                }
            }

            // Hero Banner
            item {
                DashboardHeroBanner(
                    onStartPractice = { onNavigate(AppDestination.Aptitude) }
                )
            }

            // Firebase Notice Banner (when in sample mode)
            if (isSampleMode) {
                item {
                    SampleModeBanner(compact = false)
                }
            }

            // Session Progress Metrics Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val accuracy = if (stats.aptitudeAnswered > 0) {
                        "${(stats.aptitudeCorrect * 100) / stats.aptitudeAnswered}%"
                    } else "—"
                    QuickMetricTile(
                        label = "Aptitude",
                        value = if (stats.aptitudeAnswered > 0) "${stats.aptitudeCorrect}/${stats.aptitudeAnswered}" else "0",
                        sub = accuracy,
                        accent = RoyalBlue,
                        modifier = Modifier.weight(1f)
                    )
                    QuickMetricTile(
                        label = "Coding",
                        value = "${stats.codingLessonsViewed}",
                        sub = "guides",
                        accent = CeruleanSky,
                        modifier = Modifier.weight(1f)
                    )
                    QuickMetricTile(
                        label = "Interviews",
                        value = "${stats.interviewAttempts}",
                        sub = "reviewed",
                        accent = MintTeal,
                        modifier = Modifier.weight(1f)
                    )
                    QuickMetricTile(
                        label = "Plan",
                        value = "${stats.plannerTasksCompleted}/${stats.plannerTasksTotal}",
                        sub = "tasks",
                        accent = DeepNavy,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Section Title
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Placement Toolkit",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "5 Tools Ready",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Feature Cards (2-column grid on wide screens, stacked on compact phones)
            if (isWide) {
                items(
                    count = (features.size + 1) / 2,
                    key = { row -> row }
                ) { rowIndex ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        val first = features[rowIndex * 2]
                        FeatureDashboardCard(
                            spec = first,
                            onClick = { onNavigate(first.destination) },
                            modifier = Modifier.weight(1f)
                        )
                        val secondIndex = rowIndex * 2 + 1
                        if (secondIndex < features.size) {
                            val second = features[secondIndex]
                            FeatureDashboardCard(
                                spec = second,
                                onClick = { onNavigate(second.destination) },
                                modifier = Modifier.weight(1f)
                            )
                        } else {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            } else {
                items(
                    count = features.size,
                    key = { i -> features[i].destination.route }
                ) { index ->
                    val spec = features[index]
                    FeatureDashboardCard(
                        spec = spec,
                        onClick = { onNavigate(spec.destination) }
                    )
                }
            }

            // Bottom spacing
            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun DashboardHeroBanner(
    onStartPractice: () -> Unit
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_placement_hero_1798100365849)
    } else null

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(196.dp),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)),
        tonalElevation = 2.dp
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = R.drawable.img_placement_hero_1798100365849,
                contentDescription = "Campus placement preparation illustration",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            // Soft blue readability gradient on the left side
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colorStops = arrayOf(
                                0.0f to DeepNavy.copy(alpha = 0.90f),
                                0.56f to RoyalBlue.copy(alpha = 0.78f),
                                1.0f to RoyalBlue.copy(alpha = 0.12f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                InfoBadge(
                    label = "Campus Ready",
                    containerColor = Color.White.copy(alpha = 0.2f),
                    contentColor = Color.White,
                    icon = Icons.Rounded.AutoGraph
                )
                Column(modifier = Modifier.fillMaxWidth(0.76f)) {
                    Text(
                        text = "Ace Your Campus\nPlacements",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Daily aptitude, coding logic, mock interviews & career roadmaps in one place.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.92f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Surface(
                    onClick = onStartPractice,
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    modifier = Modifier.testTag("hero_start_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Start Practicing",
                            style = MaterialTheme.typography.labelLarge,
                            color = RoyalBlue,
                            fontWeight = FontWeight.Bold
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = RoyalBlue,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickMetricTile(
    label: String,
    value: String,
    sub: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = if (accent == DeepNavy) MaterialTheme.colorScheme.onSurface else accent,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = sub,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun FeatureDashboardCard(
    spec: FeatureCardSpec,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag(spec.testTag),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(15.dp))
                    .background(spec.iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = spec.icon,
                    contentDescription = null,
                    tint = spec.iconTint,
                    modifier = Modifier.size(26.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = spec.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = spec.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = spec.tag,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Open ${spec.title}",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}
