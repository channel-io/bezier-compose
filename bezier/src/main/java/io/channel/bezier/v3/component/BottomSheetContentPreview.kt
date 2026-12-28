package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.typography.BezierTypo

@Composable
private fun BottomSheetContentPreviewContent() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceLow)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            BottomSheetContentPreviewSurface {
                BottomSheetContent(
                        title = "Title",
                        description = "Description",
                        showGrabber = true,
                ) {
                    BottomSheetContentPreviewBody()
                }
            }

            BottomSheetContentPreviewSurface {
                BottomSheetContent(title = "Title") {
                    BottomSheetContentPreviewBody()
                }
            }

            BottomSheetContentPreviewSurface {
                BottomSheetContent(showGrabber = true) {
                    BottomSheetContentPreviewBody()
                }
            }
        }
    }
}

@Composable
private fun BottomSheetContentPreviewSurface(content: @Composable () -> Unit) {
    Box(
            modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                    .background(BezierTheme.colorsV3.surfaceDefault),
    ) {
        content()
    }
}

@Composable
private fun BottomSheetContentPreviewBody() {
    Box(
            modifier = Modifier
                    .fillMaxWidth()
                    .height(96.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(BezierTheme.colorsV3.surfaceLow),
    ) {
        BezierText(
                text = "content",
                typo = BezierTypo.TextMedium,
                modifier = Modifier.padding(16.dp),
                color = BezierTheme.colorsV3.textNeutralDefault,
        )
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun BottomSheetContentPreview() = BottomSheetContentPreviewContent()

@Preview(showBackground = true, widthDp = 360, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun BottomSheetContentDarkPreview() = BottomSheetContentPreviewContent()
