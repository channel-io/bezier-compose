package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme

@Composable
private fun DividerMatrix() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            Divider()
            Divider(sideIndent = false)
            Divider(parallelIndent = false)
            Divider(sideIndent = false, parallelIndent = false)
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Preview(showBackground = true, widthDp = 360, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun DividerMatrixPreview() = DividerMatrix()
