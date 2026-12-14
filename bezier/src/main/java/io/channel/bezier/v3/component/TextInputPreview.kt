package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme

@Composable
private fun TextInputMatrix() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            TextInputSize.values().forEach { size ->
                TextInputVariant.values().forEach { variant ->
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                                text = "$variant · $size",
                                color = BezierTheme.colorsV3.textNeutralDefault,
                        )
                        TextInput(
                                value = "",
                                onValueChange = {},
                                variant = variant,
                                size = size,
                                placeholder = "placeholder",
                                modifier = Modifier.fillMaxWidth(),
                        )
                        TextInput(
                                value = "hong@company.com",
                                onValueChange = {},
                                variant = variant,
                                size = size,
                                modifier = Modifier.fillMaxWidth(),
                        )
                        TextInput(
                                value = "hong@company.com",
                                onValueChange = {},
                                variant = variant,
                                size = size,
                                hasError = true,
                                modifier = Modifier.fillMaxWidth(),
                        )
                        TextInput(
                                value = "hong@company.com",
                                onValueChange = {},
                                variant = variant,
                                size = size,
                                readOnly = true,
                                modifier = Modifier.fillMaxWidth(),
                        )
                        TextInput(
                                value = "hong@company.com",
                                onValueChange = {},
                                variant = variant,
                                size = size,
                                enabled = false,
                                modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Preview(showBackground = true, widthDp = 360, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun TextInputMatrixPreview() = TextInputMatrix()
