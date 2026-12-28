package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme

@Composable
private fun BaseItemPreviewContent() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            BaseItem(
                    modifier = Modifier.width(328.dp),
                    label = "Small item",
                    size = BaseItemSize.Small,
                    leadingContent = { PreviewLeading() },
                    centerSlot = { PreviewCenterSlot() },
                    trailingContent = { PreviewTrailing() },
            )

            BaseItem(
                    modifier = Modifier.width(328.dp),
                    label = "Medium item with a long label that gets truncated",
                    description = "Description text",
                    size = BaseItemSize.Medium,
                    leadingContent = { PreviewLeading() },
                    centerSlot = { PreviewCenterSlot() },
                    trailingContent = { PreviewTrailing() },
            )

            BaseItem(
                    modifier = Modifier.width(328.dp),
                    label = "Large item",
                    description = "Description text",
                    size = BaseItemSize.Large,
                    leadingContent = { PreviewLeading() },
                    trailingContent = { PreviewTrailing() },
            )
        }
    }
}

@Composable
private fun PreviewLeading() {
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
                    .size(width = 8.dp, height = 8.dp)
                    .clip(CircleShape)
                    .background(BezierTheme.colorsV3.fillNeutralHeavier),
    )
}

@Composable
private fun PreviewTrailing() {
    Box(
            modifier = Modifier
                    .size(24.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(BezierTheme.colorsV3.fillNeutralDefault),
    )
}

@Preview(showBackground = true, widthDp = 400)
@Composable
private fun BaseItemPreview() = BaseItemPreviewContent()

@Preview(showBackground = true, widthDp = 400, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun BaseItemDarkPreview() = BaseItemPreviewContent()
