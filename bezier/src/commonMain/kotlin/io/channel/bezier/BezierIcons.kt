package io.channel.bezier

import androidx.compose.ui.graphics.vector.ImageVector

object BezierIcons

expect interface BezierIcon {
    val imageVector: ImageVector
}

internal expect fun bezierIcon(resourceName: String, buildImageVector: () -> ImageVector): BezierIcon
