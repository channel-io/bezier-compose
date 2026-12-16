package io.channel.bezier.compose.sample.playground

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ComponentListScreen(
        onSelectButton: () -> Unit,
        onSelectIconButton: () -> Unit,
        onSelectBadge: () -> Unit,
        onSelectTag: () -> Unit,
        onSelectAvatar: () -> Unit,
        onSelectAvatarGroup: () -> Unit,
        onSelectSpinner: () -> Unit,
        onSelectProgressBar: () -> Unit,
        onSelectStatus: () -> Unit,
        onSelectSwitch: () -> Unit,
        onSelectDivider: () -> Unit,
        onSelectToast: () -> Unit,
        onSelectCard: () -> Unit,
        onSelectSection: () -> Unit,
        onSelectCollapsibleSection: () -> Unit,
        onSelectTextInput: () -> Unit,
        onSelectBanner: () -> Unit,
        onSelectBaseItem: () -> Unit,
        onSelectCheckbox: () -> Unit,
        onSelectFloatingBanner: () -> Unit,
        onSelectItems: () -> Unit,
        onSelectTextArea: () -> Unit,
        onSelectModal: () -> Unit,
        onSelectConfirmModal: () -> Unit,
        onSelectSearch: () -> Unit,
        onSelectDropdownMenu: () -> Unit,
        onSelectBottomSheetContent: () -> Unit,
) {
    Scaffold(
            topBar = {
                TopAppBar(
                        modifier = Modifier.statusBarsPadding(),
                        title = { Text("v3 Components") },
                )
            },
    ) { padding ->
        Column(
                modifier = Modifier
                        .padding(padding)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom)),
        ) {
            ComponentRow("Button", onClick = onSelectButton)
            Divider()
            ComponentRow("IconButton", onClick = onSelectIconButton)
            Divider()
            ComponentRow("Badge", onClick = onSelectBadge)
            Divider()
            ComponentRow("Tag", onClick = onSelectTag)
            Divider()
            ComponentRow("Avatar", onClick = onSelectAvatar)
            Divider()
            ComponentRow("AvatarGroup", onClick = onSelectAvatarGroup)
            Divider()
            ComponentRow("Spinner", onClick = onSelectSpinner)
            Divider()
            ComponentRow("ProgressBar", onClick = onSelectProgressBar)
            Divider()
            ComponentRow("Status", onClick = onSelectStatus)
            Divider()
            ComponentRow("Switch", onClick = onSelectSwitch)
            Divider()
            ComponentRow("Divider", onClick = onSelectDivider)
            Divider()
            ComponentRow("Toast", onClick = onSelectToast)
            Divider()
            ComponentRow("Card", onClick = onSelectCard)
            Divider()
            ComponentRow("Section", onClick = onSelectSection)
            Divider()
            ComponentRow("CollapsibleSection", onClick = onSelectCollapsibleSection)
            Divider()
            ComponentRow("TextInput", onClick = onSelectTextInput)
            Divider()
            ComponentRow("Banner", onClick = onSelectBanner)
            Divider()
            ComponentRow("BaseItem", onClick = onSelectBaseItem)
            Divider()
            ComponentRow("Checkbox", onClick = onSelectCheckbox)
            Divider()
            ComponentRow("FloatingBanner", onClick = onSelectFloatingBanner)
            Divider()
            ComponentRow("Items", onClick = onSelectItems)
            Divider()
            ComponentRow("TextArea", onClick = onSelectTextArea)
            Divider()
            ComponentRow("Modal", onClick = onSelectModal)
            Divider()
            ComponentRow("ConfirmModal", onClick = onSelectConfirmModal)
            Divider()
            ComponentRow("Search", onClick = onSelectSearch)
            Divider()
            ComponentRow("DropdownMenu", onClick = onSelectDropdownMenu)
            Divider()
            ComponentRow("BottomSheetContent", onClick = onSelectBottomSheetContent)
            Divider()
        }
    }
}

@Composable
private fun ComponentRow(name: String, onClick: () -> Unit) {
    Box(
            modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onClick)
                    .padding(16.dp),
    ) {
        Text(text = name)
    }
}
