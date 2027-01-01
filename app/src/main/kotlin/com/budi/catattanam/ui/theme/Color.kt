package com.budi.catattanam.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal val LightColors = lightColorScheme(
    primary = Color(0xFF2E6B3F), onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFB1F1BC), onPrimaryContainer = Color(0xFF00210B),
    secondary = Color(0xFF506352), onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD2E8D3), onSecondaryContainer = Color(0xFF0D1F13),
    tertiary = Color(0xFF3A656F), onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFF6FBF3), onBackground = Color(0xFF191D17),
    surface = Color(0xFFF6FBF3), onSurface = Color(0xFF191D17),
    surfaceVariant = Color(0xFFDDE5DA), onSurfaceVariant = Color(0xFF424940),
    surfaceContainerLowest = Color(0xFFFFFFFF), surfaceContainerLow = Color(0xFFF0F5ED),
    surfaceContainer = Color(0xFFEAEFE8), surfaceContainerHigh = Color(0xFFE5EAE2),
    surfaceContainerHighest = Color(0xFFDFE4DC),
    outline = Color(0xFF727970), outlineVariant = Color(0xFFC1C9BE),
    inverseSurface = Color(0xFF2E322B), inverseOnSurface = Color(0xFFEEF2EA),
    inversePrimary = Color(0xFF95D5A2),
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFF95D5A2), onPrimary = Color(0xFF003919),
    primaryContainer = Color(0xFF12522A), onPrimaryContainer = Color(0xFFB1F1BC),
    secondary = Color(0xFFB6CCB8), onSecondary = Color(0xFF223526),
    secondaryContainer = Color(0xFF384B3C), onSecondaryContainer = Color(0xFFD2E8D3),
    tertiary = Color(0xFFA2CED9), onTertiary = Color(0xFF01363F),
    background = Color(0xFF101510), onBackground = Color(0xFFE0E4DB),
    surface = Color(0xFF101510), onSurface = Color(0xFFE0E4DB),
    surfaceVariant = Color(0xFF424940), onSurfaceVariant = Color(0xFFC1C9BE),
    surfaceContainerLowest = Color(0xFF0B0F0B), surfaceContainerLow = Color(0xFF191D17),
    surfaceContainer = Color(0xFF1D211B), surfaceContainerHigh = Color(0xFF272B25),
    surfaceContainerHighest = Color(0xFF32362F),
    outline = Color(0xFF8B938A), outlineVariant = Color(0xFF424940),
    inverseSurface = Color(0xFFE0E4DB), inverseOnSurface = Color(0xFF2E322B),
    inversePrimary = Color(0xFF2E6B3F),
)
