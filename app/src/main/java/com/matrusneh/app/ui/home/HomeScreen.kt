package com.matrusneh.app.ui.home

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.matrusneh.app.R
import com.matrusneh.app.ui.theme.*
import java.util.Calendar
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    onKickCounter: () -> Unit = {},
    onNutrition: () -> Unit = {},
    onDangerSigns: () -> Unit = {},
    onCheckup: () -> Unit = {},
    onBabyGrowth: () -> Unit = {},
    onHealthTracking: () -> Unit = {},
    onContraction: () -> Unit = {},
    onWater: () -> Unit = {},
    onMood: () -> Unit = {},
    onTips: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val userProfile by viewModel.userProfile.collectAsState()
    val motherName = userProfile?.motherName?.ifBlank { "ತಾಯಿ" } ?: "ತಾಯಿ"

    val daysLeft = remember(userProfile) {
        userProfile?.expectedDeliveryDate?.let { edd ->
            val diff = edd - System.currentTimeMillis()
            if (diff > 0) (diff / (1000 * 60 * 60 * 24)).toInt() else 0
        } ?: 0
    }

    val weeksPregnant = remember(userProfile) {
        userProfile?.expectedDeliveryDate?.let { edd ->
            val diff = edd - System.currentTimeMillis()
            val dl = if (diff > 0) diff / (1000 * 60 * 60 * 24) else 0
            val dp = 280 - dl
            if (dp > 0) (dp / 7).toInt() else 0
        } ?: 0
    }

    val progressFraction = (weeksPregnant / 40f).coerceIn(0f, 1f)

    val greeting = when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
        in 0..11 -> "ಶುಭೋದಯ 🌅"
        in 12..17 -> "ಶುಭ ಮಧ್ಯಾಹ್ನ ☀️"
        else -> "ಶುಭ ಸಂಜೆ 🌙"
    }

    // Pulse animation
    val pulse = remember { Animatable(1f) }
    LaunchedEffect(Unit) {
        pulse.animateTo(
            1.08f,
            animationSpec = infiniteRepeatable(
                tween(1200, easing = EaseInOut),
                RepeatMode.Reverse
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F0FB))
            .verticalScroll(rememberScrollState())
    ) {
        // ── Hero Header ──
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
        ) {
            // Gradient background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFF6A1B9A),
                                Color(0xFFAD1457),
                                Color(0xFFF8F0FB)
                            )
                        )
                    )
            )

            // Decorative circles
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 50.dp, y = (-30).dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.06f))
            )
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 20.dp, y = 40.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.05f))
            )
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .align(Alignment.TopStart)
                    .offset(x = (-20).dp, y = 100.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.04f))
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 20.dp, end = 20.dp, top = 52.dp)
            ) {
                // Top row with logo
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            greeting,
                            fontSize = 13.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            motherName,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Logo circle
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.logo_matrusneh),
                                contentDescription = "Matru-Sneh Logo",
                                modifier = Modifier.size(38.dp),
                                contentScale = ContentScale.Fit
                            )
                        }
                        // Bell
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.15f))
                                .clickable { },
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🔔", fontSize = 20.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Pregnancy progress card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White.copy(alpha = 0.15f))
                        .padding(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .scale(pulse.value)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🤰", fontSize = 28.sp)
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    "$weeksPregnant ನೇ ವಾರ",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    "$daysLeft days left",
                                    fontSize = 13.sp,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(Color.White.copy(alpha = 0.3f))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(progressFraction)
                                        .fillMaxHeight()
                                        .clip(RoundedCornerShape(3.dp))
                                        .background(Color.White)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                "Week $weeksPregnant of 40 · ${(progressFraction * 100).toInt()}% complete",
                                fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }
        }

        // ── Body ──
        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            // Danger alert banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(0xFFFFEBEE), Color(0xFFFCE4EC))
                        )
                    )
                    .clickable { onDangerSigns() }
                    .padding(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(DangerRed.copy(alpha = 0.12f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🚨", fontSize = 20.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "ಅಪಾಯದ ಸಂಕೇತಗಳು",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = DangerRed
                        )
                        Text(
                            "Tap to check danger signs",
                            fontSize = 12.sp,
                            color = DangerRed.copy(alpha = 0.7f)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(DangerRed.copy(alpha = 0.1f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "›",
                            fontSize = 18.sp,
                            color = DangerRed,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Kick Counter Hero Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFF6A1B9A), Color(0xFFAD1457))
                        )
                    )
                    .clickable { onKickCounter() }
                    .padding(20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "ಭ್ರೂಣ ಚಲನೆ",
                            fontSize = 13.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            "Kick Counter",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "0",
                                fontSize = 40.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    "kicks today",
                                    fontSize = 12.sp,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                                Text(
                                    "Goal: 10",
                                    fontSize = 11.sp,
                                    color = Color.White.copy(alpha = 0.6f)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.8f)
                                .height(4.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(Color.White.copy(alpha = 0.3f))
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👶", fontSize = 40.sp)
                    }
                }
            }

            // Section label
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(4.dp, 20.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(PinkPrimary)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "ತ್ವರಿತ ಪ್ರವೇಶ · Quick Access",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            }

            // Feature grid
            val features = listOf(
                FeatureItem("🥗", "ಆಹಾರ ಪಟ್ಟಿ", "Nutrition", Color(0xFF7B1FA2), onNutrition),
                FeatureItem("📅", "ತಪಾಸಣೆ", "Checkup", Color(0xFF1565C0), onCheckup),
                FeatureItem("🌱", "ಬೆಳವಣಿಗೆ", "Baby Growth", Color(0xFF2E7D32), onBabyGrowth),
                FeatureItem("🩺", "ಆರೋಗ್ಯ", "Weight & BP", Color(0xFF00695C), onHealthTracking),
                FeatureItem("⏱️", "ವೇದನೆ", "Contractions", Color(0xFFAD1457), onContraction),
                FeatureItem("💧", "ನೀರು", "Water", Color(0xFF0277BD), onWater),
                FeatureItem("😊", "ಮನಸ್ಥಿತಿ", "Mood", Color(0xFFE65100), onMood),
                FeatureItem("💡", "ಸಲಹೆ", "Tips", Color(0xFF558B2F), onTips)
            )

            val rows = features.chunked(4)
            rows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    row.forEach { feature ->
                        FeatureButton(
                            modifier = Modifier.weight(1f),
                            feature = feature
                        )
                    }
                    repeat(4 - row.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            // Daily tip banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(0xFF1B5E20), Color(0xFF2E7D32))
                        )
                    )
                    .clickable { onTips() }
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("💡", fontSize = 28.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "ಇಂದಿನ ಸಲಹೆ · Tip of the day",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            "ದಿನಕ್ಕೆ 8 ಗ್ಲಾಸ್ ನೀರು ಕುಡಿಯಿರಿ · Drink 8 glasses of water daily",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White
                        )
                    }
                    Text("›", fontSize = 20.sp, color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

data class FeatureItem(
    val emoji: String,
    val labelKn: String,
    val labelEn: String,
    val color: Color,
    val onClick: () -> Unit
)

@Composable
fun FeatureButton(
    modifier: Modifier = Modifier,
    feature: FeatureItem
) {
    val scale = remember { Animatable(1f) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier
            .scale(scale.value)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .clickable {
                scope.launch {
                    scale.animateTo(0.92f, tween(80))
                    scale.animateTo(1f, tween(80))
                    feature.onClick()
                }
            }
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(feature.color.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Text(feature.emoji, fontSize = 24.sp)
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            feature.labelKn,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = feature.color,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
        Text(
            feature.labelEn,
            fontSize = 9.sp,
            color = TextSecondary,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
    }
}