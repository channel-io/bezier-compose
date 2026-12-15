package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme

@Composable
private fun AvatarGroupMatrix() {
    val previewPainters: List<Painter> = listOf(
            ColorPainter(Color(0xFFB6CED6)),
            ColorPainter(Color(0xFFD6BFB6)),
            ColorPainter(Color(0xFFB6D6BF)),
            ColorPainter(Color(0xFFCFB6D6)),
            ColorPainter(Color(0xFFD6CCB6)),
    )

    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceLow)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            listOf(AvatarGroupSize.Size20, AvatarGroupSize.Size24).forEach { size ->
                listOf(AvatarGroupEllipsisType.Icon, AvatarGroupEllipsisType.Count).forEach { ellipsisType ->
                    Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        AvatarGroup(
                                avatars = previewPainters,
                                size = size,
                                ellipsisType = ellipsisType,
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
private fun AvatarGroupMatrixPreview() = AvatarGroupMatrix()

@Preview(showBackground = true, widthDp = 320, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun AvatarGroupMatrixDarkPreview() = AvatarGroupMatrix()
