package io.channel.bezier.v3.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierIcon
import io.channel.bezier.BezierTheme
import io.channel.bezier.interaction.BezierComponentInteraction

@Composable
fun IconButton(
        icon: BezierIcon,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
        size: IconButtonSize = IconButtonSize.Medium,
        variant: IconButtonVariant = IconButtonVariant.Ghost,
        semantic: IconButtonSemantic = IconButtonSemantic.Secondary,
        isActive: Boolean = false,
        isLoading: Boolean = false,
        enabled: Boolean = true,
        contentDescription: String? = null,
        interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val colorSpec = iconButtonColorSpec(variant, semantic)
    val isPressed by interactionSource.collectIsPressedAsState()
    val showOverlay = (isPressed || isActive) && variant != IconButtonVariant.Filled
    val containerAlpha = if (enabled) 1f else 0.4f

    Box(
            modifier = modifier
                    .size(size.containerLength)
                    .graphicsLayer(alpha = containerAlpha)
                    .clip(CircleShape)
                    .then(
                            if (colorSpec.background != null) Modifier.background(colorSpec.background)
                            else Modifier,
                    )
                    .then(
                            if (showOverlay) Modifier.background(Color.Black.copy(alpha = 0.05f))
                            else Modifier,
                    )
                    .then(
                            if (colorSpec.border != null) Modifier.border(width = 1.dp, color = colorSpec.border, shape = CircleShape)
                            else Modifier,
                    )
                    .clickable(
                            interactionSource = interactionSource,
                            indication = null,
                            enabled = enabled && !isLoading,
                            onClick = {
                                BezierComponentInteraction.notify("IconButton", "V3", icon.imageVector.name)
                                onClick()
                            },
                    ),
            contentAlignment = Alignment.Center,
    ) {
        Icon(
                modifier = Modifier
                        .alpha(if (isLoading) 0f else 1f)
                        .size(size.iconLength),
                imageVector = icon.imageVector,
                tint = colorSpec.iconColor,
                contentDescription = contentDescription,
        )
        if (isLoading) {
            Spinner(
                    size = size.spinnerSize,
                    color = colorSpec.iconColor,
            )
        }
    }
}

enum class IconButtonSize {
    Xsmall,
    Small,
    Medium,
    Large;

    internal val containerLength: Dp
        get() = when (this) {
            Xsmall -> 20.dp
            Small -> 24.dp
            Medium -> 32.dp
            Large -> 44.dp
        }

    internal val padding: Dp
        get() = when (this) {
            Xsmall -> 2.dp
            Small -> 4.dp
            Medium -> 6.dp
            Large -> 12.dp
        }

    internal val iconLength: Dp
        get() = containerLength - padding * 2

    internal val spinnerSize: SpinnerSize
        get() = when (this) {
            Xsmall -> SpinnerSize.Size12
            Small -> SpinnerSize.Size12
            Medium -> SpinnerSize.Size12
            Large -> SpinnerSize.Size16
        }
}

enum class IconButtonVariant {
    Ghost,
    Filled,
    Outlined,
}

enum class IconButtonSemantic {
    Primary,
    Secondary,
    Destructive,
}

internal data class IconButtonColorSpec(
        val background: Color?,
        val iconColor: Color,
        val border: Color?,
)

@Composable
internal fun iconButtonColorSpec(variant: IconButtonVariant, semantic: IconButtonSemantic): IconButtonColorSpec {
    val colors = BezierTheme.colorsV3
    return when (variant) {
        IconButtonVariant.Ghost -> when (semantic) {
            IconButtonSemantic.Primary -> IconButtonColorSpec(
                    background = null,
                    iconColor = colors.iconNeutralHeavier,
                    border = null,
            )

            IconButtonSemantic.Secondary -> IconButtonColorSpec(
                    background = null,
                    iconColor = colors.iconNeutralDefault,
                    border = null,
            )

            IconButtonSemantic.Destructive -> IconButtonColorSpec(
                    background = null,
                    iconColor = colors.textAccentRed,
                    border = null,
            )
        }

        IconButtonVariant.Filled -> when (semantic) {
            IconButtonSemantic.Primary -> IconButtonColorSpec(
                    background = colors.fillNeutralHeaviest,
                    iconColor = colors.iconInverseHeavier,
                    border = null,
            )

            IconButtonSemantic.Secondary -> IconButtonColorSpec(
                    background = colors.fillNeutralDefault,
                    iconColor = colors.iconNeutralHeavy,
                    border = null,
            )

            IconButtonSemantic.Destructive -> IconButtonColorSpec(
                    background = colors.fillAccentRedHeavier,
                    iconColor = colors.iconInverseHeavier,
                    border = null,
            )
        }

        IconButtonVariant.Outlined -> when (semantic) {
            IconButtonSemantic.Primary -> IconButtonColorSpec(
                    background = null,
                    iconColor = colors.iconNeutralHeavier,
                    border = colors.borderNeutralDefault,
            )

            IconButtonSemantic.Secondary -> IconButtonColorSpec(
                    background = null,
                    iconColor = colors.iconNeutralDefault,
                    border = colors.borderNeutralDefault,
            )

            IconButtonSemantic.Destructive -> IconButtonColorSpec(
                    background = null,
                    iconColor = colors.textAccentRed,
                    border = colors.borderNeutralDefault,
            )
        }
    }
}
