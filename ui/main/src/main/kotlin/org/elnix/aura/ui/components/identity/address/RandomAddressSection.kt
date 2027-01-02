package org.elnix.aura.ui.components.identity.address

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.elnix90.shared.ui.base.components.Spacer
import io.github.elnix90.shared.ui.dragon.components.DragonButton
import io.github.elnix90.shared.ui.dragon.components.DragonGroupScope
import org.elnix.aura.i18n.R
import java.util.Locale
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun DragonGroupScope.RandomAddressSection(
    onGenerate: () -> Unit,
    isLoading: Boolean,
    permissionGranted: Boolean,
    message: String?,
    canOpenLocationSettings: Boolean,
    onRequestPermission: () -> Unit,
    onOpenLocationSettings: () -> Unit,
) {
    this@RandomAddressSection.DragonButton(
        onClick = onGenerate,
        enabled = permissionGranted && !isLoading,
    ) {
        AnimatedContent(
            targetState = isLoading,
            transitionSpec = {
                fadeIn(animationSpec = tween(180)) togetherWith fadeOut(animationSpec = tween(120))
            },
            label = "nearbyAddressButtonIcon",
        ) { loading ->
            if (loading) {
                LoadingIndicator(modifier = Modifier.size(18.dp))
            } else {
                Icon(
                    painter = painterResource(R.drawable.location_on),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
        Spacer(8.dp)
        Text(stringResource(R.string.random_address_nearby))
    }

    AnimatedVisibility(visible = !permissionGranted) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
            Text(
                text = stringResource(R.string.location_permission_required),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.error,
            )
            this@RandomAddressSection.DragonButton(onClick = onRequestPermission) {
                Text(stringResource(R.string.grant_location_permission))
            }
        }
    }

    AnimatedVisibility(visible = permissionGranted && message != null) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
            Text(
                text = message.orEmpty(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.error,
            )
            if (canOpenLocationSettings) {
                this@RandomAddressSection.DragonButton(onClick = onOpenLocationSettings) {
                    Text(stringResource(R.string.open_location_settings))
                }
            }
        }
    }

    AnimatedVisibility(visible = isLoading) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
            LoadingIndicator(modifier = Modifier.size(20.dp))
            Text(
                text = stringResource(R.string.generating_address),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

internal fun formatNearbyDistance(
    distanceMeters: Double,
    locale: Locale = Locale.getDefault(),
): String = if (distanceMeters < 1000) {
    "${distanceMeters.roundToInt()} m"
} else {
    String.format(locale, "%.1f km", distanceMeters / 1000)
}
