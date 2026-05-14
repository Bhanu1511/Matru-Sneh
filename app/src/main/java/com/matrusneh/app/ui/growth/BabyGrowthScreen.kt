package com.matrusneh.app.ui.growth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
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
import com.matrusneh.app.ui.theme.*

@Composable
fun BabyGrowthScreen(
    currentWeek: Int = 28,
    onBack: () -> Unit
) {
    val currentGrowth = getGrowthForWeek(currentWeek)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .verticalScroll(rememberScrollState())
    ) {
        // Gradient header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFF6A1B9A), Color(0xFFE91E8C))
                    )
                )
                .padding(start = 20.dp, end = 20.dp, top = 52.dp, bottom = 24.dp)
        ) {
            Column {
                TextButton(onClick = onBack) {
                    Text("← ಹಿಂದೆ", color = Color.White, fontSize = 14.sp)
                }
                Text(
                    text = "ಮಗುವಿನ ಬೆಳವಣಿಗೆ",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Baby Growth · Week $currentWeek",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Current week big card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = currentGrowth.emoji,
                        fontSize = 80.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "${currentGrowth.week} ನೇ ವಾರ · Week ${currentGrowth.week}",
                        fontSize = 14.sp,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = currentGrowth.sizeKannada,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = currentGrowth.sizeEnglish,
                        fontSize = 14.sp,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Weight chip
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(PinkLight)
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("⚖️", fontSize = 16.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${currentGrowth.weightKannada} · ${currentGrowth.weightEnglish}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = PinkDark
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = DividerColor)
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = currentGrowth.descriptionKannada,
                        fontSize = 15.sp,
                        color = TextPrimary,
                        textAlign = TextAlign.Center,
                        lineHeight = 24.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = currentGrowth.descriptionEnglish,
                        fontSize = 13.sp,
                        color = TextSecondary,
                        textAlign = TextAlign.Center,
                        lineHeight = 20.sp
                    )
                }
            }

            // Progress through pregnancy
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "ಗರ್ಭಾವಸ್ಥೆ ಪ್ರಗತಿ · Pregnancy Progress",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LinearProgressIndicator(
                        progress = { currentWeek / 40f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp)),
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
                            "ವಾರ $currentWeek / 40",
                            fontSize = 11.sp,
                            color = PinkPrimary,
                            fontWeight = FontWeight.Medium
                        )
                        Text("ವಾರ 40", fontSize = 11.sp, color = TextHint)
                    }
                }
            }

            // Trimester info
            val trimester = when {
                currentWeek <= 12 -> Triple("1ನೇ ತ್ರೈಮಾಸಿಕ", "First Trimester", Color(0xFF4CAF50))
                currentWeek <= 26 -> Triple("2ನೇ ತ್ರೈಮಾಸಿಕ", "Second Trimester", Color(0xFF2196F3))
                else -> Triple("3ನೇ ತ್ರೈಮಾಸಿಕ", "Third Trimester", Color(0xFFE91E8C))
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = trimester.third.copy(alpha = 0.08f)
                ),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(trimester.third.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🤰", fontSize = 24.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = trimester.first,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = trimester.third
                        )
                        Text(
                            text = trimester.second,
                            fontSize = 13.sp,
                            color = TextSecondary
                        )
                    }
                }
            }

            // All weeks timeline
            Text(
                text = "ಎಲ್ಲಾ ವಾರಗಳು · All Weeks",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )

            babyGrowthData.forEach { growth ->
                val isCurrentWeek = growth.week == currentGrowth.week
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCurrentWeek) PinkLight else CardWhite
                    ),
                    elevation = CardDefaults.cardElevation(if (isCurrentWeek) 0.dp else 1.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(growth.emoji, fontSize = 32.sp)
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "ವಾರ ${growth.week} · Week ${growth.week}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isCurrentWeek) PinkDark else TextPrimary
                            )
                            Text(
                                text = growth.sizeEnglish,
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                            Text(
                                text = growth.weightEnglish,
                                fontSize = 11.sp,
                                color = TextHint
                            )
                        }
                        if (isCurrentWeek) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(PinkPrimary)
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    "ಈಗ",
                                    fontSize = 11.sp,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}