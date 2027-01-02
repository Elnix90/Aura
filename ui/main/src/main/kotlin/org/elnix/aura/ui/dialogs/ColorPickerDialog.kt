package org.elnix.aura.ui.dialogs

import android.content.ClipData
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.elnix90.shared.ui.base.animation.Icon
import io.github.elnix90.shared.ui.base.animation.rememberAnimatedIcon
import io.github.elnix90.shared.ui.dragon.colors.GradientColorPicker
import kotlinx.coroutines.launch
import org.elnix.aura.i18n.R
import org.elnix.aura.ktx.randomColor
import org.elnix.aura.ktx.toColor
import org.elnix.aura.ktx.toHexWithAlpha

@Composable
fun ColorPickerDialog(
    initialColor: Color? = null,
    onDismissRequest: () -> Unit,
    onAddNewColor: (Color) -> Unit
) {
    val clipboardManager = LocalClipboard.current
    val scope = rememberCoroutineScope()

    var color by remember { mutableStateOf(initialColor ?: randomColor()) }
    val hexCode = color.toHexWithAlpha.removePrefix("#")

    val pastingIconStatus = rememberAnimatedIcon()
    val copyIconStatus = rememberAnimatedIcon()
    val randomColorStatus = rememberAnimatedIcon()

    AlertDialog(
        onDismissRequest = onDismissRequest,
        icon = {
            Icon(
                painter = androidx.compose.ui.res.painterResource(R.drawable.colorize_filled),
                contentDescription = null
            )
        },
        title = { Text(stringResource(R.string.color_picker)) },
        confirmButton = {
            TextButton(
                onClick = {
                    onAddNewColor(color)
                    onDismissRequest()
                }
            ) {
                Text(stringResource(R.string.save))
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismissRequest
            ) {
                Text(stringResource(R.string.cancel))
            }
        },
        text = {
            val context = LocalContext.current

            fun copyHexTextToClipboard() {
                scope.launch {
                    try {
                        clipboardManager.setClipEntry(
                            ClipEntry(
                                ClipData.newPlainText(
                                    "hexCode",
                                    "#$hexCode"
                                )
                            )
                        )
                        copyIconStatus.setSuccess()
                    } catch (_: Exception) {
                        copyIconStatus.setError()
                    }
                }
            }

            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                GradientColorPicker(
                    actualColor = color,
                    onColorSelected = { color = it }
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clickable(
                            indication = null,
                            interactionSource = null,
                            onClick = ::copyHexTextToClipboard
                        )
                ) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(MaterialTheme.shapes.large)
                            .background(color)
                    )
                    Text("#$hexCode")
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    copyIconStatus.Icon(R.drawable.copy, onClick = ::copyHexTextToClipboard)

                    pastingIconStatus.Icon(R.drawable.paste) {
                        scope.launch {
                            val clip = clipboardManager.getClipEntry()?.clipData ?: run {
                                pastingIconStatus.setError()
                                return@launch
                            }
                            if (clip.itemCount == 0) {
                                pastingIconStatus.setError()
                                return@launch
                            }

                            clip.getItemAt(0).coerceToText(context)?.toString()?.let { pasted ->
                                try {
                                    color = pasted.trim().toColor()
                                    pastingIconStatus.setSuccess()
                                } catch (_: Exception) {
                                    pastingIconStatus.setError()
                                }
                            }
                        }
                    }

                    randomColorStatus.Icon(R.drawable.shuffle) {
                        color = randomColor(minLuminance = 1f)
                        randomColorStatus.setSuccess()
                    }
                }
            }
        }
    )
}
