package com.screensearch.app.data

import androidx.compose.ui.graphics.Color

data class Screenshot(
    val id: Int,
    val title: String,
    val appSource: String,
    val timestamp: String,
    val tags: List<String>,
    val colorHex: Long,         // placeholder color for the image tile
    val colorHex2: Long = 0xFF252535,
    val aiSummary: String = "",
)

data class TrendingPost(
    val id: Int,
    val author: String,
    val timeAgo: String,
    val snippet: String,
    val tags: List<String>,
    val coverColorA: Long,
    val coverColorB: Long,
)

data class CategoryChip(
    val label: String,
    val icon: String,
)

// ── Sample data ──────────────────────────────────────────────────────────────

val sampleCategories = listOf(
    CategoryChip("All", "🔮"),
    CategoryChip("AI Art", "🎨"),
    CategoryChip("Design", "✏️"),
    CategoryChip("Code", "💻"),
    CategoryChip("Notes", "📝"),
    CategoryChip("Social", "💬"),
    CategoryChip("Finance", "📊"),
)

val sampleScreenshots = listOf(
    Screenshot(1,  "Metaverse UI Concept",   "Figma",       "Today, 9:41",  listOf("UI","3D","Dark"),    0xFF4B3FA0, 0xFF2A1F6E, "A futuristic dark-themed metaverse dashboard with holographic panels."),
    Screenshot(2,  "Avatar Generator",       "Midjourney",  "Today, 8:12",  listOf("AI","Avatar"),       0xFF1A3A5C, 0xFF0D2240, "AI-generated stylised character portrait with dramatic lighting."),
    Screenshot(3,  "Code Review Thread",     "GitHub",      "Today, 7:55",  listOf("Code","PR"),         0xFF1A2A1A, 0xFF0D1A0D, "Pull request discussion with inline diff highlighting."),
    Screenshot(4,  "3D Character — Hero",    "Blender",     "Nov 19, 22:10",listOf("3D","Art"),          0xFF1E3A4A, 0xFF0D2030, "Cartoon hero character with blue hat, rendered in Blender EEVEE."),
    Screenshot(5,  "Monster Mascot",         "ZBrush",      "Nov 19, 21:30",listOf("3D","Character"),    0xFF0D1F3C, 0xFF060F1F, "Blue monster with horns, stylised low-poly concept art."),
    Screenshot(6,  "Fashion Kid",            "Midjourney",  "Nov 19, 20:00",listOf("AI","Fashion"),      0xFF2A2A2A, 0xFF111111, "Cool kid with sunglasses in urban streetwear aesthetic."),
    Screenshot(7,  "Backpack Character",     "Adobe",       "Nov 19, 19:00",listOf("AI","Chibi"),        0xFF1C3030, 0xFF0A1A1A, "Chibi character carrying a nao-branded backpack."),
    Screenshot(8,  "Portrait Study",         "Procreate",   "Nov 18, 14:00",listOf("Art","Portrait"),    0xFF2A1A2A, 0xFF150D15, "Digital oil painting portrait with dramatic chiaroscuro lighting."),
    Screenshot(9,  "Dashboard Analytics",    "Figma",       "Nov 18, 11:20",listOf("UI","Data"),         0xFF1A1A3A, 0xFF0D0D20, "SaaS analytics dashboard with gradient charts and KPI cards."),
    Screenshot(10, "Typography Poster",      "Illustrator", "Nov 17, 16:45",listOf("Design","Type"),     0xFF3A2A1A, 0xFF1F150D, "Bold editorial poster with oversized typography and grid layout."),
    Screenshot(11, "Neon City Concept",      "Midjourney",  "Nov 17, 10:00",listOf("AI","Concept"),      0xFF0D1F2A, 0xFF060F14, "Cyberpunk city street with neon signs and rain reflections."),
    Screenshot(12, "Expense Tracker",        "Notion",      "Nov 16, 09:30",listOf("Finance","Notes"),   0xFF1E1E1E, 0xFF111111, "Monthly expense tracking table with colour-coded categories."),
)

val sampleTrending = listOf(
    TrendingPost(1, "Jane Cooper",   "8s ago", "Discover adventure in Patagonia's peaks or serenity — province's @hamlets arrival",  listOf("Travel","AI"), 0xFF4B3FA0, 0xFF7B2FBE),
    TrendingPost(2, "Kristin Watson","11s ago","Uncover magic in Venice's canals or calm in the Swiss Alps with AI-curated guides",   listOf("Art","Places"),0xFF1A3A5C, 0xFF0D4F6A),
    TrendingPost(3, "Robert Fox",    "1m ago", "The metaverse is now accessible to everyone — dive into immersive AI experiences",    listOf("Tech","XR"),   0xFF2A1A3A, 0xFF4A1A6A),
)
