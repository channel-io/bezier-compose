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
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierIcons
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.icon.Plus
import io.channel.bezier.typography.BezierTypo
import io.channel.bezier.typography.BezierWeight

@Composable
private fun BadgeMatrix(size: BadgeSize, sizeLabel: String) {
    val labelColWidth = 132.dp
    val cellWidth = 132.dp

    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.width(labelColWidth))
                listOf("no icon", "with icon").forEach { headerLabel ->
                    Box(modifier = Modifier.width(cellWidth), contentAlignment = Alignment.CenterStart) {
                        BezierText(
                                text = headerLabel,
                                typo = BezierTypo.TextMedium,
                                color = BezierTheme.colorsV3.textNeutralDefault,
                        )
                    }
                }
            }

            BadgeColor.values().forEachIndexed { idx, badgeColor ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.width(labelColWidth), contentAlignment = Alignment.CenterStart) {
                        BezierText(
                                text = if (idx == 0) "$sizeLabel — ${badgeColor.name}" else badgeColor.name,
                                typo = BezierTypo.TextMedium,
                                weight = if (idx == 0) BezierWeight.Bold else BezierWeight.Regular,
                                color = BezierTheme.colorsV3.textNeutralDefault,
                        )
                    }
                    Box(modifier = Modifier.width(cellWidth), contentAlignment = Alignment.CenterStart) {
                        Badge(label = "Badge", size = size, color = badgeColor)
                    }
                    Box(modifier = Modifier.width(cellWidth), contentAlignment = Alignment.CenterStart) {
                        Badge(label = "Badge", size = size, color = badgeColor, iconSource = BezierIcons.Plus)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 600)
@Composable
private fun BadgeMatrixXsmallPreview() = BadgeMatrix(BadgeSize.Xsmall, "xsmall")

@Preview(showBackground = true, widthDp = 600)
@Composable
private fun BadgeMatrixSmallPreview() = BadgeMatrix(BadgeSize.Small, "small")

@Preview(showBackground = true, widthDp = 600)
@Composable
private fun BadgeMatrixMediumPreview() = BadgeMatrix(BadgeSize.Medium, "medium")

@Preview(showBackground = true, widthDp = 600)
@Composable
private fun BadgeMatrixLargePreview() = BadgeMatrix(BadgeSize.Large, "large")

@Preview(showBackground = true, widthDp = 600, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun BadgeMatrixMediumDarkPreview() = BadgeMatrix(BadgeSize.Medium, "medium")
