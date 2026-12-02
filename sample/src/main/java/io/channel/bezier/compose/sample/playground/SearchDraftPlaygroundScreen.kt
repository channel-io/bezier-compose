package io.channel.bezier.compose.sample.playground

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.channel.bezier.BezierIcons
import io.channel.bezier.BezierTheme
import io.channel.bezier.icon.ArrowLeft
import io.channel.bezier.icon.CancelCircleFilled
import io.channel.bezier.icon.Check
import io.channel.bezier.icon.Search
import io.channel.bezier.typography.BezierTypo
import io.channel.bezier.v3.component.IconButton
import io.channel.bezier.v3.component.IconButtonSize
import io.channel.bezier.v3.component.IconButtonVariant

/**
 * 검색바 시안 (E 방향).
 * - 높이 38, 모서리 12, 테두리 없음, 글자 15sp(TextLarge)
 * - 평소 배경 fillNeutralLighter(Black3), 포커스하면 변화량(%)만큼 어두워짐
 * - 전환 300ms, 포커스하면 1.2% 커졌다 자리 잡음
 * - 포커스 중이고 글자가 있으면 지우기 버튼
 */
private val DraftHeight = 38.dp
private val DraftRadius = 12.dp
private val DraftHorizontalPadding = 14.dp
private val DraftGap = 8.dp
private val DraftIconSize = 20.dp
private const val DraftDurationMillis = 300
private const val DraftFocusScale = 1.012f
private val DraftScaleEasing = CubicBezierEasing(0.3f, 1.3f, 0.5f, 1f)

private enum class Delta(val label: String, val percent: Float) {
    One("1%", 1f),
    OneHalf("1.5%", 1.5f),
    Two("2%", 2f),
}

private enum class DraftScreen(val label: String) {
    Assign("담당자"),
    ListSelect("목록 선택"),
    Compare("전체 비교"),
}

