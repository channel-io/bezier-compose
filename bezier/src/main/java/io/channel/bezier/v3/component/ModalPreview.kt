package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.typography.BezierTypo

@Composable
private fun ModalPreviewContent() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .fillMaxWidth()
                        .background(BezierTheme.colorsV3.surfaceLow)
                        .padding(vertical = 32.dp),
        ) {
            ModalLayout {
                BezierText(
                        modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 40.dp),
                        text = "customContent",
                        typo = BezierTypo.TextMedium,
                        color = BezierTheme.colorsV3.textNeutralDefault,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ModalPreview() = ModalPreviewContent()

@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun ModalDarkPreview() = ModalPreviewContent()
