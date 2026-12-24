package com.noor.islamicforkids.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Warm Islamic Kids Palette
val EmeraldDark = Color(0xFF0B5D56)
val EmeraldPrimary = Color(0xFF0F766E)
val EmeraldLight = Color(0xFF14B8A6)
val EmeraldSoft = Color(0xFFD9F5F0)

val AmberGold = Color(0xFFD97706)
val AmberBright = Color(0xFFF59E0B)
val AmberSoft = Color(0xFFFEF3C7)

val IvoryBg = Color(0xFFFAF6EE)
val CardWhite = Color(0xFFFFFFFF)
val WarmBorder = Color(0xFFE7DFCF)
val TextPrimary = Color(0xFF1F2937)
val TextSecondary = Color(0xFF5B6472)

val SkyBlue = Color(0xFF0284C7)
val SkySoft = Color(0xFFE0F2FE)

val PlumPurple = Color(0xFF7C3AED)
val PlumSoft = Color(0xFFEDE9FE)

val RoseCoral = Color(0xFFE11D48)
val RoseSoft = Color(0xFFFFE4E6)

val MintGreen = Color(0xFF16A34A)
val MintSoft = Color(0xFFDCFCE7)

val OrangeWarm = Color(0xFFEA580C)
val OrangeSoft = Color(0xFFFFEDD5)

private val NoorColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = Color.White,
    primaryContainer = EmeraldSoft,
    onPrimaryContainer = EmeraldDark,
    secondary = AmberGold,
    onSecondary = Color.White,
    secondaryContainer = AmberSoft,
    onSecondaryContainer = Color(0xFF78350F),
    tertiary = SkyBlue,
    onTertiary = Color.White,
    background = IvoryBg,
    onBackground = TextPrimary,
    surface = CardWhite,
    onSurface = TextPrimary,
    surfaceVariant = Color(0xFFF3EDE0),
    onSurfaceVariant = TextSecondary,
    outline = WarmBorder
)

val NoorTypography = Typography(
    headlineLarge = TextStyle(
        fontSize = 28.sp,
        fontWeight = FontWeight.ExtraBold,
        lineHeight = 40.sp,
        color = TextPrimary
    ),
    headlineMedium = TextStyle(
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 32.sp,
        color = TextPrimary
    ),
    titleLarge = TextStyle(
        fontSize = 19.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 28.sp,
        color = TextPrimary
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 24.sp,
        color = TextPrimary
    ),
    bodyLarge = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 28.sp,
        color = TextPrimary
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 22.sp,
        color = TextSecondary
    ),
    labelLarge = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 16.sp
    )
)

val NoorShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun NoorIslamicKidsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NoorColorScheme,
        typography = NoorTypography,
        shapes = NoorShapes,
        content = content
    )
}
