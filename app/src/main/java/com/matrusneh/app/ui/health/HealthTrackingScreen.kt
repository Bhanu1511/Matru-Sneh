package com.matrusneh.app.ui.health

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.matrusneh.app.data.database.BpLog
import com.matrusneh.app.data.database.WeightLog
import com.matrusneh.app.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HealthTrackingScreen(
    onBack: () -> Unit,
    viewModel: HealthViewModel = hiltViewModel()
) {
    val weightLogs by viewModel.weightLogs.collectAsState()
    val bpLogs by viewModel.bpLogs.collectAsState()
    val showWeightDialog by viewModel.showWeightDialog.collectAsState()
    val showBpDialog by viewModel.showBpDialog.collectAsState()
    val weightInput by viewModel.weightInput.collectAsState()
    val systolicInput by viewModel.systolicInput.collectAsState()
    val diastolicInput by viewModel.diastolicInput.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(0xFF00897B), Color(0xFF1976D2))
                        )
                    )
                    .padding(start = 20.dp, end = 20.dp, top = 52.dp, bottom = 24.dp)
            ) {
                Column {
                    TextButton(onClick = onBack) {
                        Text("← ಹಿಂದೆ", color = Color.White, fontSize = 14.sp)
                    }
                    Text(
                        text = "ಆರೋಗ್ಯ ಟ್ರ್ಯಾಕಿಂಗ್",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Health Tracking · Weight & Blood Pressure",
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Weight section
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "⚖️ ತೂಕ · Weight",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            "${weightLogs.size} recordings",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                    Button(
                        onClick = { viewModel.openWeightDialog() },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF00897B)
                        )
                    ) {
                        Text("+ ಸೇರಿಸಿ", color = Color.White, fontSize = 13.sp)
                    }
                }

                // Latest weight card
                if (weightLogs.isNotEmpty()) {
                    val latest = weightLogs.first()
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(Color(0xFF00897B).copy(alpha = 0.1f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("⚖️", fontSize = 28.sp)
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "${latest.weightKg} kg",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF00897B)
                                )
                                Text(
                                    "ಇತ್ತೀಚಿನ ದಾಖಲೆ · Latest reading",
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                                Text(
                                    SimpleDateFormat(
                                        "dd MMM yyyy",
                                        Locale.ENGLISH
                                    ).format(Date(latest.loggedAt)),
                                    fontSize = 11.sp,
                                    color = TextHint
                                )
                            }
                        }
                    }
                }

                // Weight history
                if (weightLogs.size > 1) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                "ತೂಕದ ಇತಿಹಾಸ · Weight History",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            weightLogs.take(5).forEach { log ->
                                WeightLogRow(
                                    log = log,
                                    onDelete = { viewModel.deleteWeight(log) }
                                )
                                HorizontalDivider(
                                    color = DividerColor,
                                    thickness = 0.5.dp
                                )
                            }
                        }
                    }
                } else if (weightLogs.isEmpty()) {
                    EmptyCard(
                        emoji = "⚖️",
                        message = "ಇನ್ನೂ ತೂಕ ದಾಖಲಾಗಿಲ್ಲ",
                        subMessage = "No weight recorded yet"
                    )
                }

                HorizontalDivider(color = DividerColor)

                // BP section
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "🩺 ರಕ್ತದೊತ್ತಡ · Blood Pressure",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            "${bpLogs.size} recordings",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                    Button(
                        onClick = { viewModel.openBpDialog() },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BlueMedium
                        )
                    ) {
                        Text("+ ಸೇರಿಸಿ", color = Color.White, fontSize = 13.sp)
                    }
                }

                // Latest BP card
                if (bpLogs.isNotEmpty()) {
                    val latest = bpLogs.first()
                    val status = viewModel.bpStatus(latest.systolic, latest.diastolic)
                    val statusColor = Color(status.third)

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = statusColor.copy(alpha = 0.06f)
                        ),
                        elevation = CardDefaults.cardElevation(0.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(statusColor.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🩺", fontSize = 28.sp)
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "${latest.systolic}/${latest.diastolic} mmHg",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = statusColor
                                )
                                Text(
                                    "${status.first} · ${status.second}",
                                    fontSize = 13.sp,
                                    color = statusColor,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    SimpleDateFormat(
                                        "dd MMM yyyy",
                                        Locale.ENGLISH
                                    ).format(Date(latest.loggedAt)),
                                    fontSize = 11.sp,
                                    color = TextHint
                                )
                            }
                        }
                    }
                }

                // BP history
                if (bpLogs.size > 1) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                "ರಕ್ತದೊತ್ತಡ ಇತಿಹಾಸ · BP History",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            bpLogs.take(5).forEach { log ->
                                BpLogRow(
                                    log = log,
                                    status = viewModel.bpStatus(log.systolic, log.diastolic),
                                    onDelete = { viewModel.deleteBp(log) }
                                )
                                HorizontalDivider(
                                    color = DividerColor,
                                    thickness = 0.5.dp
                                )
                            }
                        }
                    }
                } else if (bpLogs.isEmpty()) {
                    EmptyCard(
                        emoji = "🩺",
                        message = "ಇನ್ನೂ ರಕ್ತದೊತ್ತಡ ದಾಖಲಾಗಿಲ್ಲ",
                        subMessage = "No BP recorded yet"
                    )
                }

                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        // Weight dialog
        if (showWeightDialog) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            "⚖️ ತೂಕ ದಾಖಲಿಸಿ · Log Weight",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = weightInput,
                            onValueChange = { viewModel.onWeightChange(it) },
                            label = { Text("ತೂಕ (kg) · Weight in kg") },
                            placeholder = { Text("e.g. 58.5") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Decimal
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF00897B)
                            )
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            OutlinedButton(
                                onClick = { viewModel.closeWeightDialog() },
                                modifier = Modifier.weight(1f).height(48.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("ರದ್ದು", color = TextSecondary)
                            }
                            Button(
                                onClick = { viewModel.saveWeight() },
                                enabled = weightInput.isNotBlank(),
                                modifier = Modifier.weight(1f).height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF00897B)
                                )
                            ) {
                                Text(
                                    "ಸೇರಿಸಿ · Save",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        // BP dialog
        if (showBpDialog) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            "🩺 ರಕ್ತದೊತ್ತಡ ದಾಖಲಿಸಿ · Log BP",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = systolicInput,
                            onValueChange = { viewModel.onSystolicChange(it) },
                            label = { Text("ಸಿಸ್ಟೋಲಿಕ್ · Systolic (upper)") },
                            placeholder = { Text("e.g. 120") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = BlueMedium
                            )
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedTextField(
                            value = diastolicInput,
                            onValueChange = { viewModel.onDiastolicChange(it) },
                            label = { Text("ಡಯಾಸ್ಟೋಲಿಕ್ · Diastolic (lower)") },
                            placeholder = { Text("e.g. 80") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = BlueMedium
                            )
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            OutlinedButton(
                                onClick = { viewModel.closeBpDialog() },
                                modifier = Modifier.weight(1f).height(48.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("ರದ್ದು", color = TextSecondary)
                            }
                            Button(
                                onClick = { viewModel.saveBp() },
                                enabled = systolicInput.isNotBlank() && diastolicInput.isNotBlank(),
                                modifier = Modifier.weight(1f).height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = BlueMedium
                                )
                            ) {
                                Text(
                                    "ಸೇರಿಸಿ · Save",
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
fun WeightLogRow(log: WeightLog, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "${log.weightKg} kg",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF00897B),
            modifier = Modifier.weight(1f)
        )
        Text(
            SimpleDateFormat("dd MMM", Locale.ENGLISH).format(Date(log.loggedAt)),
            fontSize = 12.sp,
            color = TextSecondary
        )
        Spacer(modifier = Modifier.width(12.dp))
        TextButton(onClick = onDelete) {
            Text("🗑", fontSize = 16.sp)
        }
    }
}

@Composable
fun BpLogRow(
    log: BpLog,
    status: Triple<String, String, Long>,
    onDelete: () -> Unit
) {
    val statusColor = Color(status.third)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                "${log.systolic}/${log.diastolic} mmHg",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = statusColor
            )
            Text(status.second, fontSize = 11.sp, color = TextSecondary)
        }
        Text(
            SimpleDateFormat("dd MMM", Locale.ENGLISH).format(Date(log.loggedAt)),
            fontSize = 12.sp,
            color = TextSecondary
        )
        Spacer(modifier = Modifier.width(12.dp))
        TextButton(onClick = onDelete) {
            Text("🗑", fontSize = 16.sp)
        }
    }
}

@Composable
fun EmptyCard(emoji: String, message: String, subMessage: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(emoji, fontSize = 40.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                message,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )
            Text(
                subMessage,
                fontSize = 13.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
        }
    }
}