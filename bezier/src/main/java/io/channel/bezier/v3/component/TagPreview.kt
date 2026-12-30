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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.typography.BezierTypo

@Composable
private fun TagMatrix(onDelete: Boolean) {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            TagSize.entries.forEach { size ->
                Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                            modifier = Modifier.size(width = 64.dp, height = 26.dp),
                            contentAlignment = Alignment.CenterStart,
                    ) {
                        BezierText(
                                text = size.name.lowercase(),
                                typo = BezierTypo.TextMedium,
                                color = BezierTheme.colorsV3.textNeutralDefault,
                        )
                    }
                    TagColor.entries.forEach { color ->
                        Tag(
                                label = "Tag",
                                size = size,
                                color = color,
                                onDelete = if (onDelete) ({}) else null,
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 1100)
@Composable
private fun TagMatrixPreview() = TagMatrix(onDelete = false)

@Preview(showBackground = true, widthDp = 1100)
@Composable
private fun TagMatrixOnDeletePreview() = TagMatrix(onDelete = true)

@Preview(showBackground = true, widthDp = 1100)
@Preview(showBackground = true, widthDp = 1100, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun TagMatrixDarkPreview() = TagMatrix(onDelete = true)
