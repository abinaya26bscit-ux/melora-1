package com.melora.folk.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val MeloraColorScheme = lightColorScheme(
    primary = RoyalPurple,
    onPrimary = CreamCanvas,
    primaryContainer = SoftLavender,
    onPrimaryContainer = VelvetNight,
    secondary = AntiqueGold,
    onSecondary = VelvetNight,
    secondaryContainer = ChampagneGold,
    onSecondaryContainer = DeepGold,
    tertiary = PlumAccent,
    onTertiary = CreamCanvas,
    background = CreamCanvas,
    onBackground = InkPrimary,
    surface = WarmAlabaster,
    onSurface = InkPrimary,
    surfaceVariant = CreamElevated,
    onSurfaceVariant = InkSecondary,
    outline = SandBorder,
    outlineVariant = Color(0xFFEDE2CC)
)

@Composable
fun MeloraTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = CreamCanvas.toArgb()
            window.navigationBarColor = CreamCanvas.toArgb()
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = true
            controller.isAppearanceLightNavigationBars = true
        }
    }

    MaterialTheme(
        colorScheme = MeloraColorScheme,
        typography = MeloraTypography,
        content = content
    )
}
