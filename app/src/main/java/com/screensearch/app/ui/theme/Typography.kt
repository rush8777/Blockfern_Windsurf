package com.screensearch.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val AppTypography = Typography(
    displayLarge = TextStyle(
        fontFamily   = FontFamily.Default,
        fontWeight   = FontWeight.W800,
        fontSize     = 32.sp,
        lineHeight   = 38.sp,
        letterSpacing = (-0.5).sp,
        color         = OnSurface,
    ),
    headlineLarge = TextStyle(
        fontFamily   = FontFamily.Default,
        fontWeight   = FontWeight.W700,
        fontSize     = 24.sp,
        lineHeight   = 30.sp,
        letterSpacing = (-0.25).sp,
        color         = OnSurface,
    ),
    headlineMedium = TextStyle(
        fontFamily   = FontFamily.Default,
        fontWeight   = FontWeight.W600,
        fontSize     = 20.sp,
        lineHeight   = 26.sp,
        color         = OnSurface,
    ),
    titleLarge = TextStyle(
        fontFamily   = FontFamily.Default,
        fontWeight   = FontWeight.W700,
        fontSize     = 18.sp,
        lineHeight   = 24.sp,
        color         = OnSurface,
    ),
    titleMedium = TextStyle(
        fontFamily   = FontFamily.Default,
        fontWeight   = FontWeight.W600,
        fontSize     = 15.sp,
        lineHeight   = 20.sp,
        color         = OnSurface,
    ),
    bodyLarge = TextStyle(
        fontFamily   = FontFamily.Default,
        fontWeight   = FontWeight.W400,
        fontSize     = 15.sp,
        lineHeight   = 22.sp,
        color         = OnSurface,
    ),
    bodyMedium = TextStyle(
        fontFamily   = FontFamily.Default,
        fontWeight   = FontWeight.W400,
        fontSize     = 13.sp,
        lineHeight   = 18.sp,
        color         = OnSurfaceMid,
    ),
    labelLarge = TextStyle(
        fontFamily   = FontFamily.Default,
        fontWeight   = FontWeight.W600,
        fontSize     = 13.sp,
        lineHeight   = 18.sp,
        letterSpacing = 0.1.sp,
        color         = OnSurface,
    ),
    labelSmall = TextStyle(
        fontFamily   = FontFamily.Default,
        fontWeight   = FontWeight.W500,
        fontSize     = 11.sp,
        lineHeight   = 14.sp,
        letterSpacing = 0.5.sp,
        color         = OnSurfaceMid,
    ),
)
