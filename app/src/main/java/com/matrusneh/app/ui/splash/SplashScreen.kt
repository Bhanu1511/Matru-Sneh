package com.matrusneh.app.ui.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.matrusneh.app.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(onSplashComplete: () -> Unit) {

    val logoScale = remember { Animatable(0.3f) }
    val logoAlpha = remember { Animatable(0f) }
    val titleAlpha = remember { Animatable(0f) }
    val titleOffset = remember { Animatable(40f) }
    val subtitleAlpha = remember { Animatable(0f) }
    val taglineAlpha = remember { Animatable(0f) }
    val dotsAlpha = remember { Animatable(0f) }

    val ring1Scale = remember { Animatable(0.6f) }
    val ring1Alpha = remember { Animatable(0.6f) }
    val ring2Scale = remember { Animatable(0.6f) }
    val ring2Alpha = remember { Animatable(0.4f) }

    LaunchedEffect(Unit) {
        // Pulse rings
        launch {
            while (true) {
                ring1Scale.animateTo(1.4f, tween(1500, easing = EaseOut))
                ring1Alpha.animateTo(0f, tween(1500))
                ring1Scale.snapTo(0.6f)
                ring1Alpha.snapTo(0.6f)
            }
        }
        launch {
            delay(500)
            while (true) {
                ring2Scale.animateTo(1.4f, tween(1500, easing = EaseOut))
                ring2Alpha.animateTo(0f, tween(1500))
                ring2Scale.snapTo(0.6f)
                ring2Alpha.snapTo(0.4f)
            }
        }

        // Logo entrance
        launch {
            logoScale.animateTo(
                1f,
                spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            )
        }
        logoAlpha.animateTo(1f, tween(600))

        // Title
        delay(400)
        launch { titleOffset.animateTo(0f, tween(500, easing = EaseOut)) }
        titleAlpha.animateTo(1f, tween(500))

        // Subtitle
        delay(300)
        subtitleAlpha.animateTo(1f, tween(400))

        // Tagline
        delay(200)
        taglineAlpha.animateTo(1f, tween(400))

        // Dots
        delay(200)
        dotsAlpha.animateTo(1f, tween(300))

        // Navigate
        delay(1500)
        onSplashComplete()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF0D0D1A),
                        Color(0xFF1A0A2E),
                        Color(0xFF2D0A4E),
                        Color(0xFF1A0A2E),
                        Color(0xFF0D0D1A)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Background glow blobs
        Box(
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.TopStart)
                .offset(x = (-80).dp, y = 80.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFFE91E8C).copy(alpha = 0.2f),
                            Color.Transparent
                        )
                    )
                )
        )
        Box(
            modifier = Modifier
                .size(280.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 80.dp, y = (-80).dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFF6A1B9A).copy(alpha = 0.25f),
                            Color.Transparent
                        )
                    )
                )
        )
        Box(
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.TopEnd)
                .offset(x = 40.dp, y = 200.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFF1976D2).copy(alpha = 0.15f),
                            Color.Transparent
                        )
                    )
                )
        )

        // Twinkling stars
        StarParticles()

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Logo with pulse rings
            Box(
                modifier = Modifier.size(240.dp),
                contentAlignment = Alignment.Center
            ) {
                // Outer pulse ring
                Box(
                    modifier = Modifier
                        .size(240.dp)
                        .scale(ring1Scale.value)
                        .alpha(ring1Alpha.value)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                listOf(
                                    Color(0xFFE91E8C).copy(alpha = 0.3f),
                                    Color.Transparent
                                )
                            )
                        )
                )

                // Inner pulse ring
                Box(
                    modifier = Modifier
                        .size(200.dp)
                        .scale(ring2Scale.value)
                        .alpha(ring2Alpha.value)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                listOf(
                                    Color(0xFF6A1B9A).copy(alpha = 0.4f),
                                    Color.Transparent
                                )
                            )
                        )
                )

                // Logo circle
                Box(
                    modifier = Modifier
                        .size(180.dp)
                        .scale(logoScale.value)
                        .alpha(logoAlpha.value)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                listOf(
                                    Color(0xFF2D1458),
                                    Color(0xFF1A0A2E)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo_matrusneh),
                        contentDescription = "Matru-Sneh Logo",
                        modifier = Modifier
                            .size(160.dp)
                            .padding(8.dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // App name
            Box(
                modifier = Modifier
                    .alpha(titleAlpha.value)
                    .offset(y = titleOffset.value.dp)
            ) {
                Row {
                    Text(
                        "Matru",
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE91E8C)
                    )
                    Text(
                        "-",
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        "Sneh",
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF7C4DFF)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Kannada
            Text(
                "ಮಾತೃ-ಸ್ನೇಹ",
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.85f),
                modifier = Modifier.alpha(subtitleAlpha.value)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Gradient divider
            Box(
                modifier = Modifier
                    .alpha(subtitleAlpha.value)
                    .width(200.dp)
                    .height(1.dp)
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                Color.Transparent,
                                Color(0xFFE91E8C).copy(alpha = 0.7f),
                                Color(0xFF7C4DFF).copy(alpha = 0.7f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                "PREGNANCY APP",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 4.sp,
                color = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.alpha(taglineAlpha.value)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                "ನಿಮ್ಮ ಗರ್ಭಾವಸ್ಥೆ ಸಹಾಯಕ",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.5f),
                fontStyle = FontStyle.Italic,
                modifier = Modifier.alpha(taglineAlpha.value)
            )

            Spacer(modifier = Modifier.height(60.dp))

            // Animated loading dots
            Row(
                modifier = Modifier.alpha(dotsAlpha.value),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(3) { index ->
                    val dotAnim = remember { Animatable(0.4f) }
                    LaunchedEffect(index) {
                        delay(index * 200L)
                        while (true) {
                            dotAnim.animateTo(1f, tween(400))
                            dotAnim.animateTo(0.4f, tween(400))
                        }
                    }
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .scale(dotAnim.value)
                            .clip(CircleShape)
                            .background(
                                when (index) {
                                    0 -> Color(0xFFE91E8C)
                                    1 -> Color.White.copy(alpha = 0.7f)
                                    else -> Color(0xFF7C4DFF)
                                }
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Loading...",
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.35f),
                modifier = Modifier.alpha(dotsAlpha.value)
            )
        }

        // Bottom tagline
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp)
                .alpha(taglineAlpha.value),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(0.5.dp)
                        .background(Color.White.copy(alpha = 0.2f))
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "Made for Rural Karnataka Mothers",
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.3f),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(0.5.dp)
                        .background(Color.White.copy(alpha = 0.2f))
                )
            }
        }
    }
}

@Composable
fun StarParticles() {
    val stars = remember {
        List(20) {
            Triple(
                (Math.random() * 400).toFloat(),
                (Math.random() * 800).toFloat(),
                (Math.random() * 0.6f + 0.2f).toFloat()
            )
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        stars.forEachIndexed { index, (x, y, alpha) ->
            val twinkle = remember { Animatable(alpha) }
            LaunchedEffect(index) {
                delay(index * 150L)
                while (true) {
                    twinkle.animateTo(
                        alpha * 0.3f,
                        tween((800 + index * 100), easing = EaseInOut)
                    )
                    twinkle.animateTo(
                        alpha,
                        tween((800 + index * 100), easing = EaseInOut)
                    )
                }
            }
            Box(
                modifier = Modifier
                    .offset(x = x.dp, y = y.dp)
                    .size((2 + index % 3).dp)
                    .alpha(twinkle.value)
                    .clip(CircleShape)
                    .background(Color.White)
            )
        }
    }
}