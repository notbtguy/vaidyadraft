package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class VaidyaExtendedColors(
    val primaryLip: Color,
    val saffron: Color,
    val saffronLip: Color,
    val saffronTint: Color,
    val gold: Color,
    val goldLip: Color,
    val goldTint: Color,
    val sky: Color,
    val skyLip: Color,
    val skyTint: Color,
    val coral: Color,
    val coralLip: Color,
    val coralTint: Color,
    val violet: Color,
    val violetLip: Color,
    val violetTint: Color,
    val teal: Color,
    val tealLip: Color,
    val tangerine: Color,
    val tangerineLip: Color,
    val cardBorder: Color,
    val success: Color,
    val successLip: Color,
    val successTint: Color,
    val isDark: Boolean,
)

private val LightExtended = VaidyaExtendedColors(
    primaryLip = RoyalIndigoDeep,
    saffron = SaffronTinge,
    saffronLip = SaffronDeep,
    saffronTint = SaffronWash,
    gold = AntiqueGold,
    goldLip = AntiqueGoldDeep,
    goldTint = AntiqueGoldWash,
    sky = CeruleanBlue,
    skyLip = CeruleanDeep,
    skyTint = CeruleanWash,
    coral = GarnetAlert,
    coralLip = GarnetDeep,
    coralTint = GarnetWash,
    violet = RoyalPlum,
    violetLip = RoyalPlumDeep,
    violetTint = Color(0xFFEFECF5),
    teal = SlateTeal,
    tealLip = SlateTealDeep,
    tangerine = SaffronTinge,
    tangerineLip = SaffronDeep,
    cardBorder = SilkBorder,
    success = EmeraldSuccess,
    successLip = EmeraldSuccessDeep,
    successTint = EmeraldSuccessWash,
    isDark = false,
)

private val DarkExtended = VaidyaExtendedColors(
    primaryLip = Color(0xFF0A1426),
    saffron = Color(0xFFDA804F),
    saffronLip = Color(0xFF9E5128),
    saffronTint = Color(0xFF2D1E18),
    gold = Color(0xFFD5A958),
    goldLip = Color(0xFF8F6B28),
    goldTint = Color(0xFF2B2314),
    sky = Color(0xFF5CA2CF),
    skyLip = Color(0xFF255B7E),
    skyTint = Color(0xFF13263B),
    coral = Color(0xFFD96474),
    coralLip = Color(0xFF8D303D),
    coralTint = Color(0xFF33181E),
    violet = Color(0xFF8E7BB8),
    violetLip = Color(0xFF4F3E73),
    violetTint = Color(0xFF1F1930),
    teal = Color(0xFF4B96A6),
    tealLip = Color(0xFF205460),
    tangerine = Color(0xFFDA804F),
    tangerineLip = Color(0xFF9E5128),
    cardBorder = MidnightBorder,
    success = Color(0xFF3BA889),
    successLip = Color(0xFF1B644F),
    successTint = Color(0xFF102A24),
    isDark = true,
)

val LocalVaidyaColors = staticCompositionLocalOf { LightExtended }

private val LightColorScheme = lightColorScheme(
    primary = RoyalIndigo,
    onPrimary = Color.White,
    primaryContainer = RoyalIndigoSoft,
    onPrimaryContainer = RoyalIndigoDeep,
    secondary = SaffronTinge,
    onSecondary = Color.White,
    secondaryContainer = SaffronWash,
    onSecondaryContainer = SaffronDeep,
    tertiary = AntiqueGold,
    onTertiary = Color(0xFF2F2007),
    tertiaryContainer = AntiqueGoldWash,
    onTertiaryContainer = AntiqueGoldDeep,
    error = GarnetAlert,
    onError = Color.White,
    errorContainer = GarnetWash,
    onErrorContainer = GarnetDeep,
    background = SilkCanvas,
    onBackground = RoyalInk,
    surface = IvorySurface,
    onSurface = RoyalInk,
    surfaceVariant = SilkSurfaceVariant,
    onSurfaceVariant = RoyalInkMuted,
    outline = SilkBorder,
    outlineVariant = Color(0xFFEAE5DC),
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF5680BF),
    onPrimary = Color(0xFF061020),
    primaryContainer = Color(0xFF182B4A),
    onPrimaryContainer = Color(0xFFD5E3F7),
    secondary = Color(0xFFDA804F),
    onSecondary = Color(0xFF2A1205),
    secondaryContainer = Color(0xFF311F16),
    onSecondaryContainer = Color(0xFFFAD8C4),
    tertiary = Color(0xFFD5A958),
    onTertiary = Color(0xFF2C1E05),
    tertiaryContainer = Color(0xFF2E2514),
    onTertiaryContainer = Color(0xFFF6E3BD),
    error = Color(0xFFD96474),
    onError = Color(0xFF340910),
    errorContainer = Color(0xFF3A1A21),
    onErrorContainer = Color(0xFFF8CDD3),
    background = MidnightCanvas,
    onBackground = IvoryInk,
    surface = MidnightSurface,
    onSurface = IvoryInk,
    surfaceVariant = MidnightSurfaceVariant,
    onSurfaceVariant = SlateInkMuted,
    outline = MidnightBorder,
    outlineVariant = Color(0xFF1C2C46),
)

val VaidyaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

object VaidyaTheme {
    val colors: VaidyaExtendedColors
        @Composable get() = LocalVaidyaColors.current
}

@Composable
fun VaidyaAppTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extended = if (darkTheme) DarkExtended else LightExtended

    CompositionLocalProvider(LocalVaidyaColors provides extended) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = VaidyaTypography,
            shapes = VaidyaShapes,
            content = content,
        )
    }
}
