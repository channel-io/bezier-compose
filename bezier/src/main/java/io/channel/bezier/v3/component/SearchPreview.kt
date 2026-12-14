package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.icon.Search

@Composable
private fun SearchMatrix() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Text(
                    text = "hasValue = false",
                    color = BezierTheme.colorsV3.textNeutralDefault,
            )
            Search(
                    value = "",
                    onValueChange = {},
                    placeholder = "Search by name, email, phone",
                    modifier = Modifier.fillMaxWidth(),
            )
            Search(
                    value = "",
                    onValueChange = {},
                    placeholder = "Search by name, email, phone",
                    enabled = false,
                    modifier = Modifier.fillMaxWidth(),
            )

            Text(
                    text = "hasValue = true",
                    color = BezierTheme.colorsV3.textNeutralDefault,
            )
            Search(
                    value = "John Doe",
                    onValueChange = {},
                    modifier = Modifier.fillMaxWidth(),
            )
            Search(
                    value = "John Doe",
                    onValueChange = {},
                    enabled = false,
                    modifier = Modifier.fillMaxWidth(),
            )

            Text(
                    text = "cancelButton = true",
                    color = BezierTheme.colorsV3.textNeutralDefault,
            )
            Search(
                    value = "John Doe",
                    onValueChange = {},
                    cancelText = "Cancel",
                    modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Preview(showBackground = true, widthDp = 360, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun SearchMatrixPreview() = SearchMatrix()
