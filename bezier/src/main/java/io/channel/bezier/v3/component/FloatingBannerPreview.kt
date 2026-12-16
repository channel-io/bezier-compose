package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierIcons
import io.channel.bezier.BezierTheme
import io.channel.bezier.icon.Plus

@Composable
private fun FloatingBannerMatrix() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            FloatingBannerClickArea.entries.forEach { clickArea ->
                FloatingBanner(
                        title = "Banner Title",
                        description = "Banner description text goes here.",
                        clickArea = clickArea,
                        onClick = {},
                )
                FloatingBanner(
                        title = "Banner Title",
                        description = "Banner description text goes here.",
                        clickArea = clickArea,
                        leadingIcon = { iconSize ->
                            Icon(
                                    modifier = Modifier.size(iconSize),
                                    imageVector = BezierIcons.Plus.imageVector,
                                    tint = BezierTheme.colorsV3.iconNeutralDefault,
                                    contentDescription = null,
                            )
                        },
                        onClick = {},
                )
            }
            FloatingBanner(
                    description = "Banner description text goes here.",
                    clickArea = FloatingBannerClickArea.None,
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 400)
@Preview(showBackground = true, widthDp = 400, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun FloatingBannerMatrixPreview() = FloatingBannerMatrix()
