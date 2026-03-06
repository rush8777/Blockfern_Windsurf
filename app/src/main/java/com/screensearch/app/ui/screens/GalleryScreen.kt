package com.screensearch.app.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.staggeredgrid.*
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
import com.screensearch.app.data.*
import com.screensearch.app.ui.components.*
import com.screensearch.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun GalleryScreen(onItemClick: (Int) -> Unit) {
    var selectionMode by remember { mutableStateOf(false) }
    val selected      = remember { mutableStateListOf<Int>() }

    // Group by date label
    val todayItems = sampleScreenshots.filter { it.timestamp.startsWith("Today") }
    val nov19Items = sampleScreenshots.filter { it.timestamp.startsWith("Nov 19") }
    val nov18Items = sampleScreenshots.filter { it.timestamp.startsWith("Nov 18") }

    Scaffold(
        containerColor = Void,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.ArrowBack, null, tint = OnSurfaceMid)
                    }
                },
                title = {
                    Text(
                        "Gallery",
                        style = MaterialTheme.typography.headlineLarge,
                        color = OnSurface,
                    )
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Notifications, null, tint = OnSurfaceMid)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Void),
            )
        }
    ) { padding ->
        LazyVerticalStaggeredGrid(
            columns             = StaggeredGridCells.Fixed(2),
            modifier            = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalItemSpacing   = 12.dp,
        ) {
            // Recent header
            item(span = StaggeredGridItemSpan.FullLine) {
                Row(
                    modifier             = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment    = Alignment.CenterVertically,
                ) {
                    Text(
                        "Recent",
                        style = MaterialTheme.typography.headlineMedium,
                        color = OnSurface,
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(SurfaceMid)
                            .clickable { selectionMode = !selectionMode }
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Text(
                            if (selectionMode) "Done" else "Select",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selectionMode) Accent else OnSurfaceMid,
                        )
                    }
                }
            }

            // Today section
            item(span = StaggeredGridItemSpan.FullLine) {
                Spacer(Modifier.height(4.dp))
                Text("Today", style = MaterialTheme.typography.labelLarge, color = OnSurfaceMid)
            }

            // Today row — 4 small squares in one row
            item(span = StaggeredGridItemSpan.FullLine) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    todayItems.forEach { shot ->
                        SmallTile(
                            shot      = shot,
                            selected  = shot.id in selected,
                            selMode   = selectionMode,
                            modifier  = Modifier.weight(1f),
                            onClick   = {
                                if (selectionMode) {
                                    if (shot.id in selected) selected.remove(shot.id)
                                    else selected.add(shot.id)
                                } else onItemClick(shot.id)
                            },
                        )
                    }
                }
            }

            // Nov 19 section
            item(span = StaggeredGridItemSpan.FullLine) {
                Text("Nov 19", style = MaterialTheme.typography.labelLarge, color = OnSurfaceMid)
            }

            // Staggered items for Nov 19
            items(nov19Items) { shot ->
                StaggeredTile(
                    shot     = shot,
                    selected = shot.id in selected,
                    selMode  = selectionMode,
                    onClick  = {
                        if (selectionMode) {
                            if (shot.id in selected) selected.remove(shot.id)
                            else selected.add(shot.id)
                        } else onItemClick(shot.id)
                    },
                )
            }

            // Nov 18 section
            item(span = StaggeredGridItemSpan.FullLine) {
                Text("Nov 18", style = MaterialTheme.typography.labelLarge, color = OnSurfaceMid)
            }

            items(nov18Items) { shot ->
                StaggeredTile(
                    shot     = shot,
                    selected = shot.id in selected,
                    selMode  = selectionMode,
                    onClick  = {
                        if (selectionMode) {
                            if (shot.id in selected) selected.remove(shot.id)
                            else selected.add(shot.id)
                        } else onItemClick(shot.id)
                    },
                )
            }

            item(span = StaggeredGridItemSpan.FullLine) {
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

// ── Small square tile (Today row) ────────────────────────────────────────────

@Composable
fun SmallTile(
    shot: Screenshot,
    selected: Boolean,
    selMode: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(12.dp))
            .background(
                Brush.linearGradient(
                    listOf(Color(shot.colorHex), Color(shot.colorHex2)),
                    start = Offset.Zero,
                    end   = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
                )
            )
            .clickable(onClick = onClick)
            .then(
                if (selected) Modifier.border(2.5.dp, Accent, RoundedCornerShape(12.dp))
                else Modifier
            ),
        contentAlignment = Alignment.TopEnd,
    ) {
        if (selMode) {
            Box(
                modifier = Modifier
                    .padding(6.dp)
                    .size(18.dp)
                    .clip(CircleShape)
                    .background(if (selected) Accent else SurfaceHigh.copy(alpha = 0.7f))
                    .border(1.5.dp, if (selected) Accent else OnSurfaceLow, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                if (selected) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(10.dp),
                    )
                }
            }
        }
    }
}

// ── Staggered tile ───────────────────────────────────────────────────────────

@Composable
fun StaggeredTile(
    shot: Screenshot,
    selected: Boolean,
    selMode: Boolean,
    onClick: () -> Unit,
) {
    // Alternate aspect ratios for staggered feel
    val ratio = if (shot.id % 3 == 0) 0.65f else if (shot.id % 2 == 0) 0.85f else 1.1f

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(ratio)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.linearGradient(
                    listOf(Color(shot.colorHex), Color(shot.colorHex2)),
                    start = Offset.Zero,
                    end   = Offset(0f, Float.POSITIVE_INFINITY),
                )
            )
            .clickable(onClick = onClick)
            .then(
                if (selected) Modifier.border(2.5.dp, Accent, RoundedCornerShape(16.dp))
                else Modifier
            ),
        contentAlignment = Alignment.BottomStart,
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawRect(Brush.verticalGradient(listOf(Color.Transparent, Color(0xBB000000))))
        }
        Column(modifier = Modifier.padding(10.dp)) {
            Text(
                text     = shot.title,
                style    = MaterialTheme.typography.labelLarge,
                color    = OnSurface,
                maxLines = 1,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
            )
            Text(
                text  = shot.appSource,
                style = MaterialTheme.typography.labelSmall,
                color = OnSurfaceMid,
            )
        }
        if (selMode) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(if (selected) Accent else SurfaceHigh.copy(alpha = 0.7f))
                    .border(1.5.dp, if (selected) Accent else OnSurfaceLow, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                if (selected) {
                    Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(12.dp))
                }
            }
        }
    }
}
