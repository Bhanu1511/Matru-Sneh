package com.matrusneh.app.ui.onboarding

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.draw.scale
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
import com.matrusneh.app.ui.theme.*

class DateVisualTransformation : VisualTransformation {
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
fun OnboardingScreen(
    onComplete: () -> Unit,
    viewModel: OnboardingViewModel = hiltViewModel()
) {
    val name by viewModel.name.collectAsState()
    val edd by viewModel.edd.collectAsState()
    val gravida by viewModel.gravida.collectAsState()
    val para by viewModel.para.collectAsState()
    val saved by viewModel.saved.collectAsState()
    val dateError by viewModel.dateError.collectAsState()

    LaunchedEffect(saved) { if (saved) onComplete() }

    // Floating animation for the emoji
    val floatAnim = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        floatAnim.animateTo(
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(2000, easing = EaseInOut),
                repeatMode = RepeatMode.Reverse
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF0F9))
    ) {
        // Background decorative circles
        Box(
            modifier = Modifier
                .size(300.dp)
                .offset(x = (-80).dp, y = (-60).dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(PinkPrimary.copy(alpha = 0.15f), Color.Transparent)
                    )
                )
        )
        Box(
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.TopEnd)
                .offset(x = 60.dp, y = 100.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(BlueMedium.copy(alpha = 0.1f), Color.Transparent)
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Hero section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFFF8BBD9),
                                Color(0xFFFAF0F9)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Floating emoji with pulse rings
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.size(140.dp)
                    ) {
                        // Outer pulse ring
                        Box(
                            modifier = Modifier
                                .size(140.dp)
                                .scale(0.9f + floatAnim.value * 0.1f)
                                .clip(CircleShape)
                                .background(PinkPrimary.copy(alpha = 0.08f))
                        )
                        // Middle ring
                        Box(
                            modifier = Modifier
                                .size(110.dp)
                                .clip(CircleShape)
                                .background(PinkPrimary.copy(alpha = 0.12f))
                        )
                        // Inner circle
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        listOf(PinkPrimary, Color(0xFFC2185B))
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "🤰",
                                fontSize = 36.sp,
                                modifier = Modifier.offset(
                                    y = (-4 + floatAnim.value * 8).dp
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        "ಮಾತೃ-ಸ್ನೇಹ",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = PinkPrimary
                    )
                    Text(
                        "Matru-Sneh",
                        fontSize = 14.sp,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(PinkPrimary.copy(alpha = 0.1f))
                            .padding(horizontal = 16.dp, vertical = 6.dp)
                    ) {
                        Text(
                            "ನಿಮ್ಮ ಗರ್ಭಾವಸ್ಥೆ ಸಹಾಯಕ · Your Pregnancy Companion",
                            fontSize = 12.sp,
                            color = PinkPrimary,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Form section
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Section title
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(4.dp, 24.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(PinkPrimary)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "ನಿಮ್ಮ ವಿವರಗಳು · Your Details",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }

                // Name field with floating label style
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("👤", fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            "ಹೆಸರು · Name",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                    }
                    OutlinedTextField(
                        value = name,
                        onValueChange = { viewModel.onNameChange(it) },
                        placeholder = { Text("ನಿಮ್ಮ ಪೂರ್ಣ ಹೆಸರು", color = TextHint) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PinkPrimary,
                            unfocusedBorderColor = Color(0xFFE8D5E8),
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedLabelColor = PinkPrimary
                        )
                    )
                }

                // EDD field
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("📅", fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            "ನಿರೀಕ್ಷಿತ ಹೆರಿಗೆ ದಿನಾಂಕ · Expected Delivery Date",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                    }
                    OutlinedTextField(
                        value = edd,
                        onValueChange = { input ->
                            val digits = input.filter { it.isDigit() }.take(8)
                            viewModel.onEddChange(digits)
                        },
                        placeholder = { Text("DDMMYYYY", color = TextHint) },
                        visualTransformation = DateVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        isError = dateError.isNotEmpty(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PinkPrimary,
                            unfocusedBorderColor = Color(0xFFE8D5E8),
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            errorBorderColor = DangerRed,
                            errorContainerColor = Color.White
                        )
                    )
                    if (dateError.isNotEmpty()) {
                        Text(
                            text = "⚠ $dateError",
                            fontSize = 12.sp,
                            color = DangerRed
                        )
                    } else {
                        Text(
                            "ಉದಾ: 15112026 → 15/11/2026",
                            fontSize = 11.sp,
                            color = TextHint
                        )
                    }
                }

                // Gravida and Para with creative stepper
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Gravida
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🤰", fontSize = 14.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                "ಗ್ರಾವಿಡಾ",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                        }
                        Text("Gravida", fontSize = 11.sp, color = TextSecondary)
                        StepperCard(
                            value = gravida,
                            onDecrease = { viewModel.decreaseGravida() },
                            onIncrease = { viewModel.increaseGravida() },
                            color = PinkPrimary
                        )
                    }

                    // Para
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("👶", fontSize = 14.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                "ಪಾರಾ",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                        }
                        Text("Para", fontSize = 11.sp, color = TextSecondary)
                        StepperCard(
                            value = para,
                            onDecrease = { viewModel.decreasePara() },
                            onIncrease = { viewModel.increasePara() },
                            color = BlueMedium
                        )
                    }
                }

                // ASHA phone
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("📞", fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            "ASHA ಕಾರ್ಯಕರ್ತರ ಫೋನ್",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFF3E5F5))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                "ಐಚ್ಛಿಕ · Optional",
                                fontSize = 10.sp,
                                color = Color(0xFF6A1B9A)
                            )
                        }
                    }
                    OutlinedTextField(
                        value = "",
                        onValueChange = {},
                        placeholder = { Text("+91 XXXXX XXXXX", color = TextHint) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PinkPrimary,
                            unfocusedBorderColor = Color(0xFFE8D5E8),
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        )
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Continue button with gradient
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clip(RoundedCornerShape(28.dp))
                        .background(
                            if (name.isNotBlank() && edd.length == 8)
                                Brush.horizontalGradient(listOf(PinkPrimary, BlueMedium))
                            else
                                Brush.horizontalGradient(
                                    listOf(
                                        Color(0xFFCCCCCC),
                                        Color(0xFFBBBBBB)
                                    )
                                )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Button(
                        onClick = { viewModel.saveProfile() },
                        enabled = name.isNotBlank() && edd.length == 8,
                        modifier = Modifier.fillMaxSize(),
                        shape = RoundedCornerShape(28.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            disabledContainerColor = Color.Transparent
                        ),
                        elevation = ButtonDefaults.buttonElevation(0.dp)
                    ) {
                        Text(
                            "ಮುಂದೆ ಹೋಗಿ  →  Continue",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                // Fill later
                Text(
                    "ನಂತರ ಭರ್ತಿ ಮಾಡಿ · Fill later",
                    fontSize = 13.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                // Feature preview dots
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    listOf("👶", "🥗", "🚨", "📅", "💧").forEach { emoji ->
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(PinkPrimary.copy(alpha = 0.08f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(emoji, fontSize = 16.sp)
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                }
                Text(
                    "ಒದೆತ · ಪೋಷಣೆ · ಅಪಾಯ · ತಪಾಸಣೆ · ನೀರು",
                    fontSize = 11.sp,
                    color = TextHint,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun StepperCard(
    value: Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit,
    color: Color
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Decrease button
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    onClick = onDecrease,
                    modifier = Modifier.size(36.dp)
                ) {
                    Text(
                        "−",
                        fontSize = 20.sp,
                        color = color,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                text = "$value",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )

            // Increase button
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(color),
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    onClick = onIncrease,
                    modifier = Modifier.size(36.dp)
                ) {
                    Text(
                        "+",
                        fontSize = 20.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}