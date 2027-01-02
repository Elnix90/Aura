package org.elnix.aura.ui.components.identity.common

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.elnix90.shared.theme.AppObjectsColors
import io.github.elnix90.shared.ui.base.animation.Icon
import io.github.elnix90.shared.ui.base.animation.rememberAnimatedIcon
import io.github.elnix90.shared.ui.dragon.components.DragonGroupScope
import org.elnix.aura.i18n.R

@Composable
internal fun DragonGroupScope.IdentityTextField(
    value: String,
    onValueChange: (String) -> Unit,
    onShuffle: (() -> Unit)?,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    singleLine: Boolean = true,
    keyboardType: KeyboardType = KeyboardType.Text,
    capitalize: Boolean = true,
    readOnly: Boolean = false,
    onFocusChanged: ((Boolean) -> Unit)? = null,
    horizontalPadding: Dp = 10.dp,
) {
    val focusModifier = if (onFocusChanged != null) {
        Modifier.onFocusChanged { onFocusChanged(it.isFocused) }
    } else {
        Modifier
    }

    val animatedIcon = rememberAnimatedIcon()

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = if (placeholder.isNotEmpty()) {
            { Text(placeholder) }
        } else {
            null
        },
        singleLine = singleLine,
        readOnly = readOnly,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            capitalization = if (capitalize) KeyboardCapitalization.Sentences else KeyboardCapitalization.Unspecified
        ),
        shape = MaterialTheme.shapes.extraLarge,
        trailingIcon = if (onShuffle != null) {
            {
                animatedIcon.Icon(R.drawable.shuffle) {
                    animatedIcon.setSuccess()
                    onShuffle()
                }
            }
        } else {
            null
        },
        colors = AppObjectsColors.outlinedTextFieldColors(
            backgroundColor = Color.Transparent,
            onBackgroundColor = MaterialTheme.colorScheme.onSurface,
            removeBorder = true
        ),
        modifier = modifier
            .fillMaxWidth()
            .dragonSettingGroup(padding = false)
            .padding(horizontal = horizontalPadding, vertical = 2.dp)
            .then(focusModifier),
    )
}
