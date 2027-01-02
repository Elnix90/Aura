package org.elnix.aura.ui.settings.debug

import android.system.Os.kill
import androidx.activity.ComponentActivity
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import io.github.elnix90.shared.ui.dragon.components.DragonButton
import io.github.elnix90.shared.ui.dragon.components.DragonSettingsGroup
import io.github.elnix90.shared.ui.dragon.expandable.ExpandableSection
import io.github.elnix90.shared.ui.dragon.expandable.rememberExpandableSection
import io.github.elnix90.ui.Setting
import kotlinx.coroutines.launch
import org.elnix.aura.base.navigaton.NavigationRoute
import org.elnix.aura.base.utils.LifecycleUtils
import org.elnix.aura.i18n.R
import org.elnix.aura.settings.AllStores
import org.elnix.aura.settings.stores.map.DebugSettingsStore
import org.elnix.aura.settings.stores.map.PrivateSettingsStore
import org.elnix.aura.ui.helpers.settings.RouteItem
import org.elnix.aura.ui.helpers.settings.SettingsScaffold

@Composable
fun DebugTab() {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    val storeResetSectionState = rememberExpandableSection(title = R.string.store_reset, description = null, icon = R.drawable.reset)

    SettingsScaffold(
        title = stringResource(R.string.debug),
        helpText = "Advanced developer tools and system overrides.",
        onReset = null,
        resetText = null
    ) {
        DragonSettingsGroup { Setting(DebugSettingsStore.debugEnabled) }

        DragonSettingsGroup(R.string.logs) {
            RouteItem(NavigationRoute.Logs)
        }

        DragonSettingsGroup(R.string.ui_flow_and_debug) {
            DragonButton(
                onClick = { scope.launch { PrivateSettingsStore.lastSeenVersionCodeWhatsNew.reset() } },
            ) {
                Text(text = "Show What's New sheet")
            }

            Setting(PrivateSettingsStore.hideBetaVersionWarning)
        }

        DragonSettingsGroup(R.string.risky) {
            DragonButton(
                onClick = {
                    @Suppress("DIVISION_BY_ZERO")
                    5 / 0
                },
            ) { Text(text = "What is 5 / 0? \uD83E\uDD2F") }

            DragonButton(
                onClick = { LifecycleUtils.closeApp(ctx as ComponentActivity) },
            ) { Text("Close app (gently)") }

            DragonButton(
                onClick = { kill(9, 9) },
            ) { Text("☠\uFE0F Kill Process") }
        }

        DragonSettingsGroup(R.string.dangerous_actions) {
            Setting(DebugSettingsStore.disableExtensionSignatureCheck)

            ExpandableSection(storeResetSectionState) {
                AllStores.forEach { store ->
                    DragonButton(
                        onClick = { scope.launch { store.resetAll() } },
                        isCancel = true,
                    ) {
                        Text("Reset ${store.name}")
                    }
                }
            }
        }
    }
}
