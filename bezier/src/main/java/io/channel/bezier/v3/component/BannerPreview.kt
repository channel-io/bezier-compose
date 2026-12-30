package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme

@Composable
private fun BannerMatrix() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            BannerColor.values().forEach { color ->
                Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top,
                ) {
                    Banner(
                            modifier = Modifier.width(320.dp),
                            title = "Banner Title",
                            description = "Banner description text goes here.",
                            color = color,
                    )
                    Banner(
                            modifier = Modifier.width(320.dp),
                            title = "Banner Title",
                            description = "Banner description text goes here.",
                            color = color,
                            onClick = {},
                    )
                    Banner(
                            modifier = Modifier.width(320.dp),
                            title = "Banner Title",
                            description = "Banner description text goes here.",
                            color = color,
                            onDismiss = {},
                    )
                    Banner(
                            modifier = Modifier.width(320.dp),
                            title = "Banner Title",
                            description = "Banner description text goes here.",
                            color = color,
                            onClick = {},
                            onDismiss = {},
                    )
                }
            }
        }
    }
}

@Composable
private fun BannerVariantMatrix() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            BannerColor.values().forEach { color ->
                Banner(
                        modifier = Modifier.width(320.dp),
                        description = "Banner description text goes here.",
                        color = color,
                )
                Banner(
                        modifier = Modifier.width(320.dp),
                        title = "Banner Title",
                        description = "Banner description text goes here.",
                        color = color,
                        leadingIcon = null,
                        onClick = {},
                        onDismiss = {},
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 1400)
@Preview(showBackground = true, widthDp = 1400, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun BannerMatrixPreview() = BannerMatrix()

@Preview(showBackground = true, widthDp = 400)
@Preview(showBackground = true, widthDp = 400, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun BannerVariantMatrixPreview() = BannerVariantMatrix()
