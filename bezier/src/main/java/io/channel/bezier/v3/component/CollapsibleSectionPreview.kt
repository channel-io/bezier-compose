package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierIcon
import io.channel.bezier.BezierIcons
import io.channel.bezier.BezierTheme
import io.channel.bezier.icon.Folder
import io.channel.bezier.icon.Plus

@Composable
private fun CollapsibleSectionPreviewContent() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        var firstOpen by remember { mutableStateOf(true) }
        var secondOpen by remember { mutableStateOf(false) }

        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceLow)
                        .fillMaxSize()
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            CollapsibleSection(
                    label = "Section Label",
                    open = firstOpen,
                    onOpenChange = { firstOpen = it },
                    labelLeadingContent = { CollapsibleSectionPreviewIcon(BezierIcons.Folder) },
            ) {
                repeat(3) {
                    BaseItem(
                            modifier = Modifier.fillMaxWidth(),
                            label = "Label",
                            size = BaseItemSize.Medium,
                            leadingContent = { CollapsibleSectionPreviewIcon(BezierIcons.Plus) },
                    )
                }
            }

            CollapsibleSection(
                    label = "Overlay Label",
                    open = secondOpen,
                    onOpenChange = { secondOpen = it },
                    labelColor = SectionLabelColor.NeutralLight,
            ) {
                repeat(2) {
                    BaseItem(
                            modifier = Modifier.fillMaxWidth(),
                            label = "Label",
                            size = BaseItemSize.Medium,
                    )
                }
            }
        }
    }
}

@Composable
private fun CollapsibleSectionPreviewIcon(icon: BezierIcon) {
    Icon(
            modifier = Modifier.fillMaxSize(),
            imageVector = icon.imageVector,
            tint = BezierTheme.colorsV3.iconNeutralHeavier,
            contentDescription = null,
    )
}

@Preview(showBackground = true, widthDp = 400)
@Composable
private fun CollapsibleSectionPreview() = CollapsibleSectionPreviewContent()

@Preview(showBackground = true, widthDp = 400, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun CollapsibleSectionDarkPreview() = CollapsibleSectionPreviewContent()
