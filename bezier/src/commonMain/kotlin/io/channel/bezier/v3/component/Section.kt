package io.channel.bezier.v3.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.channel.bezier.BezierTheme
import io.channel.bezier.component.BezierText
import io.channel.bezier.interaction.interactionComponent
import io.channel.bezier.typography.BezierTypo
import io.channel.bezier.typography.BezierWeight

@Composable
fun Section(
        modifier: Modifier = Modifier,
        label: String? = null,
        labelColor: SectionLabelColor = SectionLabelColor.NeutralDark,
        labelLeadingContent: (@Composable () -> Unit)? = null,
        labelTrailingContent: (@Composable () -> Unit)? = null,
        variant: SectionVariant = SectionVariant.Solid,
        content: @Composable () -> Unit,
) {
    Column(
            modifier = modifier.fillMaxWidth(),
    ) {
        if (label != null) {
            SectionLabel(
                    label = label,
                    color = labelColor,
                    leadingContent = labelLeadingContent,
                    trailingContent = labelTrailingContent,
            )
        }

        when (variant) {
            SectionVariant.Solid -> Column(
                    modifier = Modifier.fillMaxWidth(),
                    content = { content() },
            )

            SectionVariant.Card -> Card(
                    modifier = Modifier.fillMaxWidth(),
                    content = content,
            )
        }
    }
}

@Composable
private fun SectionLabel(
        label: String,
        color: SectionLabelColor,
        leadingContent: (@Composable () -> Unit)?,
        trailingContent: (@Composable () -> Unit)?,
        modifier: Modifier = Modifier,
) {
    Row(
            modifier = modifier
                    .semantics { interactionComponent = "Section" }
                    .fillMaxWidth()
                    .heightIn(min = SectionLabelMinHeight)
                    .padding(horizontal = SectionLabelHorizontalPadding),
            horizontalArrangement = Arrangement.spacedBy(SectionLabelTrailingGap),
            verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(SectionLabelLeadingGap),
                verticalAlignment = Alignment.CenterVertically,
        ) {
            if (leadingContent != null) {
                Box(modifier = Modifier.size(SectionLabelSlotSize)) {
                    leadingContent()
                }
            }

            BezierText(
                    text = label,
                    typo = BezierTypo.TextMedium,
                    weight = BezierWeight.Bold,
                    color = color.textColor(),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    modifier = Modifier.weight(1f),
            )
        }

        if (trailingContent != null) {
            Box(
                    modifier = Modifier.height(SectionLabelSlotSize),
                    contentAlignment = Alignment.Center,
            ) {
                trailingContent()
            }
        }
    }
}

enum class SectionVariant {
    Solid,
    Card,
}

enum class SectionLabelColor {
    NeutralDark,
    NeutralLight,
}

@Composable
internal fun SectionLabelColor.textColor(): Color = when (this) {
    SectionLabelColor.NeutralDark -> BezierTheme.colorsV3.textNeutralDefault
    SectionLabelColor.NeutralLight -> BezierTheme.colorsV3.textNeutralLighter
}

private val SectionLabelMinHeight: Dp = 32.dp
private val SectionLabelHorizontalPadding: Dp = 10.dp
private val SectionLabelLeadingGap: Dp = 8.dp
private val SectionLabelTrailingGap: Dp = 4.dp
private val SectionLabelSlotSize: Dp = 20.dp
