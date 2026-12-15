package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme

@Composable
private fun FormFieldPreviewStackedControl() {
    Box(
            modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp)
                    .border(
                            width = 1.dp,
                            color = BezierTheme.colorsV3.borderNeutralDefault,
                            shape = RoundedCornerShape(8.dp),
                    ),
    )
}

@Composable
private fun FormFieldPreviewInlineControl() {
    Box(
            modifier = Modifier
                    .width(80.dp)
                    .height(36.dp)
                    .border(
                            width = 1.dp,
                            color = BezierTheme.colorsV3.borderNeutralDefault,
                            shape = RoundedCornerShape(8.dp),
                    ),
    )
}

@Composable
private fun FormFieldPreviewCustomContent() {
    Box(
            modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(
                            color = BezierTheme.colorsV3.fillNeutralLighter,
                            shape = RoundedCornerShape(8.dp),
                    ),
    )
}

@Composable
private fun FormFieldPreviewContent() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp)
                        .width(320.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            FormField(
                    label = "Label",
                    description = "Description text",
                    required = true,
            ) {
                FormFieldPreviewStackedControl()
            }
            FormField(
                    label = "Label",
                    description = "Description text",
                    errorText = "Error message",
            ) {
                FormFieldPreviewStackedControl()
            }
            FormField(label = "Label") {
                FormFieldPreviewStackedControl()
            }
            FormField(
                    labelPosition = FormFieldLabelPosition.Left,
                    label = "Label",
                    description = "Description text",
            ) {
                FormFieldPreviewInlineControl()
            }
            FormField(
                    label = "Label",
                    description = "Description text",
                    customContent = { FormFieldPreviewCustomContent() },
            ) {
                FormFieldPreviewStackedControl()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FormFieldPreview() = FormFieldPreviewContent()

@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun FormFieldDarkPreview() = FormFieldPreviewContent()
