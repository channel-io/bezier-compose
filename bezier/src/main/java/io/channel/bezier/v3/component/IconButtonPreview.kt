package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.isSystemInDarkTheme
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierIcons
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.icon.Plus
import io.channel.bezier.typography.BezierTypo

@Composable
private fun pressedInteractionSource(): MutableInteractionSource {
    val source = remember { MutableInteractionSource() }
    LaunchedEffect(source) {
        source.emit(PressInteraction.Press(Offset.Zero))
    }
    return source
}

@Composable
private fun IconButtonMatrix(size: IconButtonSize, sizeLabel: String) {
    val labelColWidth = 88.dp
    val cellWidth = 96.dp

    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.width(labelColWidth * 3))
                listOf("default", "pressed", "active", "disabled", "loading").forEach { stateLabel ->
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

            IconButtonVariant.values().forEachIndexed { variantIndex, variant ->
                IconButtonSemantic.values().forEachIndexed { semanticIndex, semantic ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                                modifier = Modifier.width(labelColWidth),
                                contentAlignment = Alignment.CenterStart,
                        ) {
                            if (variantIndex == 0 && semanticIndex == 0) {
                                BezierText(
                                        text = sizeLabel,
                                        typo = BezierTypo.TextMedium,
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
                        IconButtonCell(cellWidth) {
                            IconButton(icon = BezierIcons.Plus, onClick = {}, size = size, variant = variant, semantic = semantic)
                        }
                        IconButtonCell(cellWidth) {
                            IconButton(icon = BezierIcons.Plus, onClick = {}, size = size, variant = variant, semantic = semantic, interactionSource = pressedInteractionSource())
                        }
                        IconButtonCell(cellWidth) {
                            IconButton(icon = BezierIcons.Plus, onClick = {}, size = size, variant = variant, semantic = semantic, isActive = true)
                        }
                        IconButtonCell(cellWidth) {
                            IconButton(icon = BezierIcons.Plus, onClick = {}, size = size, variant = variant, semantic = semantic, enabled = false)
                        }
                        IconButtonCell(cellWidth) {
                            IconButton(icon = BezierIcons.Plus, onClick = {}, size = size, variant = variant, semantic = semantic, isLoading = true)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun IconButtonCell(width: Dp, content: @Composable () -> Unit) {
    Box(
            modifier = Modifier.width(width),
            contentAlignment = Alignment.Center,
    ) {
        content()
    }
}

@Preview(showBackground = true, widthDp = 800)
@Composable
private fun IconButtonMatrixXsmallPreview() = IconButtonMatrix(IconButtonSize.Xsmall, "xsmall")

@Preview(showBackground = true, widthDp = 800)
@Composable
private fun IconButtonMatrixSmallPreview() = IconButtonMatrix(IconButtonSize.Small, "small")

@Preview(showBackground = true, widthDp = 800)
@Composable
private fun IconButtonMatrixMediumPreview() = IconButtonMatrix(IconButtonSize.Medium, "medium")

@Preview(showBackground = true, widthDp = 800)
@Composable
private fun IconButtonMatrixLargePreview() = IconButtonMatrix(IconButtonSize.Large, "large")

@Preview(showBackground = true, widthDp = 800)
@Preview(showBackground = true, widthDp = 800, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun IconButtonMatrixMediumDarkPreview() = IconButtonMatrix(IconButtonSize.Medium, "medium")
