package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierIcons
import io.channel.bezier.BezierTheme
import io.channel.bezier.icon.Plus

@Composable
private fun ItemsPreviewContent() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
        ) {
            NavigationItem(
                    modifier = Modifier.width(328.dp),
                    leadingIcon = BezierIcons.Plus,
                    label = "Center content",
            )
            SelectItem(
                    modifier = Modifier.width(328.dp),
                    leadingIcon = BezierIcons.Plus,
                    label = "Center content",
                    value = "Value",
            )
            MultiSelectItem(
                    modifier = Modifier.width(328.dp),
                    leadingIcon = BezierIcons.Plus,
                    label = "Center content",
                    value = "Value1, Value2",
            )
            OutlinkItem(
                    modifier = Modifier.width(328.dp),
                    leadingIcon = BezierIcons.Plus,
                    label = "Center content",
            )
            ActionItem(
                    modifier = Modifier.width(328.dp),
                    leadingIcon = BezierIcons.Plus,
                    label = "Center content",
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 400)
@Composable
private fun ItemsPreview() = ItemsPreviewContent()

@Preview(showBackground = true, widthDp = 400, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun ItemsDarkPreview() = ItemsPreviewContent()
