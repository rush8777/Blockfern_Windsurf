package com.screensearch.app.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*
import com.screensearch.app.data.*
import com.screensearch.app.ui.components.*
import com.screensearch.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiscoverScreen(onScreenshotClick: (Int) -> Unit) {
    var query           by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(0) }

    val featured = sampleScreenshots.take(4)
    val trending = sampleTrending

    Scaffold(
        containerColor = Void,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Discover",
                        style = MaterialTheme.typography.headlineLarge,
                        color = OnSurface,
                    )
                },
                actions = {
                    AvatarPlaceholder("JC", Accent, 36.dp)
                    Spacer(Modifier.width(16.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Void),
            )
        }
    ) { padding ->
        LazyColumn(
            modifier            = Modifier.padding(padding).fillMaxSize(),
            contentPadding      = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            // Search bar
            item {
                SearchBar(
                    query         = query,
                    onQueryChange = { query = it },
                    modifier      = Modifier.padding(horizontal = 16.dp),
                )
            }

            // Category chips
            item {
                LazyRow(
                    contentPadding      = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    itemsIndexed(sampleCategories) { idx, cat ->
                        CategoryChip(
                            label    = cat.label,
                            icon     = cat.icon,
                            selected = idx == selectedCategory,
                            onClick  = { selectedCategory = idx },
                        )
                    }
                }
            }

            // Featured banner
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SectionHeader(title = "Exploring the Future of AI", action = "See all")
                    Spacer(Modifier.height(12.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(featured) { shot ->
                            FeaturedTile(shot, onClick = { onScreenshotClick(shot.id) })
                        }
                    }
                }
            }

            // Trending section header
            item {
                Row(
                    modifier             = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment    = Alignment.CenterVertically,
                ) {
                    Text(
                        "Trending now",
                        style = MaterialTheme.typography.titleMedium,
                        color = OnSurface,
                    )
                    Icon(
                        Icons.Default.MoreHoriz,
                        contentDescription = null,
                        tint = OnSurfaceMid,
                    )
                }
            }

            // Trending posts
            items(trending) { post ->
                TrendingCard(post, onScreenshotClick)
            }
        }
    }
}

// ── Featured tile ────────────────────────────────────────────────────────────

@Composable
fun FeaturedTile(shot: Screenshot, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(width = 90.dp, height = 110.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(
                Brush.linearGradient(
                    listOf(Color(shot.colorHex), Color(shot.colorHex2)),
                    start = Offset.Zero,
                    end   = Offset(0f, Float.POSITIVE_INFINITY),
                )
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.BottomStart,
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawRect(
                Brush.verticalGradient(listOf(Color.Transparent, Color(0xAA000000)))
            )
        }
        Text(
            text     = shot.title,
            style    = MaterialTheme.typography.labelSmall,
            color    = OnSurface,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(8.dp),
        )
    }
}

// ── Trending card ────────────────────────────────────────────────────────────

@Composable
fun TrendingCard(post: TrendingPost, onScreenshotClick: (Int) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape    = RoundedCornerShape(20.dp),
        colors   = CardDefaults.cardColors(containerColor = SurfaceDeep),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Author row
            Row(
                verticalAlignment    = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                AvatarPlaceholder(
                    initials = post.author.take(2),
                    color    = Color(post.coverColorA),
                    size     = 38.dp,
                )
                Column {
                    Text(
                        post.author,
                        style = MaterialTheme.typography.titleMedium,
                        color = OnSurface,
                    )
                    Text(
                        "Posted in u8s · ${post.timeAgo}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OnSurfaceMid,
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text  = post.snippet,
                style = MaterialTheme.typography.bodyLarge,
                color = OnSurface,
                maxLines = 3,
            )
            Spacer(Modifier.height(12.dp))
            // Cover art strip
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    post.coverColorA to 0.45f,
                    post.coverColorB to 0.35f,
                    0xFF2A2A3A.toLong() to 0.20f,
                ).forEach { (color, weight) ->
                    Box(
                        modifier = Modifier
                            .weight(weight)
                            .height(100.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(color))
                    )
                }
            }
        }
    }
}
