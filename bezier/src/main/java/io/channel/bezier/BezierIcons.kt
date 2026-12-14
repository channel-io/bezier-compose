package io.channel.bezier

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.vector.ImageVector

object BezierIcons

interface BezierIcon {
    @get:DrawableRes
    val resourceId: Int
    val imageVector: ImageVector
}


