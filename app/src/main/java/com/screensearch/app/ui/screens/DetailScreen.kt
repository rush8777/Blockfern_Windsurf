package com.screensearch.app.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.*
import com.screensearch.app.data.sampleScreenshots
import com.screensearch.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(screenshotId: Int, onBack: () -> Unit) {
    val shot = sampleScreenshots.firstOrNull { it.id == screenshotId }
        ?: sampleScreenshots.first()

    var isFavourite by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Void)
            .verticalScroll(rememberScrollState()),
    ) {
        // Hero image area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
                .background(
                    Brush.linearGradient(
                        listOf(Color(shot.colorHex), Color(shot.colorHex2)),
                        start = Offset.Zero,
                        end   = Offset(0f, Float.POSITIVE_INFINITY),
                    )
                )
        ) {
            // Gradient fade to bottom
            Canvas(Modifier.fillMaxSize()) {
                drawRect(Brush.verticalGradient(
                    colors = listOf(Color.Transparent, Color.Transparent, Void)
                ))
            }

            // Glow orb
            Canvas(Modifier.fillMaxSize()) {
                drawCircle(
                    brush  = Brush.radialGradient(
                        listOf(Color(shot.colorHex).copy(alpha = 0.5f), Color.Transparent),
                        center = Offset(size.width * 0.5f, size.height * 0.3f),
                        radius = size.width * 0.6f,
                    ),
                )
            }

            // Nav row
            Row(
                modifier             = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment    = Alignment.CenterVertically,
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.Default.ArrowBack,
                        null,
                        tint = OnSurface,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(SurfaceDeep.copy(alpha = 0.7f))
                            .padding(8.dp),
                    )
                }
                Row {
                    IconButton(onClick = { isFavourite = !isFavourite }) {
                        Icon(
                            if (isFavourite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            null,
                            tint = if (isFavourite) ErrorRed else OnSurface,
                        )
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Share, null, tint = OnSurface)
                    }
                }
            }

            // App badge
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .clip(RoundedCornerShape(16.dp))
                    .background(SurfaceDeep.copy(alpha = 0.5f))
                    .padding(horizontal = 16.dp, vertical = 8.dp),
            ) {
                Text(
                    shot.appSource,
                    style = MaterialTheme.typography.titleMedium,
                    color = AccentSoft,
                )
            }
        }

        // Content
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(4.dp))
            Text(
                text  = shot.title,
                style = MaterialTheme.typography.displayLarge,
                color = OnSurface,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text  = shot.timestamp,
                style = MaterialTheme.typography.bodyMedium,
                color = OnSurfaceMid,
            )
            Spacer(Modifier.height(16.dp))

            // Tags
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                shot.tags.forEach { tag ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(AccentGlow)
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                    ) {
                        Text(tag, style = MaterialTheme.typography.labelLarge, color = AccentSoft)
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // AI Summary card
            Card(
                shape  = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceMid),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment     = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(Accent),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Default.AutoAwesome, null, tint = Color.White, modifier = Modifier.size(16.dp))
                        }
                        Text("AI Summary", style = MaterialTheme.typography.titleMedium, color = OnSurface)
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text  = shot.aiSummary.ifEmpty { "AI analysis not available for this screenshot yet. Tap 'Analyse' to generate a summary." },
                        style = MaterialTheme.typography.bodyLarge,
                        color = OnSurfaceMid,
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            // Metadata grid
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                MetaCard("Source",    shot.appSource,    Icons.Default.Apps,           Modifier.weight(1f))
                MetaCard("Saved",     shot.timestamp,    Icons.Default.CalendarToday,  Modifier.weight(1f))
            }
            Spacer(Modifier.height(12.dp))
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                MetaCard("Tags",      "${shot.tags.size} tags",   Icons.Default.Label,        Modifier.weight(1f))
                MetaCard("Category",  shot.tags.firstOrNull() ?: "–", Icons.Default.Category, Modifier.weight(1f))
            }

            Spacer(Modifier.height(28.dp))

            // Action buttons
            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape    = RoundedCornerShape(16.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = Accent),
            ) {
                Icon(Icons.Default.AutoAwesome, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Analyse with AI", style = MaterialTheme.typography.labelLarge)
            }

            Spacer(Modifier.height(12.dp))

            OutlinedButton(
                onClick  = {},
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape    = RoundedCornerShape(16.dp),
                border   = BorderStroke(1.5.dp, SurfaceHigh),
                colors   = ButtonDefaults.outlinedButtonColors(contentColor = OnSurface),
            ) {
                Icon(Icons.Default.Share, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Share", style = MaterialTheme.typography.labelLarge)
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
private fun MetaCard(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        shape    = RoundedCornerShape(14.dp),
        colors   = CardDefaults.cardColors(containerColor = SurfaceMid),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Icon(icon, null, tint = AccentSoft, modifier = Modifier.size(18.dp))
            Spacer(Modifier.height(8.dp))
            Text(label, style = MaterialTheme.typography.labelSmall, color = OnSurfaceLow)
            Text(
                value,
                style    = MaterialTheme.typography.labelLarge,
                color    = OnSurface,
                maxLines = 1,
            )
        }
    }
}
