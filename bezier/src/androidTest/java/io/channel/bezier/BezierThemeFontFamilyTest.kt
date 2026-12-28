package io.channel.bezier

import androidx.compose.foundation.layout.Column
import androidx.compose.material.Text
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import io.channel.bezier.component.BezierText
import io.channel.bezier.component.ChannelDialog
import io.channel.bezier.component.Tag
import io.channel.bezier.component.TextField
import io.channel.bezier.typography.BezierTypo
import io.channel.bezier.v3.component.Badge
import io.channel.bezier.v3.component.BadgeSize
import io.channel.bezier.v3.component.Search
import io.channel.bezier.v3.component.TextArea
import io.channel.bezier.v3.component.TextInput
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class BezierThemeFontFamilyTest {

    @get:Rule
    val composeRule = createComposeRule()

    @After
    fun tearDown() {
        BezierTheme.fontFamily = null
    }

    @Test
    fun registeredFontFamilyReachesEveryTextExceptCodeAndExplicitFont() {
        composeRule.setContent {
            BezierTheme {
                Column {
                    Text("text", fontSize = 16.sp)
                    BezierText("bezierText", BezierTypo.TextMedium)
                    BezierText("code", BezierTypo.CodeMedium)
                    BadgeSize.entries.forEach { Badge("badge$it", size = it) }
                    Tag(text = "tag")
                    Search("search", {})
                    TextInput("textInput", {})
                    TextArea("textArea", {})
                    TextField("textField", {})
                    TextField("", {}, placeholder = { Text("placeholder") })
                    TextField("explicit", {}, textStyle = TextStyle(fontFamily = FontFamily.Cursive))
                }
                ChannelDialog(
                        onDismissRequest = {},
                        title = { Text("dialogTitle") },
                        description = { Text("dialogDescription") },
                ) {}
            }
        }
        val texts = fontFamilies().keys
        val fixed = mapOf("code" to FontFamily.Monospace, "explicit" to FontFamily.Cursive)

        assertEquals(texts.associateWith { fixed[it] }, fontFamilies())

        composeRule.runOnIdle { BezierTheme.fontFamily = FontFamily.Serif }

        assertEquals(texts.associateWith { fixed[it] ?: FontFamily.Serif }, fontFamilies())
        assertEquals(13 + BadgeSize.entries.size, texts.size)
    }

    private fun fontFamilies(): Map<String, FontFamily?> =
            composeRule.onAllNodes(SemanticsMatcher.keyIsDefined(SemanticsActions.GetTextLayoutResult), useUnmergedTree = true)
                    .fetchSemanticsNodes()
                    .associate { node ->
                        val results = mutableListOf<TextLayoutResult>()
                        composeRule.runOnUiThread {
                            node.config.getOrNull(SemanticsActions.GetTextLayoutResult)?.action?.invoke(results)
                        }
                        val input = results.single().layoutInput
                        input.text.text to input.style.fontFamily
                    }
}
