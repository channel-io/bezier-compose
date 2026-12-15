package io.channel.bezier.v3.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.color.BezierSemanticColorV3
import io.channel.bezier.component.BezierText
import io.channel.bezier.typography.BezierTypo

enum class FormFieldLabelPosition {
    Top,
    Left,
}

@Composable
fun FormField(
        labelPosition: FormFieldLabelPosition = FormFieldLabelPosition.Top,
        label: String? = null,
        description: String? = null,
        required: Boolean = false,
        errorText: String? = null,
        customContent: (@Composable () -> Unit)? = null,
        modifier: Modifier = Modifier,
        control: @Composable () -> Unit,
) {
    val colors = BezierTheme.colorsV3

    Column(
            modifier = modifier.padding(bottom = FormFieldBottomPadding),
            verticalArrangement = Arrangement.spacedBy(FormFieldGap),
    ) {
        when (labelPosition) {
            FormFieldLabelPosition.Top -> {
                Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(FormFieldContentGap),
                ) {
                    if (label != null) {
                        FormFieldLabelArea(
                                label = label,
                                description = description,
                                required = required,
                                colors = colors,
                                modifier = Modifier.fillMaxWidth(),
                        )
                    }
                    Box(modifier = Modifier.fillMaxWidth()) {
                        control()
                    }
                }
            }

            FormFieldLabelPosition.Left -> {
                Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top,
                ) {
                    if (label != null) {
                        FormFieldLabelArea(
                                label = label,
                                description = description,
                                required = required,
                                colors = colors,
                                modifier = Modifier.weight(1f),
                        )
                    }
                    Box(
                            modifier = Modifier.widthIn(
                                    min = FormFieldInlineControlMinWidth,
                                    max = FormFieldInlineControlMaxWidth,
                            ),
                            contentAlignment = Alignment.TopEnd,
                    ) {
                        control()
                    }
                }
            }
        }

        if (customContent != null) {
            Box(modifier = Modifier.fillMaxWidth()) {
                customContent()
            }
        }

        if (errorText != null) {
            FormFieldErrorMessage(
                    text = errorText,
                    modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = FormFieldErrorMessageStartPadding),
            )
        }
    }
}

@Composable
private fun FormFieldLabelArea(
        label: String,
        description: String?,
        required: Boolean,
        colors: BezierSemanticColorV3,
        modifier: Modifier = Modifier,
) {
    Column(
            modifier = modifier.padding(start = FormFieldLabelAreaStartPadding),
            verticalArrangement = Arrangement.spacedBy(FormFieldLabelAreaGap),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(FormFieldLabelRowGap)) {
            BezierText(
                    text = label,
                    typo = BezierTypo.LabelLarge,
                    color = colors.textNeutralDefault,
            )
            if (required) {
                BezierText(
                        text = "*",
                        typo = BezierTypo.LabelLarge,
                        color = colors.textAccentOrange,
                )
            }
        }
        if (description != null) {
            BezierText(
                    text = description,
                    typo = BezierTypo.TextXSmall,
                    color = colors.textNeutralLighter,
            )
        }
    }
}

private val FormFieldBottomPadding: Dp = 24.dp
private val FormFieldGap: Dp = 6.dp
private val FormFieldContentGap: Dp = 8.dp
private val FormFieldLabelAreaStartPadding: Dp = 2.dp
private val FormFieldLabelAreaGap: Dp = 2.dp
private val FormFieldLabelRowGap: Dp = 2.dp
private val FormFieldInlineControlMinWidth: Dp = 120.dp
private val FormFieldInlineControlMaxWidth: Dp = 200.dp
private val FormFieldErrorMessageStartPadding: Dp = 2.dp
