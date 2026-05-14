package com.matrusneh.app.ui.kick

import androidx.compose.animation.core.*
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.matrusneh.app.ui.theme.*

@Composable
fun KickCounterScreen(
    onBack: () -> Unit,
    onHistory: () -> Unit = {},
    viewModel: KickViewModel = hiltViewModel()
) {
    val kickCount by viewModel.kickCount.collectAsState()
    val sessionActive by viewModel.sessionActive.collectAsState()
    val warningVisible by viewModel.warningVisible.collectAsState()

    // Pulse animation when session active
    val pulse = remember { Animatable(1f) }
    LaunchedEffect(sessionActive) {
        if (sessionActive) {
            pulse.animateTo(
                1.06f,
                infiniteRepeatable(tween(800, easing = EaseInOut), RepeatMode.Reverse)
            )
        } else {
            pulse.animateTo(1f, tween(300))
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F0FB))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(Purple, DeepPink, Color(0xFFF8F0FB))
                        )
                    )
                    .padding(start = 20.dp, end = 20.dp, top = 52.dp, bottom = 40.dp)
            ) {
                // Decorative circle
                Box(
                    modifier = Modifier
                        .size(150.dp)
                        .align(Alignment.TopEnd)
                        .offset(x = 40.dp, y = (-20).dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.06f))
                )
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        TextButton(onClick = onBack) {
                            Text("← ಹಿಂದೆ", color = Color.White, fontSize = 14.sp)
                        }
                        TextButton(onClick = onHistory) {
                            Text("📊 ಇತಿಹಾಸ", color = Color.White, fontSize = 14.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "ಒದೆತ ಎಣಿಕೆ",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        "Kick Counter",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                // Big counter display
                Box(
                    modifier = Modifier
                        .size(220.dp)
                        .scale(pulse.value)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                listOf(
                                    if (sessionActive) Purple else Color(0xFFEDE7F6),
                                    if (sessionActive) DeepPink else Color(0xFFD1C4E9)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "$kickCount",
                            fontSize = 72.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (sessionActive) Color.White else Purple
                        )
                        Text(
                            "ಒದೆತಗಳು",
                            fontSize = 14.sp,
                            color = if (sessionActive) Color.White.copy(alpha = 0.8f)
                            else Purple.copy(alpha = 0.7f)
                        )
                        Text(
                            "kicks",
                            fontSize = 12.sp,
                            color = if (sessionActive) Color.White.copy(alpha = 0.6f)
                            else Purple.copy(alpha = 0.5f)
                        )
                    }
                }

                // Goal indicator
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            if (kickCount >= 10) SuccessGreen.copy(alpha = 0.12f)
                            else Purple.copy(alpha = 0.08f)
                        )
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    Text(
                        if (kickCount >= 10) "✅ ಗುರಿ ತಲುಪಿದೆ · Goal reached!"
                        else "ಗುರಿ: 10 ಒದೆತ · Target: 10 kicks",
                        fontSize = 13.sp,
                        color = if (kickCount >= 10) SuccessGreen else Purple,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Stats row
                if (sessionActive) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            KickStatItem("$kickCount", "Kicks\nಒದೆತ", Purple)
                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(40.dp)
                                    .background(DividerColor)
                            )
                            KickStatItem(
                                if (kickCount >= 10) "✓" else "${10 - kickCount}",
                                "Remaining\nಬೇಕು",
                                if (kickCount >= 10) SuccessGreen else DeepPink
                            )
                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(40.dp)
                                    .background(DividerColor)
                            )
                            KickStatItem("10", "Goal\nಗುರಿ", TextSecondary)
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // TAP button
                if (sessionActive) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .clip(RoundedCornerShape(30.dp))
                            .background(
                                Brush.horizontalGradient(listOf(Purple, DeepPink))
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Button(
                            onClick = { viewModel.recordKick() },
                            modifier = Modifier.fillMaxSize(),
                            shape = RoundedCornerShape(30.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Transparent
                            ),
                            elevation = ButtonDefaults.buttonElevation(0.dp)
                        ) {
                            Text(
                                "👆 ಒದೆತ ದಾಖಲಿಸಿ · Tap to Record",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }

                // Start/Stop button
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clip(RoundedCornerShape(28.dp))
                        .background(
                            if (sessionActive)
                                Brush.horizontalGradient(listOf(DangerRed, Color(0xFFC62828)))
                            else
                                Brush.horizontalGradient(listOf(SuccessGreen, Color(0xFF388E3C)))
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Button(
                        onClick = {
                            if (sessionActive) viewModel.stopSession()
                            else viewModel.startSession()
                        },
                        modifier = Modifier.fillMaxSize(),
                        shape = RoundedCornerShape(28.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent
                        ),
                        elevation = ButtonDefaults.buttonElevation(0.dp)
                    ) {
                        Text(
                            if (sessionActive) "⏹ ಅಧಿವೇಶನ ಮುಗಿಸಿ · End Session"
                            else "▶ ಅಧಿವೇಶನ ಪ್ರಾರಂಭಿಸಿ · Start Session",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        // Warning dialog
        if (warningVisible) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f)),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.padding(24.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite)
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .clip(CircleShape)
                                .background(DangerRed.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("⚠️", fontSize = 36.sp)
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "ಕಡಿಮೆ ಒದೆತಗಳು",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = DangerRed,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            "Low Kick Count Detected",
                            fontSize = 14.sp,
                            color = TextSecondary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(DangerRed.copy(alpha = 0.06f))
                                .padding(16.dp)
                        ) {
                            Text(
                                "ತಕ್ಷಣ PHC ಗೆ ಹೋಗಿ\nVisit PHC immediately",
                                fontSize = 14.sp,
                                color = DangerRed,
                                textAlign = TextAlign.Center,
                                lineHeight = 22.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .clip(RoundedCornerShape(26.dp))
                                .background(DangerRed),
                            contentAlignment = Alignment.Center
                        ) {
                            Button(
                                onClick = { viewModel.dismissWarning() },
                                modifier = Modifier.fillMaxSize(),
                                shape = RoundedCornerShape(26.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.Transparent
                                ),
                                elevation = ButtonDefaults.buttonElevation(0.dp)
                            ) {
                                Text(
                                    "ಅರ್ಥಮಾಡಿಕೊಂಡೆ · Understood",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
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
fun KickStatItem(value: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = color)
        Text(label, fontSize = 10.sp, color = TextSecondary, textAlign = TextAlign.Center, lineHeight = 14.sp)
    }
}