package io.channel.bezier.v3.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.typography.BezierTypo
import io.channel.bezier.typography.BezierWeight

enum class ConfirmModalButtonLayout {
    Horizontal,
    Vertical,
}

@Composable
fun ConfirmModal(
        title: String,
        confirmText: String,
        onConfirmClick: () -> Unit,
        onDismissRequest: () -> Unit,
        modifier: Modifier = Modifier,
        description: String? = null,
        cancelText: String? = null,
        onCancelClick: () -> Unit = {},
        altActionText: String? = null,
        onAltActionClick: () -> Unit = {},
        destructive: Boolean = false,
        buttonLayout: ConfirmModalButtonLayout = ConfirmModalButtonLayout.Horizontal,
        cancellable: Boolean = true,
        customContent: (@Composable () -> Unit)? = null,
) {
    ConfirmModal(
            title = AnnotatedString(title),
            confirmText = confirmText,
            onConfirmClick = onConfirmClick,
            onDismissRequest = onDismissRequest,
            modifier = modifier,
            description = description?.let { AnnotatedString(it) },
            cancelText = cancelText,
            onCancelClick = onCancelClick,
            altActionText = altActionText,
            onAltActionClick = onAltActionClick,
            destructive = destructive,
            buttonLayout = buttonLayout,
            cancellable = cancellable,
            customContent = customContent,
    )
}

@Composable
fun ConfirmModal(
        title: AnnotatedString,
        confirmText: String,
        onConfirmClick: () -> Unit,
        onDismissRequest: () -> Unit,
        modifier: Modifier = Modifier,
        description: AnnotatedString? = null,
        cancelText: String? = null,
        onCancelClick: () -> Unit = {},
        altActionText: String? = null,
        onAltActionClick: () -> Unit = {},
        destructive: Boolean = false,
        buttonLayout: ConfirmModalButtonLayout = ConfirmModalButtonLayout.Horizontal,
        cancellable: Boolean = true,
        customContent: (@Composable () -> Unit)? = null,
) {
    Modal(
            onDismissRequest = onDismissRequest,
            modifier = modifier,
            cancellable = cancellable,
    ) {
        ConfirmModalContent(
                title = title,
                description = description,
        )

        if (customContent != null) {
            Box(modifier = Modifier.fillMaxWidth()) {
                customContent()
            }
        }

        ConfirmModalButtons(
                confirmText = confirmText,
                onConfirmClick = onConfirmClick,
                cancelText = cancelText,
                onCancelClick = onCancelClick,
                altActionText = altActionText,
                onAltActionClick = onAltActionClick,
                destructive = destructive,
                buttonLayout = buttonLayout,
        )
    }
}

@Composable
internal fun ConfirmModalContent(
        title: AnnotatedString,
        description: AnnotatedString?,
) {
    val textColor = BezierTheme.colorsV3.textNeutralDefault

    Column(
            modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = ConfirmModalContentBottomPadding),
            verticalArrangement = Arrangement.spacedBy(ConfirmModalContentGap),
    ) {
        BezierText(
                modifier = Modifier.fillMaxWidth(),
                text = title,
                typo = BezierTypo.HeadingXSmall,
                color = textColor,
                textAlign = TextAlign.Center,
        )

        if (description != null) {
            BezierText(
                    modifier = Modifier.fillMaxWidth(),
                    text = description,
                    typo = BezierTypo.TextLarge,
                    weight = BezierWeight.Regular,
                    color = textColor,
                    textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
internal fun ConfirmModalButtons(
        confirmText: String,
        onConfirmClick: () -> Unit,
        cancelText: String?,
        onCancelClick: () -> Unit,
        altActionText: String?,
        onAltActionClick: () -> Unit,
        destructive: Boolean,
        buttonLayout: ConfirmModalButtonLayout,
) {
    val confirmSemantic = if (destructive) ButtonSemantic.Destructive else ButtonSemantic.Primary
    val isVertical = buttonLayout == ConfirmModalButtonLayout.Vertical

    if (isVertical) {
        Column(
                modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = ConfirmModalButtonsTopPadding),
                verticalArrangement = Arrangement.spacedBy(ConfirmModalVerticalButtonGap),
        ) {
            Button(
                    modifier = Modifier.fillMaxWidth(),
                    text = confirmText,
                    onClick = onConfirmClick,
                    size = ButtonSize.Large,
                    semantic = confirmSemantic,
            )

            if (altActionText != null) {
                Button(
                        modifier = Modifier.fillMaxWidth(),
                        text = altActionText,
                        onClick = onAltActionClick,
                        size = ButtonSize.Large,
                        semantic = ButtonSemantic.Secondary,
                )
            }

            if (cancelText != null) {
                Button(
                        modifier = Modifier.fillMaxWidth(),
                        text = cancelText,
                        onClick = onCancelClick,
                        size = ButtonSize.Large,
                        semantic = ButtonSemantic.Secondary,
                )
            }
        }
    } else {
        Row(
                modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = ConfirmModalButtonsTopPadding),
                horizontalArrangement = Arrangement.spacedBy(ConfirmModalHorizontalButtonGap),
        ) {
            if (cancelText != null) {
                Button(
                        modifier = Modifier.weight(1f),
                        text = cancelText,
                        onClick = onCancelClick,
                        size = ButtonSize.Large,
                        semantic = ButtonSemantic.Secondary,
                )
            }

            Button(
                    modifier = Modifier.weight(1f),
                    text = confirmText,
                    onClick = onConfirmClick,
                    size = ButtonSize.Large,
                    semantic = confirmSemantic,
            )
        }
    }
}

private val ConfirmModalContentGap: Dp = 10.dp
private val ConfirmModalContentBottomPadding: Dp = 8.dp
private val ConfirmModalButtonsTopPadding: Dp = 12.dp
private val ConfirmModalHorizontalButtonGap: Dp = 8.dp
private val ConfirmModalVerticalButtonGap: Dp = 10.dp
