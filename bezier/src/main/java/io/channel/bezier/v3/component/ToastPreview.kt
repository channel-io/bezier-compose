package io.channel.bezier.v3.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme

@Composable
private fun ToastMatrix(isDark: Boolean) {
    BezierTheme.isDark = isDark

    BezierTheme {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Toast(text = "Message", preset = ToastPreset.Info)
            Toast(text = "Message", preset = ToastPreset.Success)
            Toast(text = "Message", preset = ToastPreset.Error)
            Toast(
                    text = "This is a very long toast message that should wrap into at most two lines and then be truncated with an ellipsis once it overflows the available width",
                    preset = ToastPreset.Error,
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 520)
@Composable
private fun ToastMatrixLightPreview() = ToastMatrix(isDark = false)

@Preview(showBackground = true, widthDp = 520)
@Composable
private fun ToastMatrixDarkPreview() = ToastMatrix(isDark = true)
