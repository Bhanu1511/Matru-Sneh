package com.matrusneh.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MatruSnehColorScheme = lightColorScheme(
    primary = PinkPrimary,
    onPrimary = Color.White,
    primaryContainer = PinkLight,
    onPrimaryContainer = PinkDark,
    secondary = BlueMedium,
    onSecondary = Color.White,
    secondaryContainer = BlueLight,
    onSecondaryContainer = BlueAccent,
    background = BackgroundLight,
    onBackground = TextPrimary,
    surface = CardWhite,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceGray,
    onSurfaceVariant = TextSecondary,
    error = DangerRed,
    onError = Color.White
)

@Composable
fun MatruSnehTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MatruSnehColorScheme,
        typography = Typography(),
        content = content
    )
}