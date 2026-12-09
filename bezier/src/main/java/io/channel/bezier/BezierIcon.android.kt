package io.channel.bezier

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.vector.ImageVector

actual interface BezierIcon {
    @get:DrawableRes
    val resourceId: Int
    actual val imageVector: ImageVector
}

internal actual fun bezierIcon(resourceName: String, buildImageVector: () -> ImageVector): BezierIcon {
    val resourceId = bezierIconResourceId(resourceName)
    return object : BezierIcon {
        override val resourceId: Int = resourceId
        override val imageVector: ImageVector
            get() = buildImageVector()
    }
}
