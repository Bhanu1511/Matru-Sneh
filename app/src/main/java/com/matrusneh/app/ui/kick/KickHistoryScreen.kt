package com.matrusneh.app.ui.kick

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
import androidx.hilt.navigation.compose.hiltViewModel
import com.matrusneh.app.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun KickHistoryScreen(
    onBack: () -> Unit,
    viewModel: KickViewModel = hiltViewModel()
) {
    val recentKicks by viewModel.recentKicks.collectAsState()

    // Group kicks by day for last 7 days
    val last7Days = (6 downTo 0).map { daysAgo ->
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -daysAgo)
        cal
    }

    val kicksByDay = last7Days.map { cal ->
        val dayStart = cal.clone() as Calendar
        dayStart.set(Calendar.HOUR_OF_DAY, 0)
        dayStart.set(Calendar.MINUTE, 0)
        dayStart.set(Calendar.SECOND, 0)
        dayStart.set(Calendar.MILLISECOND, 0)

        val dayEnd = cal.clone() as Calendar
        dayEnd.set(Calendar.HOUR_OF_DAY, 23)
        dayEnd.set(Calendar.MINUTE, 59)
        dayEnd.set(Calendar.SECOND, 59)

        val count = recentKicks.count { kick ->
            kick.timestamp >= dayStart.timeInMillis &&
                    kick.timestamp <= dayEnd.timeInMillis
        }

        val label = SimpleDateFormat("EEE", Locale.ENGLISH).format(cal.time)
        Pair(label, count)
    }

    val maxKicks = kicksByDay.maxOfOrNull { it.second } ?: 1
    val totalKicks = kicksByDay.sumOf { it.second }
    val avgKicks = if (kicksByDay.isNotEmpty()) totalKicks / kicksByDay.size else 0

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
                    Brush.horizontalGradient(listOf(PinkPrimary, BlueMedium))
                )
                .padding(start = 20.dp, end = 20.dp, top = 52.dp, bottom = 24.dp)
        ) {
            Column {
                TextButton(onClick = onBack) {
                    Text("← ಹಿಂದೆ", color = Color.White, fontSize = 14.sp)
                }
                Text(
                    text = "ಒದೆತ ಇತಿಹಾಸ · Kick History",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "ಕಳೆದ 7 ದಿನಗಳು · Last 7 days",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Summary stats row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    modifier = Modifier.weight(1f),
                    value = "$totalKicks",
                    label = "ಒಟ್ಟು\nTotal kicks",
                    color = PinkPrimary
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    value = "$avgKicks",
                    label = "ಸರಾಸರಿ\nAvg per day",
                    color = BlueMedium
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    value = "${kicksByDay.count { it.second >= 10 }}",
                    label = "ಗುರಿ ತಲುಪಿದ\nGoal days",
                    color = SuccessGreen
                )
            }

            // Bar chart card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "ದೈನಂದಿನ ಒದೆತಗಳು · Daily Kicks",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                    Text(
                        text = "ಗುರಿ: 10 ಒದೆತಗಳು · Target: 10 kicks",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Bar chart
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        kicksByDay.forEach { (day, count) ->
                            val heightFraction = if (maxKicks > 0) count.toFloat() / maxOf(maxKicks, 10) else 0f
                            val isGoalMet = count >= 10
                            val barColor = when {
                                isGoalMet -> SuccessGreen
                                count > 0 -> PinkPrimary
                                else -> DividerColor
                            }

                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Bottom,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                            ) {
                                // Count label on top of bar
                                Text(
                                    text = if (count > 0) "$count" else "",
                                    fontSize = 11.sp,
                                    color = barColor,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(4.dp))

                                // Bar
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(0.6f)
                                        .fillMaxHeight(
                                            if (count == 0) 0.02f
                                            else maxOf(heightFraction, 0.05f)
                                        )
                                        .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                                        .background(barColor)
                                )
                            }
                        }
                    }

                    // Target line label
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Text(
                            text = "— ಗುರಿ 10",
                            fontSize = 11.sp,
                            color = SuccessGreen
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Day labels
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        kicksByDay.forEach { (day, _) ->
                            Text(
                                text = day,
                                fontSize = 11.sp,
                                color = TextSecondary,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Daily breakdown list
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "ದಿನವಾರು ವಿವರ · Daily Breakdown",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    kicksByDay.reversed().forEachIndexed { index, (day, count) ->
                        val isGoalMet = count >= 10
                        val cal = Calendar.getInstance()
                        cal.add(Calendar.DAY_OF_YEAR, -(index))
                        val dateStr = SimpleDateFormat(
                            "dd MMM", Locale.ENGLISH
                        ).format(cal.time)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (isGoalMet) SuccessGreen.copy(alpha = 0.1f)
                                        else if (count > 0) PinkLight
                                        else SurfaceGray
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (isGoalMet) "✓" else "$count",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isGoalMet) SuccessGreen
                                    else if (count > 0) PinkPrimary
                                    else TextHint
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "$day · $dateStr",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = TextPrimary
                                )
                                Text(
                                    text = if (isGoalMet) "✅ ಗುರಿ ತಲುಪಿದೆ · Goal reached"
                                    else if (count > 0) "$count kicks recorded"
                                    else "ಯಾವುದೇ ಒದೆತ ದಾಖಲಾಗಿಲ್ಲ · No kicks recorded",
                                    fontSize = 12.sp,
                                    color = if (isGoalMet) SuccessGreen else TextSecondary
                                )
                            }

                            // Progress bar for that day
                            Box(
                                modifier = Modifier
                                    .width(60.dp)
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(SurfaceGray)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .fillMaxWidth(
                                            minOf(count.toFloat() / 10f, 1f)
                                        )
                                        .clip(RoundedCornerShape(3.dp))
                                        .background(
                                            if (isGoalMet) SuccessGreen else PinkPrimary
                                        )
                                )
                            }
                        }

                        if (index < kicksByDay.size - 1) {
                            HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun StatCard(
    modifier: Modifier = Modifier,
    value: String,
    label: String,
    color: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                text = label,
                fontSize = 11.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                lineHeight = 16.sp
            )
        }
    }
}