package org.elnix.aura.settings.stores.map

import io.github.elnix90.annotations.SettingKey
import io.github.elnix90.annotations.SettingsStore
import io.github.elnix90.core.settings.boolean
import io.github.elnix90.core.settings.int
import io.github.elnix90.core.stores.MapSettingsStore
import org.elnix.aura.i18n.R

@SettingsStore
object UiSettingsStore : MapSettingsStore() {
    @SettingKey
    val fullScreen = boolean(
        title = R.string.fullscreen_app,
        description = R.string.fullscreen_description,
        default = false
    )

    @SettingKey
    val autoNearbyAddress = boolean(
        title = R.string.auto_nearby_address,
        description = R.string.auto_nearby_address_desc,
        default = false
    )

    @SettingKey
    val radiusKm = int(
        title = R.string.address_radius,
        description = R.string.address_radius_desc,
        default = 10,
        allowedRange = 1..100
    )
}
