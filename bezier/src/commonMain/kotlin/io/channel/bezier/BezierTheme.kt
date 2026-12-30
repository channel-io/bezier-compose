package io.channel.bezier

import androidx.compose.foundation.LocalIndication
import androidx.compose.material.LocalContentColor
import androidx.compose.material.LocalRippleConfiguration
import androidx.compose.material.LocalTextStyle
import androidx.compose.material.RippleConfiguration
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.FontFamily
import io.channel.bezier.color.BezierSemanticColorV3
import io.channel.bezier.color.Colors
import io.channel.bezier.color.DarkColor
import io.channel.bezier.color.LightColor
import io.channel.bezier.color.darkColors
import io.channel.bezier.color.lightColors

@Composable
fun BezierTheme(
        isDark: Boolean = BezierTheme.isDark,
        content: @Composable () -> Unit,
) {
    val colors = remember(isDark) {
        when (isDark) {
            true -> darkColors()
            false -> lightColors()
        }
    }
    val colorsV3 = remember(isDark) {
        when (isDark) {
            true -> DarkColor()
            false -> LightColor()
        }
    }

    val contentColor = if (isDark) {
        colorsV3.fillAbsoluteWhiteDefault
    } else {
        colorsV3.fillAbsoluteBlackDefault
    }

    val rippleConfiguration = remember(isDark, contentColor) {
        RippleConfiguration(
                color = contentColor,
                rippleAlpha = RippleAlpha(
                        pressedAlpha = 0.12f,
                        focusedAlpha = 0.12f,
                        draggedAlpha = 0.08f,
                        hoveredAlpha = 0.04f,
                ),
        )
    }
    val fontFamily = BezierTheme.fontFamily
    val textStyle = LocalTextStyle.current.let { if (fontFamily == null) it else it.copy(fontFamily = fontFamily) }

    CompositionLocalProvider(
            LocalColors provides colors,
            LocalColorsV3 provides colorsV3,
            LocalIndication provides ripple(),
            LocalRippleConfiguration provides rippleConfiguration,
            LocalTextStyle provides textStyle,
    ) {
        content()
    }
}

object BezierTheme {

    val colors: Colors
        @Composable
        @ReadOnlyComposable
        @Deprecated("Please Migrate colorsV3")
        get() = LocalColors.current

    val colorsV3: BezierSemanticColorV3
        @Composable
        @ReadOnlyComposable
        get() = LocalColorsV3.current

    fun getColorsV3(): BezierSemanticColorV3 {
        return if (isDark) {
            DarkColor()
        } else {
            LightColor()
        }
    }

    var isDark by mutableStateOf(false)

    /**
     * 앱 전체에서 쓸 글꼴입니다. 폰트 파일은 앱이 갖고, 앱 시작 시 한 번 등록합니다. null이면 시스템 글꼴을 씁니다.
     *
     * Bezier 컴포넌트와 [BezierTheme] 안의 Material `Text`에 적용됩니다. 고정폭인 Code 타이포그래피에는 적용되지 않습니다.
     */
    var fontFamily: FontFamily? by mutableStateOf(null)
}

internal val LocalColors = staticCompositionLocalOf { lightColors() }

internal val LocalColorsV3 = staticCompositionLocalOf<BezierSemanticColorV3> { LightColor() }
