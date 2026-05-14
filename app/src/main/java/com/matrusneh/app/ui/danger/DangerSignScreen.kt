package com.matrusneh.app.ui.danger

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.matrusneh.app.ui.theme.*

data class DangerSymptom(
    val kannada: String,
    val english: String,
    val emoji: String
)

val dangerSymptoms = listOf(
    DangerSymptom("ತೀವ್ರ ತಲೆನೋವು", "Severe headache", "🤕"),
    DangerSymptom("ಮಸುಕಾದ ದೃಷ್ಟಿ", "Blurred vision", "👁️"),
    DangerSymptom("ಹೆಚ್ಚಿನ ಊತ", "High swelling (hands/face)", "🦵"),
    DangerSymptom("ಕಡಿಮೆ ಭ್ರೂಣ ಚಲನೆ", "Reduced fetal movement", "👶"),
    DangerSymptom("ಯೋನಿ ರಕ್ತಸ್ರಾವ", "Vaginal bleeding", "🩸"),
    DangerSymptom("ಹೆಚ್ಚಿನ ಜ್ವರ", "High fever", "🌡️")
)

@Composable
fun DangerSignScreen(
    onBack: () -> Unit,
    viewModel: DangerViewModel = hiltViewModel()
) {
    val selectedSymptoms by viewModel.selectedSymptoms.collectAsState()
    val alertVisible by viewModel.alertVisible.collectAsState()

    Box(modifier = Modifier.fillMaxSize().background(BackgroundLight)) {
        Column(modifier = Modifier.fillMaxSize()) {

            // Gradient header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(0xFFE53935), Color(0xFFC62828))
                        )
                    )
                    .padding(start = 20.dp, end = 20.dp, top = 52.dp, bottom = 20.dp)
            ) {
                Column {
                    TextButton(onClick = onBack) {
                        Text("← ಹಿಂದೆ", color = Color.White, fontSize = 14.sp)
                    }
                    Text(
                        text = "ಅಪಾಯದ ಸಂಕೇತಗಳು",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Danger Signs",
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "ನೀವು ಅನುಭವಿಸುತ್ತಿರುವ ಲಕ್ಷಣಗಳನ್ನು ಆಯ್ಕೆ ಮಾಡಿ\nSelect symptoms you are experiencing",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                dangerSymptoms.forEach { symptom ->
                    val isSelected = selectedSymptoms.contains(symptom.english)
                    DangerSymptomCard(
                        symptom = symptom,
                        isSelected = isSelected,
                        onClick = { viewModel.toggleSymptom(symptom.english) }
                    )
                }

                if (selectedSymptoms.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { viewModel.saveAndAlert() },
                        modifier = Modifier.fillMaxWidth().height(54.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DangerRed
                        )
                    ) {
                        Text(
                            "⚠ ತಕ್ಷಣ PHC ಗೆ ಹೋಗಿ · Go to PHC Now",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        // Alert overlay
        if (alertVisible) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f)),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(32.dp))
                                .background(DangerRed),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("⚠", fontSize = 32.sp)
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            "ತಕ್ಷಣ PHC ಗೆ ಹೋಗಿ!",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = DangerRed,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            "Go to Primary Health Centre immediately",
                            fontSize = 13.sp,
                            color = TextSecondary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = DangerRed.copy(alpha = 0.08f)
                            )
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                selectedSymptoms.forEach { symptom ->
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("•", color = DangerRed, fontSize = 16.sp)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(symptom, fontSize = 14.sp, color = TextPrimary)
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { viewModel.dismissAlert() },
                            modifier = Modifier.fillMaxWidth().height(52.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DangerRed
                            )
                        ) {
                            Text(
                                "📞 ತುರ್ತು ಸಂಪರ್ಕ ಕರೆ · Call",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DangerSymptomCard(
    symptom: DangerSymptom,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) DangerRed.copy(alpha = 0.08f) else CardWhite
        ),
        elevation = CardDefaults.cardElevation(if (isSelected) 0.dp else 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(
                        if (isSelected) DangerRed.copy(alpha = 0.15f) else SurfaceGray
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(symptom.emoji, fontSize = 22.sp)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = symptom.kannada,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isSelected) DangerRed else TextPrimary
                )
                Text(
                    text = symptom.english,
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }
            if (isSelected) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(DangerRed),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "✓",
                        fontSize = 14.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            } else {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.dp, DividerColor, RoundedCornerShape(14.dp))
                )
            }
        }
    }
}