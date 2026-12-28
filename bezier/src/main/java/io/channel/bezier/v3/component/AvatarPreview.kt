package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.typography.BezierTypo

@Composable
private fun AvatarMatrix(
        enabled: Boolean,
        showBorder: Boolean,
        status: StatusType?,
) {
    val previewImage = ColorPainter(Color(0xFFB6CED6))

    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceLow)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AvatarSize.entries.forEach { size ->
                Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(modifier = Modifier.size(width = 64.dp, height = 24.dp), contentAlignment = Alignment.CenterStart) {
                        BezierText(
                                text = size.name.removePrefix("Size"),
                                typo = BezierTypo.TextMedium,
                                color = BezierTheme.colorsV3.textNeutralDefault,
                        )
                    }
                    Avatar(
                            image = previewImage,
                            size = size,
                            enabled = enabled,
                            showBorder = showBorder,
                            status = status,
                            contentDescription = "preview",
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 320, heightDp = 1200)
@Composable
private fun AvatarMatrixDefaultPreview() = AvatarMatrix(enabled = true, showBorder = false, status = null)

@Preview(showBackground = true, widthDp = 320, heightDp = 1200)
@Composable
private fun AvatarMatrixDisabledPreview() = AvatarMatrix(enabled = false, showBorder = false, status = null)

@Preview(showBackground = true, widthDp = 320, heightDp = 1200)
@Composable
private fun AvatarMatrixBorderStatusPreview() = AvatarMatrix(enabled = true, showBorder = true, status = StatusType.Online)

@Preview(showBackground = true, widthDp = 320, heightDp = 1200, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun AvatarMatrixDarkPreview() = AvatarMatrix(enabled = true, showBorder = true, status = StatusType.OnlineDnd)
