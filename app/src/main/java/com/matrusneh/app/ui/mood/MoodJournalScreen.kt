package com.matrusneh.app.ui.mood

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.matrusneh.app.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

data class MoodEntry(
    val emoji: String,
    val label: String,
    val note: String,
    val timestamp: Long = System.currentTimeMillis()
)

val moodOptions = listOf(
    Triple("😊", "ಸಂತೋಷ", "Happy"),
    Triple("😌", "ಶಾಂತ", "Calm"),
    Triple("😴", "ದಣಿದಿದ್ದೇನೆ", "Tired"),
    Triple("😟", "ಚಿಂತಿತ", "Anxious"),
    Triple("😢", "ದುಃಖ", "Sad"),
    Triple("😤", "ಕೋಪ", "Irritable"),
    Triple("🤗", "ಉತ್ಸಾಹ", "Excited"),
    Triple("🤒", "ಅಸ್ವಸ್ಥ", "Unwell")
)

@Composable
fun MoodJournalScreen(onBack: () -> Unit) {
    var selectedMood by remember { mutableStateOf<Triple<String, String, String>?>(null) }
    var noteText by remember { mutableStateOf("") }
    var moodHistory by remember { mutableStateOf(listOf<MoodEntry>()) }
    var showSaved by remember { mutableStateOf(false) }

    LaunchedEffect(showSaved) {
        if (showSaved) {
            kotlinx.coroutines.delay(2000)
            showSaved = false
        }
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
                        listOf(Color(0xFFFF6F00), Color(0xFFE91E8C))
                    )
                )
                .padding(start = 20.dp, end = 20.dp, top = 52.dp, bottom = 24.dp)
        ) {
            Column {
                TextButton(onClick = onBack) {
                    Text("← ಹಿಂದೆ", color = Color.White, fontSize = 14.sp)
                }
                Text(
                    "ಮನಸ್ಥಿತಿ ಡೈರಿ",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    "Mood Journal · How are you feeling today?",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }

        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "ಇಂದು ಹೇಗಿದ್ದೀರಿ? · How are you feeling?",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )

            // Mood grid
            val rows = moodOptions.chunked(4)
            rows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    row.forEach { mood ->
                        val isSelected = selectedMood == mood
                        val scale = remember { Animatable(1f) }

                        LaunchedEffect(isSelected) {
                            if (isSelected) {
                                scale.animateTo(1.2f, tween(100))
                                scale.animateTo(1f, tween(100))
                            }
                        }

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .scale(scale.value)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (isSelected) Color(0xFFFF6F00).copy(alpha = 0.12f)
                                    else CardWhite
                                )
                                .border(
                                    width = if (isSelected) 2.dp else 0.5.dp,
                                    color = if (isSelected) Color(0xFFFF6F00) else DividerColor,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .clickable { selectedMood = mood }
                                .padding(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(mood.first, fontSize = 28.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                mood.second,
                                fontSize = 11.sp,
                                color = if (isSelected) Color(0xFFFF6F00) else TextSecondary,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // Note field
            if (selectedMood != null) {
                OutlinedTextField(
                    value = noteText,
                    onValueChange = { noteText = it },
                    label = { Text("ಟಿಪ್ಪಣಿ · Add a note (optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    minLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFF6F00)
                    )
                )

                Button(
                    onClick = {
                        selectedMood?.let { mood ->
                            moodHistory = listOf(
                                MoodEntry(mood.first, mood.third, noteText)
                            ) + moodHistory
                            selectedMood = null
                            noteText = ""
                            showSaved = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF6F00)
                    )
                ) {
                    Text(
                        "✓ ದಾಖಲಿಸಿ · Save Mood",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            // Saved confirmation
            if (showSaved) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = SuccessGreen.copy(alpha = 0.1f)
                    )
                ) {
                    Text(
                        "✅ ಮನಸ್ಥಿತಿ ದಾಖಲಾಗಿದೆ · Mood saved!",
                        modifier = Modifier.padding(14.dp),
                        fontSize = 14.sp,
                        color = SuccessGreen,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // History
            if (moodHistory.isNotEmpty()) {
                Text(
                    "ಇತ್ತೀಚಿನ ಮನಸ್ಥಿತಿ · Recent Moods",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        moodHistory.take(5).forEachIndexed { index, entry ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(entry.emoji, fontSize = 32.sp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        entry.label,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = TextPrimary
                                    )
                                    if (entry.note.isNotBlank()) {
                                        Text(
                                            entry.note,
                                            fontSize = 12.sp,
                                            color = TextSecondary
                                        )
                                    }
                                }
                                Text(
                                    SimpleDateFormat("hh:mm a", Locale.ENGLISH)
                                        .format(Date(entry.timestamp)),
                                    fontSize = 11.sp,
                                    color = TextHint
                                )
                            }
                            if (index < moodHistory.size - 1) {
                                HorizontalDivider(color = DividerColor, thickness = 0.5.dp)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}