package io.channel.bezier

import androidx.compose.ui.graphics.vector.ImageVector

actual interface BezierIcon {
    actual val imageVector: ImageVector
}

internal actual fun bezierIcon(resourceName: String, buildImageVector: () -> ImageVector): BezierIcon =
        object : BezierIcon {
            override val imageVector: ImageVector
                get() = buildImageVector()
        }
