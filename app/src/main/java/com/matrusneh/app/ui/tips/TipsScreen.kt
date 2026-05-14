package com.matrusneh.app.ui.tips

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.matrusneh.app.ui.theme.*
import kotlinx.coroutines.launch

data class PregnancyTip(
    val emoji: String,
    val titleKannada: String,
    val titleEnglish: String,
    val descKannada: String,
    val descEnglish: String,
    val color: Color
)

val pregnancyTips = listOf(
    PregnancyTip(
        "🧘", "ವಿಶ್ರಾಂತಿ", "Rest Well",
        "ದಿನಕ್ಕೆ 8-9 ಗಂಟೆ ನಿದ್ರೆ ಮಾಡಿ. ಎಡ ಭಾಗದಲ್ಲಿ ಮಲಗಿ ರಕ್ತ ಸಂಚಾರ ಸುಧಾರಿಸಿ.",
        "Sleep 8-9 hours daily. Sleep on your left side to improve blood circulation to the baby.",
        Color(0xFF6A1B9A)
    ),
    PregnancyTip(
        "🥗", "ಪೋಷಕ ಆಹಾರ", "Eat Nutritiously",
        "ಐರನ್ ಮತ್ತು ಫೋಲಿಕ್ ಆಸಿಡ್ ಹೊಂದಿರುವ ಆಹಾರ ತಿನ್ನಿ. ರಾಗಿ, ಸೊಪ್ಪು, ಬೇಳೆ ಉತ್ತಮ.",
        "Eat iron and folic acid rich foods. Ragi, leafy greens, and pulses are excellent choices.",
        Color(0xFF2E7D32)
    ),
    PregnancyTip(
        "🚶", "ವ್ಯಾಯಾಮ", "Stay Active",
        "ದಿನಕ್ಕೆ 30 ನಿಮಿಷ ನಡಿಗೆ ಮಾಡಿ. ಇದು ಹೆರಿಗೆ ನೋವು ಕಡಿಮೆ ಮಾಡಲು ಸಹಾಯ ಮಾಡುತ್ತದೆ.",
        "Walk 30 minutes daily. This helps reduce labor pain and keeps you healthy.",
        Color(0xFF00897B)
    ),
    PregnancyTip(
        "💊", "ಮಾತ್ರೆಗಳು", "Take Your Vitamins",
        "ಡಾಕ್ಟರ್ ನೀಡಿದ ಮಾತ್ರೆಗಳನ್ನು ನಿಯಮಿತವಾಗಿ ತೆಗೆದುಕೊಳ್ಳಿ. ಐರನ್ ಮತ್ತು ಕ್ಯಾಲ್ಸಿಯಂ ಅಗತ್ಯ.",
        "Take prescribed vitamins regularly. Iron and calcium are essential for mother and baby.",
        Color(0xFF1565C0)
    ),
    PregnancyTip(
        "🧹", "ಸ್ವಚ್ಛತೆ", "Stay Clean",
        "ಪ್ರತಿದಿನ ಸ್ನಾನ ಮಾಡಿ. ಕೈಗಳನ್ನು ಸ್ಯಾನಿಟೈಸ್ ಮಾಡಿ ಸೋಂಕು ತಡೆಯಿರಿ.",
        "Bathe daily and sanitize hands regularly to prevent infections during pregnancy.",
        Color(0xFFE65100)
    ),
    PregnancyTip(
        "😊", "ಮಾನಸಿಕ ಆರೋಗ್ಯ", "Mental Wellness",
        "ಚಿಂತೆ ಮಾಡಬೇಡಿ. ಕುಟುಂಬದೊಂದಿಗೆ ಮಾತನಾಡಿ. ಸಂತೋಷದಿಂದ ಇರಿ.",
        "Don't stress. Talk to family and friends. A happy mother means a healthy baby.",
        Color(0xFFAD1457)
    ),
    PregnancyTip(
        "🏥", "ತಪಾಸಣೆ", "Regular Checkups",
        "ತಿಂಗಳಿಗೊಮ್ಮೆ PHC ತಪಾಸಣೆ ಮಾಡಿಸಿ. ASHA ಕಾರ್ಯಕರ್ತೆ ಸಹಾಯ ಪಡೆಯಿರಿ.",
        "Visit PHC monthly for checkups. Your ASHA worker is there to help you.",
        Color(0xFF00838F)
    ),
    PregnancyTip(
        "🚭", "ತಂಬಾಕು ಬೇಡ", "Avoid Tobacco",
        "ಧೂಮಪಾನ ಮತ್ತು ಮದ್ಯಪಾನ ಮಾಡಬೇಡಿ. ಇದು ಮಗುವಿಗೆ ಹಾನಿಕರ.",
        "Avoid smoking and alcohol completely. They are very harmful to your baby's development.",
        Color(0xFFC62828)
    )
)

