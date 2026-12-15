package com.bunleng.risk.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val Ink = Color(0xFF17150F)
private val LightOnPrimaryContainer = Color(0xFF5A1C00)
private val DarkOnPrimaryContainer = Color(0xFFFFD9C7)
private val LightOnHoliday = Color(0xFF3A2A7A)
private val DarkOnHoliday = Color(0xFFE6DEFF)

private val LightColors = lightColorScheme(
    primary = LightPrimary,
    onPrimary = Ink,
    primaryContainer = LightPrimaryContainer,
    onPrimaryContainer = LightOnPrimaryContainer,
    secondary = LightAccent,
    onSecondary = Ink,
    tertiary = LightHoliday,
    onTertiary = LightOnHoliday,
    background = LightSurface,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceContainer,
    onSurfaceVariant = LightOnSurfaceVariant,
    surfaceContainer = LightSurfaceContainer,
    surfaceContainerHigh = LightSurfaceHigh,
    inverseSurface = LightSurfaceInverse,
    inverseOnSurface = LightSurface,
    outline = LightOutline,
    error = LightDanger,
    onError = Color.White,
)

private val DarkColors = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = Ink,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkAccent,
    onSecondary = Ink,
    tertiary = DarkHoliday,
    onTertiary = DarkOnHoliday,
    background = DarkSurface,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceContainer,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceContainer = DarkSurfaceContainer,
    surfaceContainerHigh = DarkSurfaceHigh,
    inverseSurface = DarkSurfaceInverse,
    inverseOnSurface = Ink,
    outline = DarkOutline,
    error = DarkDanger,
    onError = Ink,
)

// Rise colors that Material's color scheme has no slot for
@Immutable
data class RiseColors(
    val holiday: Color,
    val onHoliday: Color,
    val success: Color,
    val spotlight: Color,
    val onSpotlight: Color,
    val trackOn: Color,
    val thumbOn: Color,
)

private val LightRiseColors = RiseColors(
    holiday = LightHoliday,
    onHoliday = LightOnHoliday,
    success = LightSuccess,
    spotlight = LightSpotlight,
    onSpotlight = LightOnSpotlight,
    trackOn = LightTrackOn,
    thumbOn = LightThumbOn,
)

private val DarkRiseColors = RiseColors(
    holiday = DarkHoliday,
    onHoliday = DarkOnHoliday,
    success = DarkSuccess,
    spotlight = DarkSpotlight,
    onSpotlight = DarkOnSpotlight,
    trackOn = DarkTrackOn,
    thumbOn = DarkThumbOn,
)

private val LocalRiseColors = staticCompositionLocalOf { LightRiseColors }

object RiseTheme {
    val colors: RiseColors
        @Composable
        @ReadOnlyComposable
        get() = LocalRiseColors.current
}

@Composable
fun RiskTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    val riseColors = if (darkTheme) DarkRiseColors else LightRiseColors

    CompositionLocalProvider(LocalRiseColors provides riseColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content,
        )
    }
}