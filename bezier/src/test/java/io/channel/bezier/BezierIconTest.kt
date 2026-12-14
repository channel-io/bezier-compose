package io.channel.bezier

import io.channel.bezier.compose.R
import io.channel.bezier.icon.Ai
import io.channel.bezier.icon.Check
import io.channel.bezier.icon.Heading1
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class BezierIconTest {

    @Test
    fun resourceIdPointsToTheIconDrawable() {
        assertEquals(R.drawable.icon_ai, BezierIcons.Ai.resourceId)
        assertEquals(R.drawable.icon_check, BezierIcons.Check.resourceId)
        assertEquals(R.drawable.icon_heading_1, BezierIcons.Heading1.resourceId)
    }

    @Test
    fun imageVectorIsBuiltOnceAndReused() {
        val vector = BezierIcons.Check.imageVector

        assertEquals("Check", vector.name)
        assertSame(vector, BezierIcons.Check.imageVector)
    }
}
