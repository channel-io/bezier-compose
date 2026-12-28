package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierIcon
import io.channel.bezier.BezierIcons
import io.channel.bezier.BezierTheme
import io.channel.bezier.icon.ChevronSmallRight
import io.channel.bezier.icon.Folder
import io.channel.bezier.icon.Plus

@Composable
private fun SectionPreviewContent() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceLow)
                        .fillMaxSize()
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            Section(
                    label = "Section Label",
                    labelLeadingContent = { SectionPreviewIcon(BezierIcons.Folder) },
                    labelTrailingContent = { SectionPreviewIcon(BezierIcons.ChevronSmallRight) },
            ) {
                repeat(3) {
                    BaseItem(
                            label = "Label",
                            size = BaseItemSize.Small,
                            leadingContent = { SectionPreviewIcon(BezierIcons.Plus) },
                    )
                }
            }

            Section(
                    label = "Overlay Label",
                    labelColor = SectionLabelColor.NeutralLight,
                    variant = SectionVariant.Card,
            ) {
                repeat(4) { index ->
                    if (index > 0) {
                        Divider(sideIndent = false, parallelIndent = false)
                    }
                    BaseItem(
                            label = "Label",
                            size = BaseItemSize.Medium,
                            leadingContent = { SectionPreviewIcon(BezierIcons.Plus) },
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionPreviewIcon(icon: BezierIcon) {
    Icon(
            modifier = Modifier.fillMaxSize(),
            imageVector = icon.imageVector,
            tint = BezierTheme.colorsV3.iconNeutralHeavier,
            contentDescription = null,
    )
}

@Preview(showBackground = true, widthDp = 400)
@Composable
private fun SectionPreview() = SectionPreviewContent()

@Preview(showBackground = true, widthDp = 400, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun SectionDarkPreview() = SectionPreviewContent()
