package io.channel.bezier.v3.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme

@Composable
fun Card(
        modifier: Modifier = Modifier,
        content: @Composable () -> Unit,
) {
    val shape = RoundedCornerShape(CardCornerRadius)

    Column(
            modifier = modifier
                    .clip(shape)
                    .background(BezierTheme.colorsV3.surfaceHigh)
                    .border(
                            width = CardBorderWidth,
                            color = BezierTheme.colorsV3.borderNeutralDefault,
                            shape = shape,
                    )
                    .padding(horizontal = CardHorizontalPadding, vertical = CardVerticalPadding),
    ) {
        content()
    }
}

private val CardCornerRadius: Dp = 16.dp
private val CardBorderWidth: Dp = 1.dp
private val CardHorizontalPadding: Dp = 4.dp
private val CardVerticalPadding: Dp = 2.dp
