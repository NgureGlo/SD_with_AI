package com.example.simplecounterapp.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// ── Color Palette ─────────────────────────────────────────────────────────────

private val AppBlue = Color(0xFF1976D2)
private val AppBlueDark = Color(0xFF90CAF9)
private val AppIndigo = Color(0xFF3949AB)
private val AppIndigoDark = Color(0xFF9FA8DA)

// Light theme colors
private val LightColorScheme = lightColorScheme(
    primary = AppBlue,
    secondary = AppIndigo,
    tertiary = Color(0xFF00796B),
    background = Color(0xFFF5F5F5),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF1A1A1A),
)

// Dark theme colors
private val DarkColorScheme = darkColorScheme(
    primary = AppBlueDark,
    secondary = AppIndigoDark,
    tertiary = Color(0xFF80CBC4),
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color(0xFF003C8F),
    onSecondary = Color(0xFF1A237E),
    onBackground = Color(0xFFE0E0E0),
    onSurface = Color(0xFFE0E0E0),
)

/**
 * SimpleCounterAppTheme wraps the app in Material 3 theming.
 *
 * - Supports dynamic color on Android 12+ (uses wallpaper colors)
 * - Falls back to our custom palette on older Android versions
 * - Automatically handles dark/light mode
 */
@Composable
fun SimpleCounterAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color only available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // Set the status bar color to match the theme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
