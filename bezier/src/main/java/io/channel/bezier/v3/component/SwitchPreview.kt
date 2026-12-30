package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.typography.BezierTypo

@Composable
private fun SwitchMatrix() {
    val labelColWidth = 88.dp
    val cellWidth = 96.dp

    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.width(labelColWidth))
                listOf("default", "disabled", "error").forEach { stateLabel ->
                    Box(
                            modifier = Modifier.width(cellWidth),
                            contentAlignment = Alignment.Center,
                    ) {
                        BezierText(
                                text = stateLabel,
                                typo = BezierTypo.TextMedium,
                                color = BezierTheme.colorsV3.textNeutralDefault,
                        )
                    }
                }
            }

            listOf(false, true).forEach { checked ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                            modifier = Modifier.width(labelColWidth),
                            contentAlignment = Alignment.CenterStart,
                    ) {
                        BezierText(
                                text = if (checked) "on" else "off",
                                typo = BezierTypo.TextMedium,
                                color = BezierTheme.colorsV3.textNeutralDefault,
                        )
                    }
                    SwitchCell(cellWidth) {
                        Switch(checked = checked, onCheckedChange = {})
                    }
                    SwitchCell(cellWidth) {
                        Switch(checked = checked, onCheckedChange = {}, enabled = false)
                    }
                    SwitchCell(cellWidth) {
                        Switch(checked = checked, onCheckedChange = {}, hasError = true)
                    }
                }
            }
        }
    }
}

@Composable
private fun SwitchCell(width: Dp, content: @Composable () -> Unit) {
    Box(
            modifier = Modifier.width(width),
            contentAlignment = Alignment.Center,
    ) {
        content()
    }
}

@Preview(showBackground = true, widthDp = 400)
@Preview(showBackground = true, widthDp = 400, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun SwitchMatrixPreview() = SwitchMatrix()
