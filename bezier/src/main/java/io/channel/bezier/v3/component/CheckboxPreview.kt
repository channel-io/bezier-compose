package io.channel.bezier.v3.component

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.typography.BezierTypo

@Preview(showBackground = true, widthDp = 640)
@Preview(showBackground = true, widthDp = 640, uiMode = UI_MODE_NIGHT_YES)
@Composable
private fun CheckboxMatrixPreview() {
    BezierTheme(isDark = isSystemInDarkTheme()) {
        Column(
                modifier = Modifier
                        .background(BezierTheme.colorsV3.surfaceDefault)
                        .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(width = 140.dp, height = 40.dp))
                listOf("default", "error", "disabled").forEach { stateLabel ->
                    Box(
                            modifier = Modifier.size(width = 160.dp, height = 40.dp),
                            contentAlignment = Alignment.CenterStart,
                    ) {
                        BezierText(
                                text = stateLabel,
                                typo = BezierTypo.TextMedium,
                                color = BezierTheme.colorsV3.textNeutralDefault,
                        )
                    }
                }
            }

            CheckboxState.entries.forEach { state ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                            modifier = Modifier.size(width = 140.dp, height = 40.dp),
                            contentAlignment = Alignment.CenterStart,
                    ) {
                        BezierText(
                                text = state.name,
                                typo = BezierTypo.TextMedium,
                                color = BezierTheme.colorsV3.textNeutralDefault,
                        )
                    }
                    Box(modifier = Modifier.size(width = 160.dp, height = 40.dp)) {
                        Checkbox(checked = state, label = "Label", onClick = {})
                    }
                    Box(modifier = Modifier.size(width = 160.dp, height = 40.dp)) {
                        Checkbox(checked = state, label = "Label", onClick = {}, hasError = true)
                    }
                    Box(modifier = Modifier.size(width = 160.dp, height = 40.dp)) {
                        Checkbox(checked = state, label = "Label", onClick = {}, enabled = false)
                    }
                }
            }
        }
    }
}
