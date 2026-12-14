package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierIcons
import io.channel.bezier.BezierTheme
import io.channel.bezier.icon.Plus
import io.channel.bezier.icon.Trash

private val PreviewOverlayMaxHeight: Dp = 400.dp

@Composable
private fun DropdownMenuPreviewContent() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .fillMaxSize()
                        .background(BezierTheme.colorsV3.surfaceLow)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            DropdownMenuOverlay(maxHeight = PreviewOverlayMaxHeight) {
                DropdownMenuItem(label = "Edit", onClick = {})
                DropdownMenuItem(
                        label = "Pressed",
                        onClick = {},
                        interactionSource = pressedInteractionSource(),
                )
                DropdownMenuItem(label = "Disabled", onClick = {}, enabled = false)
            }

            DropdownMenuOverlay(maxHeight = PreviewOverlayMaxHeight) {
                DropdownMenuGroup(label = "Group Label", showDivider = true) {
                    DropdownMenuItem(
                            label = "With icon",
                            onClick = {},
                            leadingIcon = BezierIcons.Plus,
                    )
                    DropdownMenuItem(
                            label = "With description",
                            description = "Description text",
                            onClick = {},
                            leadingIcon = BezierIcons.Plus,
                            centerSlot = { PreviewCenterSlot() },
                            trailingContent = { PreviewTrailingContent() },
                    )
                    DropdownMenuItem(
                            label = "Custom leading",
                            onClick = {},
                            leadingContent = { PreviewLeadingContent() },
                    )
                }

                DropdownMenuGroup {
                    DropdownMenuItem(
                            label = "Delete",
                            onClick = {},
                            variant = DropdownMenuItemVariant.Destructive,
                            leadingIcon = BezierIcons.Trash,
                    )
                    DropdownMenuItem(
                            label = "Delete pressed",
                            onClick = {},
                            variant = DropdownMenuItemVariant.Destructive,
                            leadingIcon = BezierIcons.Trash,
                            interactionSource = pressedInteractionSource(),
                    )
                    DropdownMenuItem(
                            label = "Delete disabled",
                            onClick = {},
                            enabled = false,
                            variant = DropdownMenuItemVariant.Destructive,
                            leadingIcon = BezierIcons.Trash,
                    )
                }
            }
        }
    }
}

@Composable
private fun pressedInteractionSource(): MutableInteractionSource {
    val source = remember { MutableInteractionSource() }
    LaunchedEffect(source) {
        source.emit(PressInteraction.Press(Offset.Zero))
    }
    return source
}

@Composable
private fun PreviewLeadingContent() {
    Box(
            modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(BezierTheme.colorsV3.fillNeutralDefault),
    )
}

@Composable
private fun PreviewCenterSlot() {
    Box(
            modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(BezierTheme.colorsV3.fillNeutralHeavier),
    )
}

@Composable
private fun PreviewTrailingContent() {
    Box(
            modifier = Modifier
                    .size(24.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(BezierTheme.colorsV3.fillNeutralDefault),
    )
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun DropdownMenuPreview() = DropdownMenuPreviewContent()

@Preview(showBackground = true, widthDp = 360, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun DropdownMenuDarkPreview() = DropdownMenuPreviewContent()
