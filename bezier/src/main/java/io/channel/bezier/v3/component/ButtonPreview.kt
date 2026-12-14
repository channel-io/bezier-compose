package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierIcons
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.icon.Plus
import io.channel.bezier.typography.BezierTypo
import io.channel.bezier.typography.BezierWeight

@Composable
private fun pressedInteractionSource(): MutableInteractionSource {
    val source = remember { MutableInteractionSource() }
    LaunchedEffect(source) {
        source.emit(PressInteraction.Press(Offset.Zero))
    }
    return source
}

@Composable
private fun ButtonMatrix(size: ButtonSize, sizeLabel: String) {
    val labelColWidth = 88.dp
    val cellWidth = 132.dp

    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.width(labelColWidth * 3))
                listOf("default", "pressed", "disabled", "loading").forEach { stateLabel ->
                    Box(
                            modifier = Modifier.width(cellWidth),
                            contentAlignment = Alignment.Center,
                    ) {
                        BezierText(
                                text = stateLabel,
                                typo = BezierTypo.TextMedium,
                                color = BezierTheme.colorsV3.textNeutralDefault,
                        )
                    }
                }
            }

            ButtonVariant.values().forEachIndexed { variantIndex, variant ->
                ButtonSemantic.values().forEachIndexed { semanticIndex, semantic ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                                modifier = Modifier.width(labelColWidth),
                                contentAlignment = Alignment.CenterStart,
                        ) {
                            if (variantIndex == 0 && semanticIndex == 0) {
                                BezierText(
                                        text = sizeLabel,
                                        typo = BezierTypo.TextMedium,
                                        weight = BezierWeight.Bold,
                                        color = BezierTheme.colorsV3.textNeutralDefault,
                                )
                            }
                        }
                        Box(
                                modifier = Modifier.width(labelColWidth),
                                contentAlignment = Alignment.CenterStart,
                        ) {
                            if (semanticIndex == 0) {
                                BezierText(
                                        text = variant.name.lowercase(),
                                        typo = BezierTypo.TextMedium,
                                        color = BezierTheme.colorsV3.textNeutralDefault,
                                )
                            }
                        }
                        Box(
                                modifier = Modifier.width(labelColWidth),
                                contentAlignment = Alignment.CenterStart,
                        ) {
                            BezierText(
                                    text = semantic.name.lowercase(),
                                    typo = BezierTypo.TextMedium,
                                    color = BezierTheme.colorsV3.textNeutralDefault,
                            )
                        }
                        ButtonStateCell(cellWidth) {
                            Button(
                                    text = "Label",
                                    onClick = {},
                                    size = size,
                                    variant = variant,
                                    semantic = semantic,
                                    leadingContent = BezierIcons.Plus,
                                    trailingContent = BezierIcons.Plus,
                            )
                        }
                        ButtonStateCell(cellWidth) {
                            Button(
                                    text = "Label",
                                    onClick = {},
                                    size = size,
                                    variant = variant,
                                    semantic = semantic,
                                    leadingContent = BezierIcons.Plus,
                                    trailingContent = BezierIcons.Plus,
                                    interactionSource = pressedInteractionSource(),
                            )
                        }
                        ButtonStateCell(cellWidth) {
                            Button(
                                    text = "Label",
                                    onClick = {},
                                    size = size,
                                    variant = variant,
                                    semantic = semantic,
                                    leadingContent = BezierIcons.Plus,
                                    trailingContent = BezierIcons.Plus,
                                    enabled = false,
                            )
                        }
                        ButtonStateCell(cellWidth) {
                            Button(
                                    text = "Label",
                                    onClick = {},
                                    size = size,
                                    variant = variant,
                                    semantic = semantic,
                                    leadingContent = BezierIcons.Plus,
                                    trailingContent = BezierIcons.Plus,
                                    isLoading = true,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ButtonStateCell(width: Dp, content: @Composable () -> Unit) {
    Box(
            modifier = Modifier.width(width),
            contentAlignment = Alignment.Center,
    ) {
        content()
    }
}

@Preview(showBackground = true, widthDp = 1000)
@Composable
private fun ButtonMatrixXsmallPreview() = ButtonMatrix(ButtonSize.Xsmall, "xsmall")

@Preview(showBackground = true, widthDp = 1000)
@Composable
private fun ButtonMatrixSmallPreview() = ButtonMatrix(ButtonSize.Small, "small")

@Preview(showBackground = true, widthDp = 1000)
@Composable
private fun ButtonMatrixMediumPreview() = ButtonMatrix(ButtonSize.Medium, "medium")

@Preview(showBackground = true, widthDp = 1000)
@Composable
private fun ButtonMatrixLargePreview() = ButtonMatrix(ButtonSize.Large, "large")

@Preview(showBackground = true, widthDp = 1000)
@Composable
private fun ButtonMatrixXlargePreview() = ButtonMatrix(ButtonSize.Xlarge, "xlarge")

@Preview(showBackground = true, widthDp = 1000)
@Preview(showBackground = true, widthDp = 1000, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun ButtonMatrixMediumDarkPreview() = ButtonMatrix(ButtonSize.Medium, "medium")
