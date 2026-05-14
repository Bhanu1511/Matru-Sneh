package com.matrusneh.app.ui.checkup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.matrusneh.app.data.database.Checkup
import com.matrusneh.app.ui.theme.*

class CheckupDateTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val digits = text.text
        val out = StringBuilder()
        for (i in digits.indices) {
            out.append(digits[i])
            if (i == 1 || i == 3) out.append('/')
        }
        val offsetMapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                return when {
                    offset <= 1 -> offset
                    offset <= 3 -> offset + 1
                    offset <= 8 -> offset + 2
                    else -> out.length
                }
            }
            override fun transformedToOriginal(offset: Int): Int {
                return when {
                    offset <= 2 -> offset
                    offset <= 5 -> offset - 1
                    offset <= 10 -> offset - 2
                    else -> digits.length
                }
            }
        }
        return TransformedText(AnnotatedString(out.toString()), offsetMapping)
    }
}

@Composable
fun CheckupScreen(
    onBack: () -> Unit,
    viewModel: CheckupViewModel = hiltViewModel()
) {
    val checkups by viewModel.checkups.collectAsState()
    val showAddDialog by viewModel.showAddDialog.collectAsState()
    val newTitle by viewModel.newTitle.collectAsState()
    val newDate by viewModel.newDate.collectAsState()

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
                            listOf(DeepBlue, Color(0xFF0D47A1), Color(0xFFF8F0FB))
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
                        "ತಪಾಸಣೆ",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        "Check-up Countdown",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (checkups.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .clip(CircleShape)
                                    .background(DeepBlue.copy(alpha = 0.1f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("📅", fontSize = 48.sp)
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                "ಯಾವುದೇ ತಪಾಸಣೆ ಇಲ್ಲ",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                "No checkups scheduled yet",
                                fontSize = 14.sp,
                                color = TextSecondary,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    checkups.forEach { checkup ->
                        CheckupCard(
                            checkup = checkup,
                            daysUntil = viewModel.daysUntil(checkup.scheduledDate),
                            onMarkDone = { viewModel.markDone(checkup) },
                            onDelete = { viewModel.deleteCheckup(checkup) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        // Add button
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(16.dp)
                .height(56.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(
                    Brush.horizontalGradient(listOf(DeepBlue, Color(0xFF1976D2)))
                ),
            contentAlignment = Alignment.Center
        ) {
            Button(
                onClick = { viewModel.openAddDialog() },
                modifier = Modifier.fillMaxSize(),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                ),
                elevation = ButtonDefaults.buttonElevation(0.dp)
            ) {
                Text(
                    "+ ಹೊಸ ತಪಾಸಣೆ ಸೇರಿಸಿ · Add Checkup",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        // Add dialog
        if (showAddDialog) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier
                        .padding(20.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(DeepBlue.copy(alpha = 0.1f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("📅", fontSize = 20.sp)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    "ಹೊಸ ತಪಾಸಣೆ",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    "New Checkup",
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        OutlinedTextField(
                            value = newTitle,
                            onValueChange = { viewModel.onTitleChange(it) },
                            label = { Text("ತಪಾಸಣೆ ಹೆಸರು · Checkup title") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = DeepBlue
                            )
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = newDate,
                            onValueChange = { input ->
                                val digits = input.filter { it.isDigit() }.take(8)
                                viewModel.onDateChange(digits)
                            },
                            label = { Text("ದಿನಾಂಕ · Date (DD/MM/YYYY)") },
                            placeholder = { Text("DDMMYYYY", color = TextHint) },
                            visualTransformation = CheckupDateTransformation(),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = DeepBlue
                            )
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            "ಉದಾ: 15112026 → 15/11/2026",
                            fontSize = 11.sp,
                            color = TextHint
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            OutlinedButton(
                                onClick = { viewModel.closeAddDialog() },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp),
                                shape = RoundedCornerShape(24.dp)
                            ) {
                                Text("ರದ್ದು", color = TextSecondary)
                            }
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .clip(RoundedCornerShape(24.dp))
                                    .background(
                                        if (newTitle.isNotBlank() && newDate.length == 8)
                                            Brush.horizontalGradient(
                                                listOf(DeepBlue, Color(0xFF1976D2))
                                            )
                                        else
                                            Brush.horizontalGradient(
                                                listOf(Color(0xFFCCCCCC), Color(0xFFBBBBBB))
                                            )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Button(
                                    onClick = { viewModel.addCheckup() },
                                    enabled = newTitle.isNotBlank() && newDate.length == 8,
                                    modifier = Modifier.fillMaxSize(),
                                    shape = RoundedCornerShape(24.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color.Transparent,
                                        disabledContainerColor = Color.Transparent
                                    ),
                                    elevation = ButtonDefaults.buttonElevation(0.dp)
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
}

@Composable
fun CheckupCard(
    checkup: Checkup,
    daysUntil: Long,
    onMarkDone: () -> Unit,
    onDelete: () -> Unit
) {
    val isUrgent = daysUntil <= 3
    val cardBrush = if (isUrgent)
        Brush.horizontalGradient(listOf(Color(0xFFFFEBEE), Color(0xFFFCE4EC)))
    else
        Brush.horizontalGradient(listOf(Color(0xFFE3F2FD), Color(0xFFEDE7F6)))
    val accentColor = if (isUrgent) DangerRed else DeepBlue

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(cardBrush)
            .padding(16.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Days bubble
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(accentColor),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "$daysUntil",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            "days",
                            fontSize = 10.sp,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        checkup.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        if (isUrgent) "⚠️ ತುರ್ತು! · Urgent!"
                        else "📅 $daysUntil days remaining",
                        fontSize = 13.sp,
                        color = accentColor
                    )
                }

                if (isUrgent) Text("🚨", fontSize = 20.sp)
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = accentColor.copy(alpha = 0.15f))
            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(
                    onClick = onMarkDone,
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = SuccessGreen
                    )
                ) {
                    Text("✓ ಮುಗಿಯಿತು", fontSize = 13.sp, color = SuccessGreen)
                }
                OutlinedButton(
                    onClick = onDelete,
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text("🗑 ಅಳಿಸಿ", fontSize = 13.sp, color = TextSecondary)
                }
            }
        }
    }
}