@Composable
private fun SearchDraft(
        value: String,
        onValueChange: (String) -> Unit,
        delta: Delta,
        modifier: Modifier = Modifier,
        placeholder: String? = null,
) {
    val colors = BezierTheme.colorsV3
    val interactionSource = remember { MutableInteractionSource() }
    val focused by interactionSource.collectIsFocusedAsState()
    val focusRequester = remember { FocusRequester() }

    // 흰 화면 위에 올린 기준 색에서 변화량만큼 어둡게
    val base = colors.fillNeutralLighter.compositeOver(colors.surface)
    val shift = -delta.percent / 100f
    val focusedColor = Color(
            red = (base.red + shift).coerceIn(0f, 1f),
            green = (base.green + shift).coerceIn(0f, 1f),
            blue = (base.blue + shift).coerceIn(0f, 1f),
    )
    // 애니메이션 값은 그리기 단계에서만 읽어 입력칸이 매 프레임 다시 그려지거나 글자가 확대되지 않게 한다
    val fill = animateColorAsState(
            targetValue = if (focused) focusedColor else base,
            animationSpec = tween(DraftDurationMillis, easing = FastOutSlowInEasing),
            label = "searchDraftFill",
    )
    val scale = animateFloatAsState(
            targetValue = if (focused) DraftFocusScale else 1f,
            animationSpec = tween(DraftDurationMillis, easing = DraftScaleEasing),
            label = "searchDraftScale",
    )
    val clearVisible = focused && value.isNotEmpty()
    val clearAlpha = animateFloatAsState(
            targetValue = if (clearVisible) 1f else 0f,
            animationSpec = tween(if (clearVisible) 160 else 120),
            label = "searchDraftClearAlpha",
    )
    val clearScale = animateFloatAsState(
            targetValue = if (clearVisible) 1f else 0.6f,
            animationSpec = if (clearVisible) spring(dampingRatio = Spring.DampingRatioMediumBouncy) else tween(120),
            label = "searchDraftClearScale",
    )
    val textStyle = remember(colors.textNeutral) {
        TextStyle(
                color = colors.textNeutral,
                fontSize = BezierTypo.TextLarge.fontSize,
                lineHeight = BezierTypo.TextLarge.lineHeight,
                letterSpacing = BezierTypo.TextLarge.letterSpacing,
        )
    }

    BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier
                    .height(DraftHeight)
                    .drawBehind {
                        // 배경만 살짝 키우고 글자·커서는 그대로 둔다
                        scale(scale.value) {
                            drawRoundRect(color = fill.value, cornerRadius = CornerRadius(DraftRadius.toPx()))
                        }
                    }
                    .focusRequester(focusRequester)
                    .padding(horizontal = DraftHorizontalPadding),
            textStyle = textStyle,
            singleLine = true,
            interactionSource = interactionSource,
            cursorBrush = SolidColor(colors.textNeutral),
            decorationBox = { innerTextField ->
                Row(
                        modifier = Modifier.fillMaxSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(DraftGap),
                ) {
                    Icon(
                            imageVector = BezierIcons.Search.imageVector,
                            contentDescription = null,
                            tint = colors.iconNeutral,
                            modifier = Modifier.size(DraftIconSize),
                    )
                    Box(modifier = Modifier.weight(1f)) {
                        innerTextField()
                        if (value.isEmpty() && placeholder != null) {
                            Text(
                                    text = placeholder,
                                    color = colors.textNeutralLighter,
                                    fontSize = BezierTypo.TextLarge.fontSize,
                                    lineHeight = BezierTypo.TextLarge.lineHeight,
                                    letterSpacing = BezierTypo.TextLarge.letterSpacing,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                    // 지우기 버튼 자리는 항상 비워 둬서, 버튼이 나타나도 글자 칸 폭이 바뀌지 않게 한다
                    Box(modifier = Modifier.size(DraftIconSize)) {
                        Icon(
                                imageVector = BezierIcons.CancelCircleFilled.imageVector,
                                contentDescription = "지우기",
                                tint = colors.iconNeutral,
                                modifier = Modifier
                                        .size(DraftIconSize)
                                        .graphicsLayer {
                                            alpha = clearAlpha.value
                                            scaleX = clearScale.value
                                            scaleY = clearScale.value
                                        }
                                        .clickable(
                                                interactionSource = remember { MutableInteractionSource() },
                                                indication = null,
                                                enabled = clearVisible,
                                        ) {
                                            onValueChange("")
                                            focusRequester.requestFocus()
                                        },
                        )
                    }
                }
            },
    )
}

@Composable
fun SearchDraftPlaygroundScreen(onBack: () -> Unit) {
    var delta by remember { mutableStateOf(Delta.Two) }
    var screen by remember { mutableStateOf(DraftScreen.Assign) }
    val focusManager = LocalFocusManager.current

    Scaffold(
            topBar = {
                TopAppBar(
                        title = { Text("Search 시안 (E)") },
                        navigationIcon = {
                            IconButton(
                                    icon = BezierIcons.ArrowLeft,
                                    onClick = onBack,
                                    size = IconButtonSize.Medium,
                                    variant = IconButtonVariant.Ghost,
                                    contentDescription = "Back",
                            )
                        },
                )
            },
    ) { padding ->
        Column(
                modifier = Modifier
                        .padding(padding)
                        .fillMaxSize()
                        .pointerInput(Unit) { detectTapGestures { focusManager.clearFocus() } }
                        .verticalScroll(rememberScrollState()),
        ) {
            EnumControl("화면", DraftScreen.values(), screen, { it.label }) { screen = it }
            if (screen != DraftScreen.Compare) {
                EnumControl("변화량", Delta.values(), delta, { it.label }) { delta = it }
            }
            Divider()

            Box(
                    modifier = Modifier
                            .fillMaxWidth()
                            .background(BezierTheme.colorsV3.surface),
            ) {
                when (screen) {
                    DraftScreen.Assign -> AssignMock(delta)
                    DraftScreen.ListSelect -> ListSelectMock(delta)
                    DraftScreen.Compare -> CompareAll()
                }
            }
        }
    }
}

@Composable
private fun AssignMock(delta: Delta) {
    val colors = BezierTheme.colorsV3
    var query by remember { mutableStateOf("") }
    val members = listOf(
            Triple("고객 상담팀", "김채널", "상담 중 · channel@channel.io"),
            Triple("고객 상담팀", "이매니저", "대기 중 · manager@channel.io"),
            Triple("팀원 아님", "박서포트", "자리 비움 · support@channel.io"),
    ).filter { query.isBlank() || it.second.contains(query) || it.third.contains(query) }

    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
        MockTopBar(title = "담당자", trailing = "확인")
        Spacer(Modifier.height(8.dp))
        SearchDraft(
                value = query,
                onValueChange = { query = it },
                delta = delta,
                placeholder = "팀 멤버 검색",
                modifier = Modifier.fillMaxWidth(),
        )
        Text(
                text = "오퍼레이터 시트가 켜진 사람만 담당자가 될 수 있어요.",
                color = colors.textNeutralLighter,
                fontSize = 13.sp,
                modifier = Modifier.padding(start = 4.dp, top = 8.dp, bottom = 4.dp),
        )
        if (query.isBlank()) {
            MemberRow(name = "담당자 없음", sub = null, checked = false)
        }
        members.groupBy { it.first }.forEach { (section, rows) ->
            Text(
                    text = section,
                    color = colors.textNeutralLighter,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 12.dp, bottom = 2.dp),
            )
            rows.forEach { MemberRow(name = it.second, sub = it.third, checked = it.second == "김채널") }
        }
        if (members.isEmpty()) {
            Text(text = "검색 결과가 없어요.", color = colors.textNeutralLighter, fontSize = 14.sp, modifier = Modifier.padding(16.dp))
        }
        Spacer(Modifier.height(240.dp))
    }
}

