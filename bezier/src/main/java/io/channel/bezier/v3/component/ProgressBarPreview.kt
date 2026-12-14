package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.typography.BezierTypo

@Composable
private fun ProgressBarMatrix() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            listOf(0, 30, 60, 100).forEach { progress ->
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    BezierText(
                            text = "progress = $progress",
                            typo = BezierTypo.TextMedium,
                            color = BezierTheme.colorsV3.textNeutralDefault,
                    )
                    ProgressBarVariant.values().forEach { variant ->
                        ProgressBarSize.values().forEach { size ->
                            ProgressBar(
                                    modifier = Modifier.width(240.dp),
                                    progress = progress,
                                    size = size,
                                    variant = variant,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Preview(showBackground = true, widthDp = 320, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun ProgressBarMatrixPreview() = ProgressBarMatrix()
