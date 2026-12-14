package io.channel.bezier.gradle

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.w3c.dom.Element

internal object BezierIconCodegen {

    private data class PathStyle(
            val fillType: String,
            val fillColor: String,
            val fillAlpha: String,
            val strokeColor: String,
            val strokeAlpha: String,
    )

    fun iconName(resourceName: String): String =
            resourceName.split('_').drop(1).joinToString("") { word -> word.replaceFirstChar { it.uppercaseChar() } }

    fun generate(xml: File, resourceName: String, iconName: String): String {
        val document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(xml)
        val paths = LinkedHashMap<PathStyle, MutableList<String>>()

        val elements = document.getElementsByTagName("path")
        for (index in 0 until elements.length) {
            val element = elements.item(index) as Element
            val segments = SvgPathParser.parse(element.getAttribute("android:pathData"))
            if (segments.isEmpty()) continue

            val style = PathStyle(
                    fillType = element.getAttribute("android:fillType").ifEmpty { "nonZero" },
                    fillColor = element.getAttribute("android:fillColor"),
                    fillAlpha = element.getAttribute("android:fillAlpha"),
                    strokeColor = element.getAttribute("android:strokeColor"),
                    strokeAlpha = element.getAttribute("android:strokeAlpha"),
            )
            segments.mapTo(paths.getOrPut(style) { mutableListOf() }) { it.toKotlin() }
        }

        val builder = paths.entries.joinToString("\n\n") { (style, commands) -> pathCode(xml, style, commands) }
        val cache = "_" + iconName.replaceFirstChar { it.lowercaseChar() }
        val usesFillType = paths.keys.any { it.fillType == "evenOdd" }

        return buildString {
            appendLine("@file:Suppress(\"ObjectPropertyName\", \"UnusedReceiverParameter\")")
            appendLine()
            appendLine("package io.channel.bezier.icon")
            appendLine()
            appendLine("import androidx.compose.ui.graphics.Color")
            if (usesFillType) appendLine("import androidx.compose.ui.graphics.PathFillType")
            appendLine("import androidx.compose.ui.graphics.SolidColor")
            appendLine("import androidx.compose.ui.graphics.vector.ImageVector")
            appendLine("import androidx.compose.ui.graphics.vector.path")
            appendLine("import androidx.compose.ui.unit.dp")
            appendLine("import io.channel.bezier.BezierIcon")
            appendLine("import io.channel.bezier.BezierIcons")
            appendLine("import io.channel.bezier.bezierIcon")
            appendLine()
            appendLine("val BezierIcons.$iconName: BezierIcon")
            appendLine("    get() = bezierIcon(\"$resourceName\") {")
            appendLine("        $cache ?: ImageVector.Builder(")
            appendLine("                name = \"$iconName\",")
            appendLine("                defaultWidth = 24.dp,")
            appendLine("                defaultHeight = 24.dp,")
            appendLine("                viewportWidth = 24f,")
            appendLine("                viewportHeight = 24f,")
            appendLine("        ).apply {")
            appendLine(builder)
            appendLine("        }.build().also {")
            appendLine("            $cache = it")
            appendLine("        }")
            appendLine("    }")
            appendLine()
            appendLine("private var $cache: ImageVector? = null")
        }
    }

    fun resourceIdLookup(resourceNames: List<String>): String = buildString {
        appendLine("package io.channel.bezier")
        appendLine()
        appendLine("import io.channel.bezier.compose.R")
        appendLine()
        appendLine("internal fun bezierIconResourceId(resourceName: String): Int = when (resourceName) {")
        resourceNames.forEach { appendLine("    \"$it\" -> R.drawable.$it") }
        appendLine("    else -> error(\"Unknown Bezier icon resource: \$resourceName\")")
        appendLine("}")
    }

    private fun pathCode(xml: File, style: PathStyle, commands: List<String>): String {
        require(style.fillColor.isNotEmpty()) { "${xml.name}: path without fillColor is not supported" }
        require(style.strokeColor.isEmpty()) { "${xml.name}: strokeColor is not supported" }

        val fillAlpha = style.fillAlpha.ifEmpty { "1.0" }.toDouble()
        val arguments = buildList {
            add("fill = SolidColor(${composeColor(xml, style.fillColor, fillAlpha)})")
            add("strokeLineWidth = 1f")
            if (style.strokeAlpha.isNotEmpty()) add("strokeAlpha = ${style.strokeAlpha}f")
            if (style.fillType == "evenOdd") add("pathFillType = PathFillType.EvenOdd")
        }

        return buildString {
            appendLine("            path(")
            arguments.forEach { appendLine("                    $it,") }
            appendLine("            ) {")
            commands.forEach { appendLine("                $it") }
            append("            }")
        }
    }

    private fun composeColor(xml: File, color: String, alpha: Double): String {
        require(color.startsWith("#")) { "${xml.name}: color should start with #: $color" }
        val digits = color.substring(1).uppercase()
        val hex = if (digits.length <= 4) digits.map { "$it$it" }.joinToString("") else digits
        return when (hex.length) {
            6 -> "Color(0x%02X%s)".format((alpha * 255).toInt(), hex)
            8 -> "Color(0x$hex)"
            else -> error("${xml.name}: invalid color value: $color")
        }
    }

    private fun PathSegment.toKotlin(): String = when (this) {
        is PathSegment.Move -> "moveTo(${x}f, ${y}f)"
        is PathSegment.Line -> "lineTo(${x}f, ${y}f)"
        is PathSegment.Quad -> "quadTo(${cx}f, ${cy}f, ${x}f, ${y}f)"
        is PathSegment.Cubic -> "curveTo(${c1x}f, ${c1y}f, ${c2x}f, ${c2y}f, ${x}f, ${y}f)"
        is PathSegment.Arc ->
            "arcTo(${rx}f, ${ry}f, ${rotation}f, isMoreThanHalf = $largeArc, isPositiveArc = $sweep, ${x}f, ${y}f)"
        PathSegment.Close -> "close()"
    }
}
