package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme

@Composable
private fun ConfirmModalPreviewContent(
        destructive: Boolean,
        buttonLayout: ConfirmModalButtonLayout,
        cancelText: String? = "Cancel",
        altActionText: String? = null,
) {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .fillMaxWidth()
                        .background(BezierTheme.colorsV3.surfaceLow)
                        .padding(vertical = 24.dp),
        ) {
            ModalLayout {
                ConfirmModalContent(
                        title = AnnotatedString("Dialog Title"),
                        description = AnnotatedString("Description text goes here."),
                )

                ConfirmModalButtons(
                        confirmText = if (destructive) "Delete" else "Confirm",
                        onConfirmClick = {},
                        cancelText = cancelText,
                        onCancelClick = {},
                        altActionText = altActionText,
                        onAltActionClick = {},
                        destructive = destructive,
                        buttonLayout = buttonLayout,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ConfirmModalHorizontalPreview() = ConfirmModalPreviewContent(
        destructive = false,
        buttonLayout = ConfirmModalButtonLayout.Horizontal,
)

@Preview(showBackground = true)
@Composable
private fun ConfirmModalHorizontalDestructivePreview() = ConfirmModalPreviewContent(
        destructive = true,
        buttonLayout = ConfirmModalButtonLayout.Horizontal,
)

@Preview(showBackground = true)
@Composable
private fun ConfirmModalVerticalPreview() = ConfirmModalPreviewContent(
        destructive = false,
        buttonLayout = ConfirmModalButtonLayout.Vertical,
)

@Preview(showBackground = true)
@Composable
private fun ConfirmModalAltActionPreview() = ConfirmModalPreviewContent(
        destructive = true,
        buttonLayout = ConfirmModalButtonLayout.Vertical,
        altActionText = "Alt Action",
)

@Preview(showBackground = true)
@Composable
private fun ConfirmModalConfirmOnlyPreview() = ConfirmModalPreviewContent(
        destructive = false,
        buttonLayout = ConfirmModalButtonLayout.Horizontal,
        cancelText = null,
)

@Preview(showBackground = true)
@Composable
private fun ConfirmModalVerticalAltActionWithoutCancelPreview() = ConfirmModalPreviewContent(
        destructive = false,
        buttonLayout = ConfirmModalButtonLayout.Vertical,
        cancelText = null,
        altActionText = "Alt Action",
)

@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun ConfirmModalDarkPreview() = ConfirmModalPreviewContent(
        destructive = false,
        buttonLayout = ConfirmModalButtonLayout.Horizontal,
)

@Preview(showBackground = true)
@Composable
private fun ConfirmModalAnnotatedStringPreview() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        ModalLayout {
            ConfirmModalContent(
                    title = buildAnnotatedString {
                        append("Delete ")
                        withStyle(SpanStyle(color = BezierTheme.colorsV3.textNeutralLight)) {
                            append("this item")
                        }
                        append("?")
                    },
                    description = buildAnnotatedString {
                        append("This action ")
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("cannot be undone")
                        }
                        append(".")
                    },
            )
            ConfirmModalButtons(
                    confirmText = "Delete",
                    onConfirmClick = {},
                    cancelText = "Cancel",
                    onCancelClick = {},
                    altActionText = null,
                    onAltActionClick = {},
                    destructive = true,
                    buttonLayout = ConfirmModalButtonLayout.Horizontal,
            )
        }
    }
}