@Composable
private fun ListSelectMock(delta: Delta) {
    val colors = BezierTheme.colorsV3
    var query by remember { mutableStateOf("채널") }
    val options = listOf("채널톡", "채널서비스", "채널코퍼레이션", "카카오", "네이버")
            .filter { query.isBlank() || it.contains(query) }

    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
        MockTopBar(title = "회사명", trailing = null)
        Text(text = "회사명", color = colors.textNeutralLighter, fontSize = 13.sp, modifier = Modifier.padding(4.dp))
        Row(
                modifier = Modifier.padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            listOf("채널톡", "카카오", "네이버").forEach { Chip("$it  ✕") }
        }
        Divider()
        Spacer(Modifier.height(12.dp))
        SearchDraft(
                value = query,
                onValueChange = { query = it },
                delta = delta,
                placeholder = "검색",
                modifier = Modifier.fillMaxWidth(),
        )
        if (query.isNotBlank()) {
            Row(
                    modifier = Modifier.padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                        modifier = Modifier
                                .size(22.dp)
                                .clip(CircleShape)
                                .background(colors.textAccentBlue),
                        contentAlignment = Alignment.Center,
                ) { Text(text = "+", color = Color.White, fontSize = 16.sp) }
                Text(text = "'$query' 입력", color = colors.textAccentBlue, fontSize = 14.sp)
            }
        }
        options.forEach { option ->
            Row(
                    modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
            ) {
                Chip(option)
                Spacer(Modifier.weight(1f))
                if (option == "채널톡") {
                    Icon(
                            imageVector = BezierIcons.Check.imageVector,
                            contentDescription = null,
                            tint = colors.iconNeutralHeavy,
                            modifier = Modifier.size(22.dp),
                    )
                }
            }
        }
        Spacer(Modifier.height(240.dp))
    }
}

@Composable
private fun CompareAll() {
    val colors = BezierTheme.colorsV3
    Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(
                text = "기준 fillNeutralLighter(Black3). 눌러서 포커스 색을 비교해 보세요.",
                color = colors.textNeutralLight,
                fontSize = 13.sp,
        )
        Delta.values().forEach { delta ->
            CompareRow("어두워짐 ${delta.label}", delta)
        }
        Spacer(Modifier.height(240.dp))
    }
}

@Composable
private fun CompareRow(label: String, delta: Delta) {
    var value by remember { mutableStateOf("") }
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(text = label, color = BezierTheme.colorsV3.textNeutral, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        SearchDraft(
                value = value,
                onValueChange = { value = it },
                delta = delta,
                placeholder = "팀 멤버 검색",
                modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun MockTopBar(title: String, trailing: String?) {
    val colors = BezierTheme.colorsV3
    Box(
            modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
    ) {
        Icon(
                imageVector = BezierIcons.ArrowLeft.imageVector,
                contentDescription = null,
                tint = colors.iconNeutralHeavy,
                modifier = Modifier
                        .align(Alignment.CenterStart)
                        .size(24.dp),
        )
        Text(
                text = title,
                color = colors.textNeutral,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Center),
        )
        if (trailing != null) {
            Text(
                    text = trailing,
                    color = colors.textNeutral,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.CenterEnd),
            )
        }
    }
}

@Composable
private fun MemberRow(name: String, sub: String?, checked: Boolean) {
    val colors = BezierTheme.colorsV3
    Row(
            modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
                modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(colors.fillGreyHeavy),
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(text = name, color = colors.textNeutral, fontSize = 16.sp)
            if (sub != null) {
                Text(text = sub, color = colors.textNeutralLighter, fontSize = 13.sp)
            }
        }
        if (checked) {
            Icon(
                    imageVector = BezierIcons.Check.imageVector,
                    contentDescription = null,
                    tint = colors.iconNeutralHeavy,
                    modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
private fun Chip(text: String) {
    Text(
            text = text,
            color = BezierTheme.colorsV3.textNeutral,
            fontSize = 15.sp,
            modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(BezierTheme.colorsV3.fillNeutralLight)
                    .padding(horizontal = 8.dp, vertical = 3.dp),
    )
}
