package org.elnix.aura.ui.dragon.components

import androidx.compose.runtime.Composable
import io.github.elnix90.shared.ui.dragon.components.DragonIconButton
import org.elnix.aura.i18n.R

@Composable
fun ShuffleIcon(onClick: () -> Unit) {
    DragonIconButton(
        icon = R.drawable.shuffle,
        contentDescription = R.string.shuffle_this_field,
        onClick = onClick
    )
}