@Composable
fun TipsScreen(onBack: () -> Unit) {
    var currentTipIndex by remember { mutableIntStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    val rotation = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val currentTip = pregnancyTips[currentTipIndex]

    fun flipCard() {
        scope.launch {
            rotation.animateTo(90f, tween(150))
            isFlipped = !isFlipped
            rotation.animateTo(0f, tween(150))
        }
    }

    fun goToTip(index: Int) {
        currentTipIndex = index
        isFlipped = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFF1B5E20), Color(0xFF00897B))
                    )
                )
                .padding(start = 20.dp, end = 20.dp, top = 52.dp, bottom = 24.dp)
        ) {
            Column {
                TextButton(onClick = onBack) {
                    Text("← ಹಿಂದೆ", color = Color.White, fontSize = 14.sp)
                }
                Text(
                    "ಆರೋಗ್ಯ ಸಲಹೆಗಳು",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    "Pregnancy Tips · Tap card to flip",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }

        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Tip counter
            Text(
                "${currentTipIndex + 1} / ${pregnancyTips.size}",
                fontSize = 13.sp,
                color = TextSecondary
            )

            // Flip card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .graphicsLayer { rotationY = rotation.value }
                    .clip(RoundedCornerShape(24.dp))
                    .background(currentTip.color)
                    .clickable { flipCard() },
                contentAlignment = Alignment.Center
            ) {
                if (!isFlipped) {
                    // Front — Kannada
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Text(currentTip.emoji, fontSize = 64.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            currentTip.titleKannada,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            currentTip.descKannada,
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.9f),
                            textAlign = TextAlign.Center,
                            lineHeight = 22.sp
                        )
                    }
                } else {
                    // Back — English
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Text(currentTip.emoji, fontSize = 48.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            currentTip.titleEnglish,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            currentTip.descEnglish,
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.9f),
                            textAlign = TextAlign.Center,
                            lineHeight = 22.sp
                        )
                    }
                }

                Text(
                    "↩ ತಿರುಗಿಸಿ · Tap to flip",
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.6f),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 12.dp)
                )
            }

            // Navigation buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        if (currentTipIndex > 0) goToTip(currentTipIndex - 1)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    enabled = currentTipIndex > 0
                ) {
                    Text("← ಹಿಂದಿನ · Previous")
                }
                Button(
                    onClick = {
                        if (currentTipIndex < pregnancyTips.size - 1)
                            goToTip(currentTipIndex + 1)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF00897B)
                    ),
                    enabled = currentTipIndex < pregnancyTips.size - 1
                ) {
                    Text("ಮುಂದಿನ · Next →", color = Color.White)
                }
            }

            // All tips grid
            Text(
                "ಎಲ್ಲಾ ಸಲಹೆಗಳು · All Tips",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                modifier = Modifier.align(Alignment.Start)
            )

            val tipRows = pregnancyTips.chunked(4)
            tipRows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    row.forEach { tip ->
                        val globalIndex = pregnancyTips.indexOf(tip)
                        val isActive = globalIndex == currentTipIndex
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (isActive) tip.color
                                    else tip.color.copy(alpha = 0.1f)
                                )
                                .clickable { goToTip(globalIndex) }
                                .padding(12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(tip.emoji, fontSize = 24.sp)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    tip.titleKannada,
                                    fontSize = 10.sp,
                                    color = if (isActive) Color.White
                                    else TextSecondary,
                                    textAlign = TextAlign.Center,
                                    fontWeight = if (isActive) FontWeight.Bold
                                    else FontWeight.Normal
                                )
                            }
                        }
                    }
                    repeat(4 - row.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}