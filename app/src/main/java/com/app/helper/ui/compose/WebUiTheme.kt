package com.app.helper.ui.compose

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * WebUI 风格配色：与后台（upload_detail.php / zh.html）完全一致
 *   bg #0F1320 / 卡片 #171C2C / 分隔线 #242B40
 *   文字 #E8ECF6 / 次要 #8B95A7
 *   主色 #6C8CFF / 成功 #37D67A / 危险 #FF6B6B
 */
private val WebDark = darkColorScheme(
    primary = Color(0xFF6C8CFF),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF222A40),
    onPrimaryContainer = Color(0xFFE8ECF6),

    secondary = Color(0xFF37D67A),
    onSecondary = Color(0xFF06170F),
    secondaryContainer = Color(0xFF1B2233),
    onSecondaryContainer = Color(0xFFE8ECF6),

    tertiary = Color(0xFF8B95A7),
    onTertiary = Color(0xFF0F1320),

    background = Color(0xFF0F1320),
    onBackground = Color(0xFFE8ECF6),

    surface = Color(0xFF171C2C),
    onSurface = Color(0xFFE8ECF6),
    surfaceVariant = Color(0xFF1B2233),
    onSurfaceVariant = Color(0xFF8B95A7),

    outline = Color(0xFF242B40),
    outlineVariant = Color(0xFF242B40),

    error = Color(0xFFFF6B6B),
    onError = Color(0xFF1A0A0A),
    errorContainer = Color(0xFF3A1A1D),
    onErrorContainer = Color(0xFFFFD9D9)
)

@Composable
fun WebUiTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = WebDark, content = content)
}
