package com.matrusneh.app.ui.water

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.matrusneh.app.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.sin

@Composable
fun WaterIntakeScreen(
    onBack: () -> Unit,
    viewModel: WaterViewModel = hiltViewModel()
) {
    val glassesConsumed by viewModel.glassesConsumed.collectAsState()
    val allLogs by viewModel.allWaterLogs.collectAsState()
    val targetGlasses = viewModel.targetGlasses
    val progressFraction = (glassesConsumed.toFloat() / targetGlasses).coerceIn(0f, 1f)

    // Wave animation
    val waveOffset = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        waveOffset.animateTo(
            targetValue = (2 * Math.PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(2000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F0FB))
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF0277BD), Color(0xFF00ACC1), Color(0xFFF8F0FB))
                    )
                )
                .padding(start = 20.dp, end = 20.dp, top = 52.dp, bottom = 32.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 40.dp, y = (-20).dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.06f))
            )
            Column {
                TextButton(onClick = onBack) {
                    Text("← ಹಿಂದೆ", color = Color.White, fontSize = 14.sp)
                }
                Text(
                    "ನೀರು ಕುಡಿಯಿರಿ",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    "Water Intake · Daily tracker",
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

            // Animated wave bottle
            Box(
                modifier = Modifier
                    .size(200.dp, 260.dp)
                    .clip(RoundedCornerShape(30.dp))
                    .background(Color(0xFFE3F2FD)),
                contentAlignment = Alignment.BottomCenter
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val canvasWidth = size.width
                    val canvasHeight = size.height
                    val fillHeight = canvasHeight * progressFraction
                    val waveHeight = 12f

                    clipRect(
                        left = 0f,
                        top = canvasHeight - fillHeight,
                        right = canvasWidth,
                        bottom = canvasHeight
                    ) {
                        val path = Path()
                        var x = 0f
                        while (x <= canvasWidth) {
                            val y = canvasHeight - fillHeight +
                                    waveHeight * sin(
                                (x / canvasWidth * 2 * Math.PI + waveOffset.value).toFloat()
                            )
                            if (x == 0f) path.moveTo(x, y) else path.lineTo(x, y)
                            x += 2f
                        }
                        path.lineTo(canvasWidth, canvasHeight)
                        path.lineTo(0f, canvasHeight)
                        path.close()

                        drawPath(
                            path = path,
                            brush = Brush.verticalGradient(
                                colors = listOf(Color(0xFF29B6F6), Color(0xFF0277BD))
                            )
                        )
                    }
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(bottom = 20.dp)
                ) {
                    Text(
                        "$glassesConsumed",
                        fontSize = 52.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (progressFraction > 0.4f) Color.White
                        else Color(0xFF0277BD)
                    )
                    Text(
                        "/ $targetGlasses ಗ್ಲಾಸ್",
                        fontSize = 14.sp,
                        color = if (progressFraction > 0.4f) Color.White.copy(alpha = 0.9f)
                        else Color(0xFF0277BD)
                    )
                }
            }

            // Status message
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        if (glassesConsumed >= targetGlasses)
                            SuccessGreen.copy(alpha = 0.1f)
                        else Color(0xFF0277BD).copy(alpha = 0.08f)
                    )
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text(
                    when {
                        glassesConsumed == 0 -> "ನೀರು ಕುಡಿಯಲು ಮರೆಯಬೇಡಿ! · Don't forget to drink water!"
                        glassesConsumed < 4 -> "ಚೆನ್ನಾಗಿ ಮಾಡುತ್ತಿದ್ದೀರಿ · Keep going!"
                        glassesConsumed < 8 -> "ಸರಿಯಾದ ದಾರಿಯಲ್ಲಿದ್ದೀರಿ · Almost there!"
                        else -> "🎉 ಗುರಿ ತಲುಪಿದೆ · Daily goal reached!"
                    },
                    fontSize = 13.sp,
                    color = if (glassesConsumed >= targetGlasses) SuccessGreen
                    else Color(0xFF0277BD),
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center
                )
            }

            // Buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { viewModel.removeGlass() },
                    modifier = Modifier.size(56.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE3F2FD)
                    )
                ) {
                    Text(
                        "−",
                        fontSize = 24.sp,
                        color = Color(0xFF0277BD),
                        fontWeight = FontWeight.Bold
                    )
                }

                Box(
                    modifier = Modifier
                        .height(56.dp)
                        .width(160.dp)
                        .clip(RoundedCornerShape(28.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color(0xFF0277BD), Color(0xFF00ACC1))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Button(
                        onClick = { viewModel.addGlass() },
                        modifier = Modifier.fillMaxSize(),
                        shape = RoundedCornerShape(28.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent
                        ),
                        elevation = ButtonDefaults.buttonElevation(0.dp)
                    ) {
                        Text(
                            "💧 ಗ್ಲಾಸ್ ಸೇರಿಸಿ",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Button(
                    onClick = { viewModel.addGlass() },
                    modifier = Modifier.size(56.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0277BD)
                    )
                ) {
                    Text(
                        "+",
                        fontSize = 24.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Glass indicators
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "ಇಂದಿನ ಪ್ರಗತಿ · Today's Progress",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        (1..8).forEach { glass ->
                            val filled = glass <= glassesConsumed
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(
                                            if (filled) Color(0xFF0277BD)
                                            else Color(0xFFE3F2FD)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        if (filled) "💧" else "○",
                                        fontSize = if (filled) 16.sp else 14.sp,
                                        color = if (filled) Color.White else Color(0xFF0277BD)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    "$glass",
                                    fontSize = 10.sp,
                                    color = if (filled) Color(0xFF0277BD) else TextHint
                                )
                            }
                        }
                    }
                }
            }

            // History
            if (allLogs.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(3.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "ಇತಿಹಾಸ · History",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        allLogs.take(7).forEach { log ->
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
                                            if (log.glasses >= 8) SuccessGreen.copy(alpha = 0.1f)
                                            else Color(0xFF0277BD).copy(alpha = 0.1f)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        if (log.glasses >= 8) "✓" else "${log.glasses}",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (log.glasses >= 8) SuccessGreen
                                        else Color(0xFF0277BD)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        log.date,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = TextPrimary
                                    )
                                    Text(
                                        "${log.glasses} / 8 glasses",
                                        fontSize = 12.sp,
                                        color = TextSecondary
                                    )
                                }
                                Text(
                                    SimpleDateFormat("hh:mm a", Locale.ENGLISH)
                                        .format(Date(log.loggedAt)),
                                    fontSize = 11.sp,
                                    color = TextHint
                                )
                            }
                            HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                        }
                    }
                }
            }

            // Tip
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF0277BD).copy(alpha = 0.06f)
                ),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("💡", fontSize = 24.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        "ಗರ್ಭಾವಸ್ಥೆಯಲ್ಲಿ ದಿನಕ್ಕೆ ಕನಿಷ್ಠ 8 ಗ್ಲಾಸ್ ನೀರು ಕುಡಿಯಿರಿ.\nDrink at least 8 glasses of water daily during pregnancy.",
                        fontSize = 13.sp,
                        color = Color(0xFF0277BD),
                        lineHeight = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}