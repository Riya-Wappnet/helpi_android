package com.example.helpiandroid.ui.theme

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryColor,
    secondary = secondaryColor,
    surface = Color.Black,
    background = Color.Green,
    onBackground = primaryColorLight,

    onSurface = primaryColorLight
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryColor,
    secondary = secondaryColor,
    surface = whiteColor,
    background = newBackground, // screen background color
    onBackground = primaryColorLight,
    primaryContainer = Color.White, // container on screen
    onSurface = primaryColorLight, // screen on text color
    surfaceContainer =Color.Green,     // Magenta
    surfaceContainerHighest = Color.White, // card color
    onPrimaryContainer = primaryColorDark // card text color

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)
private val debugColor = lightColorScheme(

    primary = Color(0xFFFF0000),              // Red
    onPrimary = Color(0xFFFFFF00),            // Yellow

    primaryContainer = Color(0xFFFFA500),     // Orange
    onPrimaryContainer = Color(0xFF0000FF),   // Blue

    secondary = Color(0xFF00FF00),            // Green
    onSecondary = Color(0xFFFF00FF),          // Magenta

    secondaryContainer = Color(0xFF00FFFF),   // Cyan
    onSecondaryContainer = Color(0xFFFF1493), // Pink

    tertiary = Color(0xFF0000FF),             // Blue
    onTertiary = Color(0xFFFFFF00),           // Yellow

    tertiaryContainer = Color(0xFF7CFC00),    // Lime
    onTertiaryContainer = Color(0xFF8B0000),  // Dark Red

    background = Color(0xFFFFFF00),           // Yellow
    onBackground = Color(0xFF0000FF),         // Blue

    surface = Color(0xFFFFC0CB),              // Pink
    onSurface = Color.White,            // Green

    surfaceVariant = Color(0xFF40E0D0),       // Turquoise
    onSurfaceVariant = Color(0xFF800080),     // Purple

    surfaceContainer =Color.Green,     // Magenta
    surfaceContainerLow = Color(0xFFADFF2F),  // GreenYellow
    surfaceContainerHigh = Color(0xFFFF8C00), // Dark Orange
    surfaceContainerLowest = Color(0xFF87CEFA), // Light Blue
    surfaceContainerHighest = Color.White, // Hot Pink

    inverseSurface = Color(0xFF8A2BE2),       // Violet
    inverseOnSurface = Color(0xFF00FA9A),     // Mint
    inversePrimary = Color(0xFFFF4500),       // OrangeRed

    outline = Color(0xFF00CED1),              // Dark Turquoise
    outlineVariant = Color(0xFFFF6347),       // Tomato

    scrim = Color(0xFF9370DB),                // Medium Purple

    error = Color(0xFFFF1493),                // Deep Pink
    onError = Color(0xFF00FFFF),              // Cyan

    errorContainer = Color(0xFFFFD700),       // Gold
    onErrorContainer = Color(0xFF4B0082),     // Indigo
)
@SuppressLint("ObsoleteSdkInt")
@Composable
fun HelpiAndroidTheme(
    darkTheme: Boolean = false,
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}