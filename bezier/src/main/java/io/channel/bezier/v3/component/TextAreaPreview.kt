package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.typography.BezierTypo

@Preview(showBackground = true, widthDp = 940)
@Preview(showBackground = true, widthDp = 940, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun TextAreaMatrixPreview() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            listOf(false, true).forEach { hasValue ->
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    TextAreaPreviewCell("default", hasValue)
                    TextAreaPreviewCell("error", hasValue, hasError = true)
                    TextAreaPreviewCell("readOnly", hasValue, readOnly = true)
                    TextAreaPreviewCell("disabled", hasValue, enabled = false)
                }
            }
        }
    }
}

@Composable
private fun TextAreaPreviewCell(
        label: String,
        hasValue: Boolean,
        enabled: Boolean = true,
        readOnly: Boolean = false,
        hasError: Boolean = false,
) {
    Column(
            modifier = Modifier.width(200.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        BezierText(
                text = label,
                typo = BezierTypo.TextMedium,
                color = BezierTheme.colorsV3.textNeutralLight,
        )
        TextArea(
                value = if (hasValue) "Sample text" else "",
                onValueChange = {},
                placeholder = "Placeholder",
                enabled = enabled,
                readOnly = readOnly,
                hasError = hasError,
        )
    }
}
