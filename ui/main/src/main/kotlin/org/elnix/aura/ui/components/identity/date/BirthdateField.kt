package org.elnix.aura.ui.components.identity.date

import android.text.format.DateFormat
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.paneTitle
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import io.github.elnix90.shared.ui.animation.bouncySpec
import io.github.elnix90.shared.ui.base.animation.barsContentTransform
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.elnix.aura.i18n.R
import java.text.SimpleDateFormat
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import kotlin.time.Duration.Companion.milliseconds

/**
 * Birthdate field that opens the Material date picker.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun BirthdateField(
    value: String,
    onValueChange: (String) -> Unit,
    onShuffle: () -> Unit,
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var showPicker by remember { mutableStateOf(false) }
    val description = stringResource(R.string.open)

    val rotation = remember { Animatable(0f) }

    SplitButtonLayout(
        leadingButton = {
            SplitButtonDefaults.LeadingButton(
                onClick = { showPicker = true }
            ) {
                AnimatedContent(
                    targetState = value,
                    transitionSpec = { barsContentTransform }
                ) { value ->

                    val locale = LocalLocale.current.platformLocale
                    val formattedDate = try {
                        val date = SimpleDateFormat("yyyy-MM-dd", locale).parse(value)
                        date?.let { DateFormat.getLongDateFormat(ctx).format(it) }
                    } catch (_: Exception) {
                        value
                    }

                    Text((formattedDate ?: "").ifEmpty { stringResource(R.string.pick_a_date) })
                }
            }
        },
        // Icon-only trailing button should have a tooltip for a11y.
        trailingButton = {
            TooltipBox(
                positionProvider =
                    TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
                tooltip = {
                    PlainTooltip(
                        modifier =
                            Modifier.semantics {
                                liveRegion = LiveRegionMode.Assertive
                                paneTitle = description
                            }
                    ) {
                        Text(description)
                    }
                },
                state = rememberTooltipState(),
            ) {
                SplitButtonDefaults.TrailingButton(
                    checked = rotation.value != 0f,
                    onCheckedChange = {
                        scope.launch {
                            rotation.animateTo(
                                targetValue = 360f,
                                animationSpec = bouncySpec()
                            )
                            rotation.snapTo(0f)
                        }
                        scope.launch {
                            delay(200.milliseconds)
                            onShuffle()
                        }
                    },
                    modifier = Modifier.semantics {
                        stateDescription = if (showPicker) "Expanded" else "Collapsed"
                        contentDescription = description
                    }
                ) {

                    Icon(
                        painter = painterResource(R.drawable.shuffle),
                        contentDescription = null,
                        modifier = Modifier
                            .size(SplitButtonDefaults.TrailingIconSize)
                            .graphicsLayer {
                                this.rotationZ = rotation.value
                            }
                    )
                }
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
    )

    if (showPicker) {
        val initialMillis = runCatching {
            LocalDate.parse(value).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
        }.getOrNull()
        val pickerState = rememberDatePickerState(initialSelectedDateMillis = initialMillis)
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(onClick = {
                    pickerState.selectedDateMillis?.let { millis ->
                        val date = Instant.ofEpochMilli(millis).atZone(ZoneOffset.UTC).toLocalDate()
                        onValueChange(date.toString())
                    }
                    showPicker = false
                }) {
                    Text(stringResource(R.string.save))
                }
            },
            dismissButton = {
                TextButton(onClick = { showPicker = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        ) {
            DatePicker(state = pickerState, showModeToggle = false)
        }
    }
}
