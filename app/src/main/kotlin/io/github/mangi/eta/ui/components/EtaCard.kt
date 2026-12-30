package io.github.mangi.eta.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.CardDefaults
import top.yukonga.miuix.kmp.squircle.squircleBorder
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.utils.PressFeedbackType

internal val EtaCardRadius = 22.dp

/** 高光和描边由外层绘制，点击与无障碍语义沿用原生卡片。 */
@Composable
internal fun EtaCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = EtaCardRadius,
    insideMargin: PaddingValues = PaddingValues(0.dp),
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val palette = MiuixTheme.colorScheme
    val dark = palette.surface.luminance() < 0.5f
    val tint = if (onClick == null) {
        palette.surfaceContainer
    } else {
        lerp(palette.surfaceContainer, palette.primary, 0.065f)
    }
    val edge = if (onClick == null) {
        palette.onSurface.copy(alpha = if (dark) 0.095f else 0.075f)
    } else {
        palette.primary.copy(alpha = 0.19f)
    }
    val shape = RoundedCornerShape(cornerRadius)
    val highlight = remember(dark) {
        Brush.linearGradient(
            listOf(
                Color.White.copy(alpha = if (dark) 0.32f else 0.88f),
                Color.White.copy(alpha = 0.07f),
                Color.White.copy(alpha = if (dark) 0.16f else 0.54f),
            ),
        )
    }
    val frame = modifier
        .clip(shape)
        .border(0.85.dp, highlight, shape)
        .squircleBorder(width = 0.75.dp, color = edge, cornerRadius = cornerRadius)
        .drawWithCache {
            val shine = Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = if (dark) 0.105f else 0.23f),
                    Color.Transparent,
                    Color.White.copy(alpha = 0.03f),
                ),
                end = Offset(size.width, minOf(size.width, size.height)),
            )
            onDrawBehind {
                drawRect(tint.copy(alpha = 0.82f))
                drawRect(shine)
            }
        }
    val colors = CardDefaults.defaultColors(color = Color.Transparent)
    if (onClick == null) {
        Card(
            modifier = frame,
            cornerRadius = cornerRadius,
            insideMargin = insideMargin,
            colors = colors,
            content = content,
        )
    } else {
        Card(
            modifier = frame,
            cornerRadius = cornerRadius,
            insideMargin = insideMargin,
            colors = colors,
            pressFeedbackType = PressFeedbackType.Sink,
            showIndication = true,
            onClick = onClick,
            content = content,
        )
    }
}
