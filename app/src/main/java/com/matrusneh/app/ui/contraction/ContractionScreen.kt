package com.matrusneh.app.ui.contraction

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
import com.matrusneh.app.ui.theme.*
import kotlinx.coroutines.delay

data class ContractionRecord(
    val durationSeconds: Long,
    val intervalSeconds: Long?,
    val startTime: Long
)

@Composable
fun ContractionScreen(onBack: () -> Unit) {
    var isTracking by remember { mutableStateOf(false) }
    var contractionStart by remember { mutableStateOf(0L) }
    var lastContractionEnd by remember { mutableStateOf(0L) }
    var elapsedSeconds by remember { mutableStateOf(0L) }
    var contractions by remember { mutableStateOf(listOf<ContractionRecord>()) }

    // Pulse animation
    val pulseScale = remember { Animatable(1f) }
    LaunchedEffect(isTracking) {
        if (isTracking) {
            pulseScale.animateTo(
                targetValue = 1.15f,
                animationSpec = infiniteRepeatable(
                    animation = tween(600, easing = EaseInOut),
                    repeatMode = RepeatMode.Reverse
                )
            )
        } else {
            pulseScale.animateTo(1f, tween(300))
        }
    }

    // Timer
    LaunchedEffect(isTracking) {
        if (isTracking) {
            while (true) {
                delay(1000)
                elapsedSeconds = (System.currentTimeMillis() - contractionStart) / 1000
            }
        }
    }

    val avgInterval = if (contractions.size >= 2) {
        contractions.mapNotNull { it.intervalSeconds }.average().toInt()
    } else null

    val avgDuration = if (contractions.isNotEmpty()) {
        contractions.map { it.durationSeconds }.average().toInt()
    } else null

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
                    "ಪ್ರಸವ ವೇದನೆ ಟೈಮರ್",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    "Contraction Timer",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }

        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Big pulsing timer button
            Box(
                modifier = Modifier
                    .size(220.dp)
                    .scale(pulseScale.value)
                    .clip(CircleShape)
                    .background(
                        if (isTracking)
                            Brush.radialGradient(listOf(Color(0xFFE91E8C), Color(0xFF6A1B9A)))
                        else
                            Brush.radialGradient(listOf(Color(0xFF9C27B0), Color(0xFF6A1B9A)))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = {
                        if (!isTracking) {
                            contractionStart = System.currentTimeMillis()
                            elapsedSeconds = 0
                            isTracking = true
                        } else {
                            val duration = (System.currentTimeMillis() - contractionStart) / 1000
                            val interval = if (lastContractionEnd > 0)
                                (contractionStart - lastContractionEnd) / 1000 else null
                            contractions = listOf(
                                ContractionRecord(duration, interval, contractionStart)
                            ) + contractions
                            lastContractionEnd = System.currentTimeMillis()
                            isTracking = false
                            elapsedSeconds = 0
                        }
                    },
                    modifier = Modifier.size(220.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    ),
                    elevation = ButtonDefaults.buttonElevation(0.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (isTracking) {
                            Text(
                                formatTime(elapsedSeconds),
                                fontSize = 44.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                "ನಿಲ್ಲಿಸಿ · Stop",
                                fontSize = 14.sp,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        } else {
                            Text("🤰", fontSize = 40.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                "ಪ್ರಾರಂಭಿಸಿ",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                "Tap to Start",
                                fontSize = 13.sp,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }
                }
            }

            Text(
                text = if (isTracking) "ವೇದನೆ ಮುಗಿದಾಗ ಟ್ಯಾಪ್ ಮಾಡಿ · Tap when contraction ends"
                else "ವೇದನೆ ಆರಂಭವಾದಾಗ ಟ್ಯಾಪ್ ಮಾಡಿ · Tap when contraction starts",
                fontSize = 13.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )

            // Stats row
            if (contractions.isNotEmpty()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatsBox(
                        modifier = Modifier.weight(1f),
                        label = "ಒಟ್ಟು · Count",
                        value = "${contractions.size}",
                        color = Color(0xFF6A1B9A)
                    )
                    StatsBox(
                        modifier = Modifier.weight(1f),
                        label = "ಅವಧಿ · Avg duration",
                        value = avgDuration?.let { "${it}s" } ?: "--",
                        color = Color(0xFFE91E8C)
                    )
                    StatsBox(
                        modifier = Modifier.weight(1f),
                        label = "ಅಂತರ · Avg interval",
                        value = avgInterval?.let { formatTime(it.toLong()) } ?: "--",
                        color = Color(0xFF1565C0)
                    )
                }

                // Alert if contractions are frequent
                if (contractions.size >= 3 && (avgInterval ?: 999) < 300) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = DangerRed.copy(alpha = 0.1f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("🚨", fontSize = 24.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    "ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ!",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DangerRed
                                )
                                Text(
                                    "Contractions are frequent — Go to hospital now",
                                    fontSize = 12.sp,
                                    color = DangerRed.copy(alpha = 0.8f)
                                )
                            }
                        }
                    }
                }
            }

            // History list
            if (contractions.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "ಇತಿಹಾಸ · History",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        contractions.take(8).forEachIndexed { index, c ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF6A1B9A).copy(alpha = 0.1f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        "${index + 1}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF6A1B9A)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        "Duration: ${c.durationSeconds}s",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = TextPrimary
                                    )
                                    c.intervalSeconds?.let {
                                        Text(
                                            "Interval: ${formatTime(it)}",
                                            fontSize = 12.sp,
                                            color = TextSecondary
                                        )
                                    }
                                }
                                Text(
                                    java.text.SimpleDateFormat(
                                        "hh:mm a",
                                        java.util.Locale.ENGLISH
                                    ).format(java.util.Date(c.startTime)),
                                    fontSize = 11.sp,
                                    color = TextHint
                                )
                            }
                            if (index < contractions.size - 1) {
                                HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                            }
                        }
                    }
                }

                TextButton(
                    onClick = { contractions = emptyList() },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text("🗑 ರೀಸೆಟ್ · Reset All", color = TextSecondary)
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun StatsBox(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    color: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.08f)),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                value,
                fontSize = 24.sp,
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
}

fun formatTime(seconds: Long): String {
    val m = seconds / 60
    val s = seconds % 60
    return if (m > 0) "${m}m ${s}s" else "${s}s"
}