package com.screensearch.app.ui.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*
import com.screensearch.app.data.Screenshot
import com.screensearch.app.ui.theme.*

// ── Search Bar ───────────────────────────────────────────────────────────────

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Search screenshots…",
) {
    TextField(
        value         = query,
        onValueChange = onQueryChange,
        modifier      = modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RoundedCornerShape(16.dp)),
        placeholder   = {
            Text(
                text  = placeholder,
                style = MaterialTheme.typography.bodyMedium,
                color = OnSurfaceLow,
            )
        },
        leadingIcon   = {
            Icon(
                imageVector        = Icons.Default.Search,
                contentDescription = "Search",
                tint               = OnSurfaceLow,
                modifier           = Modifier.size(20.dp),
            )
        },
        singleLine    = true,
        colors        = TextFieldDefaults.colors(
            focusedContainerColor   = SurfaceHigh,
            unfocusedContainerColor = SurfaceHigh,
            focusedIndicatorColor   = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedTextColor        = OnSurface,
            unfocusedTextColor      = OnSurface,
            cursorColor             = Accent,
        ),
    )
}

// ── Category Chip ────────────────────────────────────────────────────────────

@Composable
fun CategoryChip(
    label: String,
    icon: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val bgColor  = if (selected) Accent else SurfaceMid
    val txtColor = if (selected) Color.White else OnSurfaceMid

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp),
    ) {
        Row(
            verticalAlignment    = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text(text = icon, fontSize = 13.sp)
            Text(
                text  = label,
                style = MaterialTheme.typography.labelLarge,
                color = txtColor,
            )
        }
    }
}

// ── Screenshot Tile ──────────────────────────────────────────────────────────

@Composable
fun ScreenshotTile(
    screenshot: Screenshot,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(screenshot.colorHex),
                        Color(screenshot.colorHex2),
                    ),
                    start = Offset.Zero,
                    end   = Offset(0f, Float.POSITIVE_INFINITY),
                )
            )
            .clickable(onClick = onClick)
            .aspectRatio(0.75f),
        contentAlignment = Alignment.BottomStart,
    ) {
        // subtle noise-like overlay for depth
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color.Transparent, Color(0xCC000000))
                )
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
        ) {
            Text(
                text     = screenshot.title,
                style    = MaterialTheme.typography.labelLarge,
                color    = OnSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                screenshot.tags.take(2).forEach { tag ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(AccentGlow)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text  = tag,
                            style = MaterialTheme.typography.labelSmall,
                            color = AccentSoft,
                        )
                    }
                }
            }
        }
    }
}

// ── Section Header ───────────────────────────────────────────────────────────

@Composable
fun SectionHeader(
    title: String,
    action: String? = null,
    onAction: () -> Unit = {},
) {
    Row(
        modifier             = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment    = Alignment.CenterVertically,
    ) {
        Text(
            text  = title,
            style = MaterialTheme.typography.titleMedium,
            color = OnSurface,
        )
        if (action != null) {
            Text(
                text     = action,
                style    = MaterialTheme.typography.labelLarge,
                color    = Accent,
                modifier = Modifier.clickable(onClick = onAction),
            )
        }
    }
}

// ── Avatar Placeholder ───────────────────────────────────────────────────────

@Composable
fun AvatarPlaceholder(
    initials: String,
    color: Color = Accent,
    size: Dp = 36.dp,
) {
    Box(
        modifier         = Modifier
            .size(size)
            .clip(CircleShape)
            .background(color.copy(alpha = 0.25f))
            .border(1.5.dp, color.copy(alpha = 0.6f), CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text  = initials,
            style = MaterialTheme.typography.labelSmall,
            color = color,
        )
    }
}
