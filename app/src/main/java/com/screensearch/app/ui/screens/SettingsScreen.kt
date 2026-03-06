package com.screensearch.app.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.*
import com.screensearch.app.ui.theme.*

data class SettingsToggle(val key: String, val default: Boolean = false)
data class SettingsItem(
    val icon: ImageVector,
    val label: String,
    val description: String = "",
    val toggle: SettingsToggle? = null,
    val chevron: Boolean = false,
    val accent: Boolean = false,
    val danger: Boolean = false,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen() {
    var aiAnalysis   by remember { mutableStateOf(true) }
    var autoOrganise by remember { mutableStateOf(false) }
    var notifications by remember { mutableStateOf(true) }
    var haptics      by remember { mutableStateOf(true) }
    var iCloud       by remember { mutableStateOf(false) }
    var faceId       by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = Void,
        topBar = {
            TopAppBar(
                title = {
                    Text("Settings", style = MaterialTheme.typography.headlineLarge, color = OnSurface)
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Void),
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            // Profile card
            ProfileCard()

            // AI Features
            SettingsSection(
                title = "AI Features",
                items = listOf(
                    SettingsItem(
                        icon        = Icons.Default.AutoAwesome,
                        label       = "AI Analysis",
                        description = "Automatically analyse saved screenshots",
                        toggle      = SettingsToggle("ai"),
                        accent      = true,
                    ),
                    SettingsItem(
                        icon        = Icons.Default.FolderSpecial,
                        label       = "Auto-Organise",
                        description = "Sort screenshots into smart folders",
                        toggle      = SettingsToggle("auto"),
                    ),
                    SettingsItem(
                        icon        = Icons.Default.Psychology,
                        label       = "AI Model",
                        description = "Claude 3 Sonnet",
                        chevron     = true,
                    ),
                ),
                toggleValues = mapOf(
                    "ai"   to aiAnalysis,
                    "auto" to autoOrganise,
                ),
                onToggle = { key, v ->
                    when (key) {
                        "ai"   -> aiAnalysis   = v
                        "auto" -> autoOrganise = v
                    }
                },
            )

            // Notifications
            SettingsSection(
                title = "Notifications",
                items = listOf(
                    SettingsItem(
                        icon        = Icons.Default.Notifications,
                        label       = "Push Notifications",
                        description = "New screenshot suggestions",
                        toggle      = SettingsToggle("notif"),
                    ),
                    SettingsItem(
                        icon        = Icons.Default.Vibration,
                        label       = "Haptics",
                        description = "Tactile feedback on actions",
                        toggle      = SettingsToggle("haptics"),
                    ),
                ),
                toggleValues = mapOf(
                    "notif"  to notifications,
                    "haptics" to haptics,
                ),
                onToggle = { key, v ->
                    when (key) {
                        "notif"  -> notifications = v
                        "haptics" -> haptics = v
                    }
                },
            )

            // Storage & Sync
            SettingsSection(
                title = "Storage & Sync",
                items = listOf(
                    SettingsItem(
                        icon        = Icons.Default.Cloud,
                        label       = "iCloud Sync",
                        description = "Backup screenshots to cloud",
                        toggle      = SettingsToggle("icloud"),
                    ),
                    SettingsItem(
                        icon        = Icons.Default.Storage,
                        label       = "Storage Used",
                        description = "2.4 GB of 15 GB",
                        chevron     = true,
                    ),
                    SettingsItem(
                        icon        = Icons.Default.DeleteSweep,
                        label       = "Clear Cache",
                        description = "Free 340 MB",
                        chevron     = true,
                    ),
                ),
                toggleValues = mapOf("icloud" to iCloud),
                onToggle = { key, v -> if (key == "icloud") iCloud = v },
            )

            // Privacy
            SettingsSection(
                title = "Privacy & Security",
                items = listOf(
                    SettingsItem(
                        icon        = Icons.Default.Fingerprint,
                        label       = "Face ID / Biometrics",
                        description = "Lock app with biometrics",
                        toggle      = SettingsToggle("faceid"),
                    ),
                    SettingsItem(
                        icon        = Icons.Default.Policy,
                        label       = "Privacy Policy",
                        chevron     = true,
                    ),
                    SettingsItem(
                        icon        = Icons.Default.DeleteForever,
                        label       = "Delete All Data",
                        danger      = true,
                        chevron     = true,
                    ),
                ),
                toggleValues = mapOf("faceid" to faceId),
                onToggle = { key, v -> if (key == "faceid") faceId = v },
            )

            // Version footer
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("ScreenSearch", style = MaterialTheme.typography.labelLarge, color = OnSurfaceLow)
                    Text("Version 1.0.0 (42)", style = MaterialTheme.typography.labelSmall, color = OnSurfaceLow)
                }
            }

            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun ProfileCard() {
    Card(
        shape  = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDeep),
    ) {
        Row(
            modifier             = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment    = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(
                        androidx.compose.ui.graphics.Brush.radialGradient(
                            listOf(Accent, AccentSoft.copy(alpha = 0.3f))
                        )
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text("JC", style = MaterialTheme.typography.titleLarge, color = Color.White)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("Jane Cooper", style = MaterialTheme.typography.titleLarge, color = OnSurface)
                Text("jane@example.com", style = MaterialTheme.typography.bodyMedium, color = OnSurfaceMid)
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(AccentGlow)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
            ) {
                Text("Pro", style = MaterialTheme.typography.labelLarge, color = AccentSoft)
            }
        }
    }
}

@Composable
private fun SettingsSection(
    title: String,
    items: List<SettingsItem>,
    toggleValues: Map<String, Boolean> = emptyMap(),
    onToggle: (String, Boolean) -> Unit = { _, _ -> },
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            title,
            style    = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
            color    = OnSurfaceLow,
            modifier = Modifier.padding(start = 4.dp, bottom = 4.dp),
        )
        Card(
            shape  = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceDeep),
        ) {
            Column {
                items.forEachIndexed { idx, item ->
                    SettingsRow(
                        item         = item,
                        toggleValue  = item.toggle?.key?.let { toggleValues[it] } ?: false,
                        onToggle     = { v -> item.toggle?.key?.let { onToggle(it, v) } },
                    )
                    if (idx < items.lastIndex) {
                        Divider(
                            color     = SurfaceHigh,
                            thickness = 0.5.dp,
                            modifier  = Modifier.padding(start = 56.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsRow(
    item: SettingsItem,
    toggleValue: Boolean,
    onToggle: (Boolean) -> Unit,
) {
    val iconTint = when {
        item.danger -> ErrorRed
        item.accent -> Accent
        else        -> AccentSoft
    }
    val labelColor = if (item.danger) ErrorRed else OnSurface

    Row(
        modifier             = Modifier
            .fillMaxWidth()
            .clickable {}
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment    = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(iconTint.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(item.icon, null, tint = iconTint, modifier = Modifier.size(18.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(item.label, style = MaterialTheme.typography.titleMedium, color = labelColor)
            if (item.description.isNotEmpty()) {
                Text(item.description, style = MaterialTheme.typography.bodyMedium, color = OnSurfaceMid)
            }
        }
        when {
            item.toggle != null -> Switch(
                checked         = toggleValue,
                onCheckedChange = onToggle,
                colors          = SwitchDefaults.colors(
                    checkedThumbColor  = Color.White,
                    checkedTrackColor  = Accent,
                    uncheckedTrackColor = SurfaceHigh,
                ),
            )
            item.chevron -> Icon(
                Icons.Default.ChevronRight,
                null,
                tint = OnSurfaceLow,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}
