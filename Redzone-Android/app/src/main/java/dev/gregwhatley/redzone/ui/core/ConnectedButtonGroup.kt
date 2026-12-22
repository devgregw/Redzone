package dev.gregwhatley.redzone.ui.core

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlexBox
import androidx.compose.foundation.layout.FlexDirection
import androidx.compose.foundation.layout.FlexWrap
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.ToggleButtonShapes
import androidx.compose.material3.ToggleButtonSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEachIndexed
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

private data class ConnectedButtonGroupItem(
    val label: String,
    val icon: @Composable (() -> Unit),
    val checked: Boolean,
    val onCheckedChange: suspend CoroutineScope.() -> Unit
) {
    @Composable
    fun ButtonContent(shapes: ToggleButtonShapes) {
        val scope = rememberCoroutineScope()
        ToggleButton(
            checked = checked,
            onCheckedChange = { scope.launch { onCheckedChange() } },
            shapes = shapes
        ) {
            icon()
            Spacer(Modifier.size(ToggleButtonDefaults.IconSpacing))
            Text(label)
        }
    }
}

sealed interface ConnectedButtonGroupScope {
    fun toggleButton(label: String, icon: @Composable () -> Unit, checked: Boolean, onCheckedChange: suspend CoroutineScope.() -> Unit)
}

private class ConnectedButtonGroupScopeImpl: ConnectedButtonGroupScope {
    val items: MutableList<ConnectedButtonGroupItem> = emptyList<ConnectedButtonGroupItem>().toMutableList()
    val itemCount: Int
        get() = items.size

    override fun toggleButton(
        label: String,
        icon: @Composable (() -> Unit),
        checked: Boolean,
        onCheckedChange: suspend CoroutineScope.() -> Unit
    ) {
        items.add(ConnectedButtonGroupItem(label, icon, checked, onCheckedChange))
    }
}

@Composable
private fun rememberConnectedButtonGroupScopeState(content: ConnectedButtonGroupScope.() -> Unit): State<ConnectedButtonGroupScopeImpl> {
    val latestContent = rememberUpdatedState(content)
    return remember {
        derivedStateOf {
            ConnectedButtonGroupScopeImpl().apply(latestContent.value)
        }
    }
}

@Composable
fun ConnectedButtonGroup(title: String, content: ConnectedButtonGroupScope.() -> Unit) {
    val scope by rememberConnectedButtonGroupScopeState(content)
    Column(
        modifier = Modifier.padding(8.dp).fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val padding =
            ToggleButtonDefaults.contentPaddingFor(ToggleButtonSize.Medium, true)
                .calculateStartPadding(LocalLayoutDirection.current)
        Text(
            title,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = padding)
        )
        FlexBox(
            config = {
                direction(FlexDirection.Row)
                wrap(FlexWrap.Wrap)
                columnGap(ButtonGroupDefaults.ConnectedSpaceBetween)
                rowGap(2.dp)
            },
        ) {
            scope.items.fastForEachIndexed { i, item ->
                item.ButtonContent(
                    when (i) {
                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                        scope.itemCount - 1 -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                    }
                )
            }
        }
    }
}