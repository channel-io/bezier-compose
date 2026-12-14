package io.channel.bezier.gradle

internal sealed interface PathSegment {
    data class Move(val x: Double, val y: Double) : PathSegment
    data class Line(val x: Double, val y: Double) : PathSegment
    data class Quad(val cx: Double, val cy: Double, val x: Double, val y: Double) : PathSegment
    data class Cubic(
            val c1x: Double,
            val c1y: Double,
            val c2x: Double,
            val c2y: Double,
            val x: Double,
            val y: Double,
    ) : PathSegment
    data class Arc(
            val rx: Double,
            val ry: Double,
            val rotation: Double,
            val largeArc: Boolean,
            val sweep: Boolean,
            val x: Double,
            val y: Double,
    ) : PathSegment
    object Close : PathSegment
}

internal object SvgPathParser {

    private val number = Regex("[-+]?(?:\\d+\\.?\\d*|\\.\\d+)(?:[eE][-+]?\\d+)?")

    fun parse(pathData: String): List<PathSegment> {
        val reader = Reader(pathData)
        val segments = mutableListOf<PathSegment>()
        var x = 0.0
        var y = 0.0
        var startX = 0.0
        var startY = 0.0
        var command: Char? = null

        while (true) {
            reader.skipSeparators()
            if (reader.atEnd()) break
            if (reader.atCommand()) {
                command = reader.next()
            } else {
                requireNotNull(command) { "path data must start with a command: $pathData" }
            }
            val relative = command.isLowerCase()
            val baseX = if (relative) x else 0.0
            val baseY = if (relative) y else 0.0

            when (command.uppercaseChar()) {
                'M' -> {
                    x = reader.number() + baseX
                    y = reader.number() + baseY
                    startX = x
                    startY = y
                    segments += PathSegment.Move(x, y)
                    command = if (relative) 'l' else 'L'
                }
                'Z' -> {
                    segments += PathSegment.Close
                    x = startX
                    y = startY
                    command = null
                }
                'L' -> {
                    x = reader.number() + baseX
                    y = reader.number() + baseY
                    segments += PathSegment.Line(x, y)
                }
                'H' -> {
                    x = reader.number() + baseX
                    segments += PathSegment.Line(x, y)
                }
                'V' -> {
                    y = reader.number() + baseY
                    segments += PathSegment.Line(x, y)
                }
                'C' -> {
                    val segment = PathSegment.Cubic(
                            reader.number() + baseX, reader.number() + baseY,
                            reader.number() + baseX, reader.number() + baseY,
                            reader.number() + baseX, reader.number() + baseY,
                    )
                    segments += segment
                    x = segment.x
                    y = segment.y
                }
                'S' -> {
                    val previous = segments.lastOrNull() as? PathSegment.Cubic
                    val c1x = if (previous != null) x + x - previous.c2x else x
                    val c1y = if (previous != null) y + y - previous.c2y else y
                    val segment = PathSegment.Cubic(
                            c1x, c1y,
                            reader.number() + baseX, reader.number() + baseY,
                            reader.number() + baseX, reader.number() + baseY,
                    )
                    segments += segment
                    x = segment.x
                    y = segment.y
                }
                'Q' -> {
                    val segment = PathSegment.Quad(
                            reader.number() + baseX, reader.number() + baseY,
                            reader.number() + baseX, reader.number() + baseY,
                    )
                    segments += segment
                    x = segment.x
                    y = segment.y
                }
                'T' -> {
                    val previous = segments.lastOrNull() as? PathSegment.Quad
                    val cx = if (previous != null) x + x - previous.cx else x
                    val cy = if (previous != null) y + y - previous.cy else y
                    val segment = PathSegment.Quad(cx, cy, reader.number() + baseX, reader.number() + baseY)
                    segments += segment
                    x = segment.x
                    y = segment.y
                }
                'A' -> {
                    val rx = reader.number()
                    val ry = reader.number()
                    val rotation = reader.number()
                    val largeArc = reader.flag()
                    val sweep = reader.flag()
                    x = reader.number() + baseX
                    y = reader.number() + baseY
                    segments += if (rx == 0.0 || ry == 0.0) {
                        PathSegment.Line(x, y)
                    } else {
                        PathSegment.Arc(rx, ry, rotation, largeArc, sweep, x, y)
                    }
                }
                else -> error("unsupported path command '$command': $pathData")
            }
        }
        return segments
    }

    private class Reader(private val text: String) {
        private var index = 0

        fun atEnd(): Boolean = index >= text.length

        fun atCommand(): Boolean = text[index].isLetter() && text[index] != 'e' && text[index] != 'E'

        fun next(): Char = text[index++]

        fun skipSeparators() {
            while (index < text.length && (text[index].isWhitespace() || text[index] == ',')) index++
        }

        fun number(): Double {
            skipSeparators()
            val match = number.matchAt(text, index) ?: error("expected a number at $index: $text")
            index = match.range.last + 1
            return match.value.toDouble()
        }

        fun flag(): Boolean {
            skipSeparators()
            return when (text.getOrNull(index++)) {
                '0' -> false
                '1' -> true
                else -> error("expected an arc flag at ${index - 1}: $text")
            }
        }
    }
}
