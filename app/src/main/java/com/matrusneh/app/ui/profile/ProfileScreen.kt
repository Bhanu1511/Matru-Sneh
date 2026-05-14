package com.matrusneh.app.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.matrusneh.app.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ProfileScreen(
    onBack: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val profile by viewModel.userProfile.collectAsState()
    val allKicks by viewModel.allKickCount.collectAsState()
    val todayKicks by viewModel.todayKickCount.collectAsState()
    val checkups by viewModel.allCheckups.collectAsState()
    val dangerLogs by viewModel.allDangerLogs.collectAsState()
    val weights by viewModel.allWeights.collectAsState()
    val bpLogs by viewModel.allBpLogs.collectAsState()
    val daysUsing by viewModel.daysUsingApp.collectAsState()

    val eddStr = profile?.expectedDeliveryDate?.let { edd ->
        if (edd > 0) SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH).format(Date(edd))
        else "Not set"
    } ?: "Not set"

    val daysLeft = profile?.expectedDeliveryDate?.let { edd ->
        val diff = edd - System.currentTimeMillis()
        if (diff > 0) (diff / (1000 * 60 * 60 * 24)).toInt() else 0
    } ?: 0

    val weeksPregnant = profile?.expectedDeliveryDate?.let { edd ->
        val diff = edd - System.currentTimeMillis()
        val daysLeftVal = if (diff > 0) diff / (1000 * 60 * 60 * 24) else 0
        val daysPregnant = 280 - daysLeftVal
        if (daysPregnant > 0) (daysPregnant / 7).toInt() else 0
    } ?: 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .verticalScroll(rememberScrollState())
    ) {
        // Hero header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFC2185B), PinkPrimary, Color(0xFFF8BBD9))
                    )
                )
                .padding(start = 20.dp, end = 20.dp, top = 52.dp, bottom = 32.dp)
        ) {
            Column {
                TextButton(onClick = onBack) {
                    Text("← ಹಿಂದೆ", color = Color.White, fontSize = 14.sp)
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Avatar circle
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.25f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🤰", fontSize = 36.sp)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = profile?.motherName ?: "ತಾಯಿ",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Gravida ${profile?.gravida ?: 1} · Para ${profile?.para ?: 0}",
                            fontSize = 13.sp,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.White.copy(alpha = 0.2f))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                "$weeksPregnant ವಾರ · $daysLeft days left",
                                fontSize = 12.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Quick stats row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    QuickStat("📱", "$daysUsing", "ದಿನ\nDays used")
                    QuickStat("👶", "$allKicks", "ಒದೆತ\nTotal kicks")
                    QuickStat("📅", "${checkups.size}", "ತಪಾಸಣೆ\nCheckups")
                    QuickStat("⚖️", "${weights.size}", "ತೂಕ\nWeight logs")
                }
            }
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // EDD card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SectionHeader("📋", "ಮೂಲ ಮಾಹಿತಿ · Basic Info")
                    Spacer(modifier = Modifier.height(12.dp))
                    InfoRow("ನಿರೀಕ್ಷಿತ ಹೆರಿಗೆ", "Expected Delivery", eddStr)
                    HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                    InfoRow("ಗ್ರಾವಿಡಾ", "Gravida", "${profile?.gravida ?: 1}")
                    HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                    InfoRow("ಪಾರಾ", "Para", "${profile?.para ?: 0}")
                    if (profile?.ashaWorkerPhone?.isNotBlank() == true) {
                        HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                        InfoRow("ASHA ಫೋನ್", "ASHA Phone", profile!!.ashaWorkerPhone)
                    }
                }
            }

            // Pregnancy progress
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SectionHeader("🤰", "ಗರ್ಭಾವಸ್ಥೆ ಪ್ರಗತಿ · Pregnancy Progress")
                    Spacer(modifier = Modifier.height(16.dp))
                    LinearProgressIndicator(
                        progress = { weeksPregnant / 40f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(12.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        color = PinkPrimary,
                        trackColor = PinkLight
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("ವಾರ 1", fontSize = 11.sp, color = TextHint)
                        Text(
                            "ವಾರ $weeksPregnant / 40",
                            fontSize = 12.sp,
                            color = PinkPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text("ವಾರ 40", fontSize = 11.sp, color = TextHint)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    val trimester = when {
                        weeksPregnant <= 12 -> Triple("1ನೇ ತ್ರೈಮಾಸಿಕ", "First Trimester", SuccessGreen)
                        weeksPregnant <= 26 -> Triple("2ನೇ ತ್ರೈಮಾಸಿಕ", "Second Trimester", BlueMedium)
                        else -> Triple("3ನೇ ತ್ರೈಮಾಸಿಕ", "Third Trimester", PinkPrimary)
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(trimester.third.copy(alpha = 0.1f))
                            .padding(12.dp)
                            .fillMaxWidth()
                    ) {
                        Text(
                            "${trimester.first} · ${trimester.second}",
                            fontSize = 13.sp,
                            color = trimester.third,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // Kick history summary
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SectionHeader("👶", "ಒದೆತ ಸಾರಾಂಶ · Kick Summary")
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        SummaryBox(
                            "$allKicks",
                            "ಒಟ್ಟು\nTotal",
                            PinkPrimary
                        )
                        SummaryBox(
                            "$todayKicks",
                            "ಇಂದು\nToday",
                            BlueMedium
                        )
                        SummaryBox(
                            if (todayKicks >= 10) "✓" else "${10 - todayKicks} ಬೇಕು",
                            "ಗುರಿ\nGoal",
                            if (todayKicks >= 10) SuccessGreen else WarningAmber
                        )
                    }
                }
            }

            // Weight history
            if (weights.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        SectionHeader("⚖️", "ತೂಕದ ಇತಿಹಾಸ · Weight History")
                        Spacer(modifier = Modifier.height(12.dp))

                        // Mini weight chart bars
                        if (weights.size > 1) {
                            val maxWeight = weights.maxOf { it.weightKg }
                            val minWeight = weights.minOf { it.weightKg }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(80.dp),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                weights.takeLast(7).forEach { log ->
                                    val fraction = if (maxWeight > minWeight)
                                        (log.weightKg - minWeight) / (maxWeight - minWeight)
                                    else 0.8f
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            "${log.weightKg}",
                                            fontSize = 8.sp,
                                            color = TextHint
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth(0.6f)
                                                .fillMaxHeight(0.3f + fraction * 0.7f)
                                                .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                                .background(
                                                    Brush.verticalGradient(
                                                        listOf(Color(0xFF00897B), Color(0xFF004D40))
                                                    )
                                                )
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }

                        weights.take(3).forEach { log ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF00897B))
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    "${log.weightKg} kg",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF00897B),
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH)
                                        .format(Date(log.loggedAt)),
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                            HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                        }
                    }
                }
            }

            // BP history
            if (bpLogs.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        SectionHeader("🩺", "ರಕ್ತದೊತ್ತಡ ಇತಿಹಾಸ · BP History")
                        Spacer(modifier = Modifier.height(12.dp))
                        bpLogs.take(3).forEach { log ->
                            val isHigh = log.systolic >= 140 || log.diastolic >= 90
                            val color = if (isHigh) DangerRed else SuccessGreen
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(color)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        "${log.systolic}/${log.diastolic} mmHg",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = color
                                    )
                                    Text(
                                        if (isHigh) "High BP ⚠" else "Normal ✓",
                                        fontSize = 11.sp,
                                        color = color
                                    )
                                }
                                Text(
                                    SimpleDateFormat("dd MMM", Locale.ENGLISH)
                                        .format(Date(log.loggedAt)),
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                            HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                        }
                    }
                }
            }

            // Danger sign logs
            if (dangerLogs.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = DangerRed.copy(alpha = 0.04f)
                    ),
                    elevation = CardDefaults.cardElevation(0.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        SectionHeader("🚨", "ಅಪಾಯದ ದಾಖಲೆಗಳು · Danger Sign Logs")
                        Spacer(modifier = Modifier.height(12.dp))
                        dangerLogs.take(3).forEach { log ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("⚠️", fontSize = 16.sp)
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    log.symptom,
                                    fontSize = 13.sp,
                                    color = DangerRed,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    SimpleDateFormat("dd MMM", Locale.ENGLISH)
                                        .format(Date(log.loggedAt)),
                                    fontSize = 11.sp,
                                    color = TextSecondary
                                )
                            }
                            HorizontalDivider(
                                color = DangerRed.copy(alpha = 0.1f),
                                thickness = 0.5.dp
                            )
                        }
                    }
                }
            }

            // Checkups
            if (checkups.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        SectionHeader("📅", "ಮುಂಬರುವ ತಪಾಸಣೆ · Upcoming Checkups")
                        Spacer(modifier = Modifier.height(12.dp))
                        checkups.take(3).forEach { checkup ->
                            val daysUntil = ((checkup.scheduledDate - System.currentTimeMillis()) /
                                    (1000 * 60 * 60 * 24)).toInt()
                            val isUrgent = daysUntil <= 3
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(
                                            if (isUrgent) DangerRed.copy(alpha = 0.1f)
                                            else BlueMedium.copy(alpha = 0.1f)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        "$daysUntil",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isUrgent) DangerRed else BlueMedium
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        checkup.title,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = TextPrimary
                                    )
                                    Text(
                                        SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH)
                                            .format(Date(checkup.scheduledDate)),
                                        fontSize = 12.sp,
                                        color = TextSecondary
                                    )
                                }
                                if (isUrgent) Text("⚠️", fontSize = 16.sp)
                            }
                            HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                        }
                    }
                }
            }

            // App usage stats
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = PinkPrimary.copy(alpha = 0.05f)
                ),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🌟", fontSize = 32.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "ಮಾತೃ-ಸ್ನೇಹ ಬಳಸಿದ $daysUsing ದಿನಗಳು",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = PinkPrimary,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        "$daysUsing days of healthy pregnancy tracking",
                        fontSize = 13.sp,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun QuickStat(emoji: String, value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(emoji, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            value,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            label,
            fontSize = 9.sp,
            color = Color.White.copy(alpha = 0.8f),
            textAlign = TextAlign.Center,
            lineHeight = 12.sp
        )
    }
}

@Composable
fun SectionHeader(emoji: String, title: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(emoji, fontSize = 18.sp)
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            title,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )
    }
}

@Composable
fun InfoRow(labelKn: String, labelEn: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(labelKn, fontSize = 13.sp, color = TextPrimary, fontWeight = FontWeight.Medium)
            Text(labelEn, fontSize = 11.sp, color = TextSecondary)
        }
        Text(
            value,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = PinkPrimary
        )
    }
}

@Composable
fun SummaryBox(value: String, label: String, color: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(color.copy(alpha = 0.08f))
            .padding(16.dp)
    ) {
        Text(
            value,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            label,
            fontSize = 10.sp,
            color = TextSecondary,
            textAlign = TextAlign.Center,
            lineHeight = 14.sp
        )
    }
}