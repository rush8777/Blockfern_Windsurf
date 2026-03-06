package com.screensearch.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ── Dark color palette ──────────────────────────────────────────────────────
val Void          = Color(0xFF0A0A0F)   // true-black background
val SurfaceDeep   = Color(0xFF12121A)   // card / bottom bar
val SurfaceMid    = Color(0xFF1C1C28)   // elevated surface
val SurfaceHigh   = Color(0xFF252535)   // chip / input background
val Accent        = Color(0xFF7B6EF6)   // vivid violet — primary accent
val AccentSoft    = Color(0xFF9D93F8)   // lighter violet for icons/secondary
val AccentGlow    = Color(0x337B6EF6)   // translucent glow overlay
val OnSurface     = Color(0xFFE8E8F0)   // high-contrast text
val OnSurfaceMid  = Color(0xFF9898B0)   // secondary text / captions
val OnSurfaceLow  = Color(0xFF555570)   // placeholder / disabled
val ErrorRed      = Color(0xFFFF6B6B)
val TagAqua       = Color(0xFF3DD9D9)   // category tag highlight

private val DarkColors = darkColorScheme(
    primary          = Accent,
    onPrimary        = Color.White,
    primaryContainer = AccentGlow,
    secondary        = AccentSoft,
    onSecondary      = Void,
    background       = Void,
    onBackground     = OnSurface,
    surface          = SurfaceDeep,
    onSurface        = OnSurface,
    surfaceVariant   = SurfaceMid,
    onSurfaceVariant = OnSurfaceMid,
    outline          = SurfaceHigh,
    error            = ErrorRed,
)

@Composable
fun ScreenSearchTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        typography  = AppTypography,
        content     = content,
    )
}
