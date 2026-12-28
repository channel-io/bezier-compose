package io.channel.bezier.v3.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.extension.outsideBorder
import io.channel.bezier.shape.SmoothRoundedCornerShape

private const val AvatarRadiusFraction = 42

@Composable
fun Avatar(
        image: Painter,
        modifier: Modifier = Modifier,
        size: AvatarSize = AvatarSize.Size16,
        enabled: Boolean = true,
        showBorder: Boolean = false,
        status: StatusType? = null,
        contentDescription: String? = null,
) {
    val layout = size.layout
    val shape = SmoothRoundedCornerShape(percent = AvatarRadiusFraction)
    val containerAlpha = if (enabled) 1f else AvatarDisabledOpacity

    val borderModifier = if (showBorder) {
        Modifier.outsideBorder(
                color = BezierTheme.colorsV3.surfaceDefault,
                borderWidth = layout.borderWidth,
                shape = shape,
        )
    } else {
        Modifier
    }

    Box(
            modifier = modifier
                    .size(layout.length)
                    .then(borderModifier)
                    .graphicsLayer(alpha = containerAlpha),
    ) {
        Image(
                modifier = Modifier
                        .size(layout.length)
                        .clip(shape),
                painter = image,
                contentDescription = contentDescription,
                contentScale = ContentScale.Crop,
        )

        if (status != null) {
            Status(
                    type = status,
                    size = layout.statusSize,
                    modifier = Modifier.offset(x = layout.statusOffsetX, y = layout.statusOffsetY),
            )
        }
    }
}

private const val AvatarDisabledOpacity = 0.4f

enum class AvatarSize {
    Size16,
    Size20,
    Size24,
    Size30,
    Size36,
    Size42,
    Size48,
    Size72,
    Size90,
    Size120,
    Size160;

    internal val layout: AvatarLayoutSpec
        get() = when (this) {
            Size16 -> AvatarLayoutSpec(16.dp, 1.dp, StatusSize.Small, 12.dp, 12.dp)
            Size20 -> AvatarLayoutSpec(20.dp, 1.dp, StatusSize.Small, 14.dp, 14.dp)
            Size24 -> AvatarLayoutSpec(24.dp, 1.5.dp, StatusSize.Small, 18.dp, 18.dp)
            Size30 -> AvatarLayoutSpec(30.dp, 1.5.dp, StatusSize.Medium, 21.dp, 20.dp)
            Size36 -> AvatarLayoutSpec(36.dp, 1.5.dp, StatusSize.Medium, 26.dp, 26.dp)
            Size42 -> AvatarLayoutSpec(42.dp, 2.dp, StatusSize.Medium, 32.dp, 32.dp)
            Size48 -> AvatarLayoutSpec(48.dp, 2.dp, StatusSize.Medium, 36.dp, 37.dp)
            Size72 -> AvatarLayoutSpec(72.dp, 2.5.dp, StatusSize.Large, 55.dp, 54.dp)
            Size90 -> AvatarLayoutSpec(90.dp, 3.dp, StatusSize.XLarge, 68.dp, 68.dp)
            Size120 -> AvatarLayoutSpec(120.dp, 3.5.dp, StatusSize.XLarge, 96.dp, 94.dp)
            Size160 -> AvatarLayoutSpec(160.dp, 4.dp, StatusSize.XLarge, 132.dp, 129.dp)
        }
}

internal data class AvatarLayoutSpec(
        val length: Dp,
        val borderWidth: Dp,
        val statusSize: StatusSize,
        val statusOffsetX: Dp,
        val statusOffsetY: Dp,
)
