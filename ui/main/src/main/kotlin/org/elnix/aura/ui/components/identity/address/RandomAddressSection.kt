package org.elnix.aura.ui.components.identity.address

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.elnix90.shared.ui.dragon.components.DragonButton
import io.github.elnix90.shared.ui.dragon.components.DragonGroupScope
import org.elnix.aura.i18n.R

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
    DragonButton(
        onClick = onGenerate,
        enabled = permissionGranted && !isLoading,
    ) {
        Text(stringResource(R.string.random_address_nearby))
    }

    if (!permissionGranted) {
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
    } else if (message != null) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
            Text(
                text = message,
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

    if (isLoading) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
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
