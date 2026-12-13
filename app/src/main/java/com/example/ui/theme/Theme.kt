package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

private val DarkColorScheme = darkColorScheme(
    primary = TurquoisePrimaryDark,
    onPrimary = OnTurquoisePrimaryDark,
    primaryContainer = TurquoiseContainerDark,
    onPrimaryContainer = OnTurquoiseContainerDark,
    secondary = AmberSecondaryDark,
    onSecondary = OnAmberSecondaryDark,
    secondaryContainer = AmberContainerDark,
    onSecondaryContainer = OnAmberContainerDark,
    background = MidnightBackgroundDark,
    onBackground = CrispIvoryOnSurfaceDark,
    surface = SlateTealSurfaceDark,
    onSurface = CrispIvoryOnSurfaceDark,
    surfaceVariant = SlateTealVariantDark,
    onSurfaceVariant = MutedMistDark,
    outline = SubtleOutlineDark,
)

private val LightColorScheme = lightColorScheme(
    primary = TealPrimaryLight,
    onPrimary = OnTealPrimaryLight,
    primaryContainer = TealContainerLight,
    onPrimaryContainer = OnTealContainerLight,
    secondary = SaffronSecondaryLight,
    onSecondary = OnSaffronSecondaryLight,
    secondaryContainer = SaffronContainerLight,
    onSecondaryContainer = OnSaffronContainerLight,
    background = IvoryBackgroundLight,
    onBackground = DeepInkOnSurfaceLight,
    surface = WarmSandSurfaceLight,
    onSurface = DeepInkOnSurfaceLight,
    surfaceVariant = WarmSandVariantLight,
    onSurfaceVariant = MutedSlateLight,
    outline = SubtleOutlineLight,
)

val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(32.dp),
)

@Composable
fun SalamTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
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
        typography = AppTypography,
        shapes = AppShapes,
        content = content,
    )
}
