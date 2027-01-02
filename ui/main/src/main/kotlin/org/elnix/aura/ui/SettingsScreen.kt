package org.elnix.aura.ui

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ButtonGroupScope
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.elnix90.core.util.clearAllData
import io.github.elnix90.runtime.asState
import io.github.elnix90.shared.ui.base.components.Spacer
import io.github.elnix90.shared.ui.dragon.components.DragonSettingsGroup
import kotlinx.coroutines.launch
import org.elnix.aura.base.Constants.URLs.DISCORD_INVITE_LINK
import org.elnix.aura.base.Constants.URLs.ELNIX90_BUY_ME_A_COFFEE
import org.elnix.aura.base.Constants.URLs.ELNIX90_GITHUB_PROFILE_LINK
import org.elnix.aura.base.Constants.URLs.GITHUB_REPO_ISSUES_LINK
import org.elnix.aura.base.Constants.URLs.GITHUB_REPO_LINK
import org.elnix.aura.base.Constants.URLs.GITHUB_REPO_RELEASES_LINK
import org.elnix.aura.base.Constants.URLs.MAILTO_LINK
import org.elnix.aura.base.navigaton.NavigationRoute
import org.elnix.aura.base.utils.CopyPasteUtils.copyToClipboard
import org.elnix.aura.base.utils.LifecycleUtils.closeApp
import org.elnix.aura.base.utils.VersionsUtils.getVersionCode
import org.elnix.aura.base.utils.VersionsUtils.getVersionName
import org.elnix.aura.base.utils.VersionsUtils.isBetaVersion
import org.elnix.aura.i18n.R
import org.elnix.aura.models.SecurityViewModel
import org.elnix.aura.settings.stores.map.DebugSettingsStore
import org.elnix.aura.settings.stores.map.PrivateSettingsStore
import org.elnix.aura.ui.base.activityViewModel
import org.elnix.aura.ui.base.asState
import org.elnix.aura.ui.base.compositionlocals.LocalNavigator
import org.elnix.aura.ui.components.BuildTypeChip
import org.elnix.aura.ui.components.CodeNameChip
import org.elnix.aura.ui.components.VersionCodeChip
import org.elnix.aura.ui.components.VersionNumberChip
import org.elnix.aura.ui.dialogs.LocalePickerSheet
import org.elnix.aura.ui.helpers.settings.ContributorItem
import org.elnix.aura.ui.helpers.settings.RouteItem
import org.elnix.aura.ui.helpers.settings.SettingsItem
import org.elnix.aura.ui.helpers.settings.SettingsScaffold
import org.elnix.aura.ui.warning.BetaVersionType
import org.elnix.aura.ui.warning.BetaVersionWarning

@SuppressLint("LocalContextGetResourceValueCall")
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SettingsScreen(
    securityViewModel: SecurityViewModel = activityViewModel(),
) {
    val ctx = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val navigator = LocalNavigator.current
    val scope = rememberCoroutineScope()

    val versionCode = ctx.getVersionCode()
    val versionName = ctx.getVersionName()
    val signatureMatched by securityViewModel.signatureMatched.asState()

    val isDebugModeEnabled by DebugSettingsStore.debugEnabled.asState()

    var toast by remember { mutableStateOf<Toast?>(null) }
    var timesClickedOnVersion by remember { mutableIntStateOf(0) }

    var showLanguageSheet by remember { mutableStateOf(false) }

    val hideBetaVersionWarning by PrivateSettingsStore.hideBetaVersionWarning.asState(true)
    val showBetaVersionWarning = remember(hideBetaVersionWarning) {
        ctx.isBetaVersion() && !hideBetaVersionWarning
    }

    SettingsScaffold(
        title = stringResource(R.string.settings),
        onBack = navigator::onBack,
        helpText = stringResource(R.string.settings),
        resetTitle = stringResource(R.string.reset_all_settings),
        resetText = stringResource(R.string.every_setting_will_return_to_its_default_state_this_cannot_be_undone_the_app_will_kill_itself),
        onReset = {
            scope.launch {
                clearAllData()
                closeApp(ctx as ComponentActivity)
            }
        }
    ) {
        AnimatedVisibility(showBetaVersionWarning) {
            BetaVersionWarning(BetaVersionType.App)
        }

        AnimatedVisibility(!signatureMatched) {
            BetaVersionWarning(BetaVersionType.Custom(R.string.signature_not_matched))
        }

        DragonSettingsGroup {
            RouteItem(NavigationRoute.Appearance)
            RouteItem(NavigationRoute.Behavior)

            SettingsItem(
                title = stringResource(R.string.language),
                icon = R.drawable.web,
                onClick = { showLanguageSheet = true }
            )

            if (isDebugModeEnabled) {
                RouteItem(NavigationRoute.Debug)
            }
        }

        DragonSettingsGroup(R.string.about) {
            Row(
                modifier = Modifier
                    .dragonSettingGroup(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                fun ButtonGroupScope.ic(
                    @DrawableRes ic: Int,
                    link: String,
                    `is`: MutableInteractionSource
                ) {
                    customItem(
                        buttonGroupContent = {
                            Icon(
                                painter = painterResource(ic),
                                contentDescription = null,
                                tint = Color.Unspecified,
                                modifier = Modifier
                                    .weight(1f)
                                    .animateWidth(`is`)
                                    .height(40.dp)
                                    .clip(MaterialTheme.shapes.extraLarge)
                                    .clickable(interactionSource = `is`) { uriHandler.openUri(link) }
                                    .padding(vertical = 8.dp)
                            )
                        }
                    ) {}
                }

                val githubIcon = if (MaterialTheme.colorScheme.background.luminance() < 0.5) {
                    R.drawable.github_invertocat_white
                } else {
                    R.drawable.github_invertocat_black
                }

                val interactionSources = remember { List(6) { MutableInteractionSource() } }
                ButtonGroup(
                    overflowIndicator = { ButtonGroupDefaults.OverflowIndicator(it) },
                    horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween)
                ) {
                    ic(githubIcon, GITHUB_REPO_LINK, interactionSources[0])
                    ic(R.drawable.discord_symbol_blurple, DISCORD_INVITE_LINK, interactionSources[1])
//                    ic(R.drawable.weblate_icon, WEBLATE_LINK, interactionSources[4])
                    ic(R.drawable.protonmail_icon, MAILTO_LINK, interactionSources[5])
                }
            }

            SettingsItem(
                title = stringResource(R.string.source_code),
                icon = R.drawable.code,
                trailingIcon = R.drawable.open_in_new,
                onLongClick = { ctx.copyToClipboard(GITHUB_REPO_LINK) }
            ) { uriHandler.openUri(GITHUB_REPO_LINK) }

            SettingsItem(
                title = stringResource(R.string.changelogs),
                icon = R.drawable.source_notes,
                trailingIcon = R.drawable.open_in_new,
                onExternalClick = { uriHandler.openUri("$GITHUB_REPO_LINK/blob/main/fastlane/metadata/android/en-US/changelogs/$versionCode.txt") }
            ) { navigator.navigate(NavigationRoute.Changelogs) }

            SettingsItem(
                title = stringResource(R.string.check_for_update),
                description = stringResource(R.string.check_for_updates_github),
                icon = R.drawable.reset,
                trailingIcon = R.drawable.open_in_new,
                onLongClick = { ctx.copyToClipboard(GITHUB_REPO_RELEASES_LINK) }
            ) { uriHandler.openUri(GITHUB_REPO_RELEASES_LINK) }

            SettingsItem(
                title = stringResource(R.string.report_a_bug),
                description = stringResource(R.string.open_an_issue_on_github),
                icon = R.drawable.report,
                trailingIcon = R.drawable.open_in_new,
                onLongClick = { ctx.copyToClipboard(GITHUB_REPO_ISSUES_LINK) }
            ) { uriHandler.openUri(GITHUB_REPO_ISSUES_LINK) }
        }

        DragonSettingsGroup(R.string.app_developer) {
            ContributorItem(
                name = "Elnix90",
                imageRes = R.drawable.elnix90,
                description = stringResource(R.string.app_developer),
                githubUrl = ELNIX90_GITHUB_PROFILE_LINK
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .dragonSettingGroup {
                        clickable { uriHandler.openUri(ELNIX90_BUY_ME_A_COFFEE) }
                    }
            ) {
                Icon(
                    painter = painterResource(R.drawable.buy_me_a_coffee),
                    contentDescription = stringResource(R.string.buy_me_a_coffee),
                    modifier = Modifier.size(32.dp)
                )
                Text(
                    text = stringResource(R.string.buy_me_a_coffee),
                    style = MaterialTheme.typography.bodySmallEmphasized
                )
            }
        }

        Card(shape = MaterialTheme.shapes.extraLarge) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .size(140.dp)
                            .background(MaterialTheme.colorScheme.background, MaterialShapes.Cookie9Sided.toShape())
                            .padding(20.dp)
                    ) {
                        Image(
                            painter = painterResource(R.mipmap.ic_launcher_foreground),
                            contentDescription = stringResource(R.string.app_name),
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Spacer(16.dp)

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val debugModeAlreadyEnabledText =
                            stringResource(R.string.debug_mode_already_enabled)
                        val versionNameCopiedToClipboard =
                            stringResource(R.string.version_copied_to_clipboard)

                        TextRow(stringResource(R.string.version), {
                            VersionNumberChip(
                                modifier = Modifier.clickable(
                                    indication = null,
                                    interactionSource = remember { MutableInteractionSource() }
                                ) {
                                    toast?.cancel()

                                    when {
                                        timesClickedOnVersion == 0 -> {
                                            timesClickedOnVersion += 1
                                            ctx.copyToClipboard(versionName)
                                            toast = Toast.makeText(
                                                ctx,
                                                versionNameCopiedToClipboard,
                                                Toast.LENGTH_SHORT
                                            )
                                            toast?.show()
                                        }

                                        isDebugModeEnabled -> {
                                            toast = Toast.makeText(
                                                ctx,
                                                debugModeAlreadyEnabledText,
                                                Toast.LENGTH_SHORT
                                            )
                                            toast?.show()
                                        }

                                        timesClickedOnVersion < 6 -> {
                                            timesClickedOnVersion++
                                            if (timesClickedOnVersion > 2) {
                                                toast = Toast.makeText(
                                                    ctx,
                                                    ctx.getString(
                                                        R.string.debug_enable_countdown,
                                                        7 - timesClickedOnVersion,
                                                    ),
                                                    Toast.LENGTH_SHORT
                                                )
                                            }
                                            toast?.show()
                                        }

                                        else -> {
                                            scope.launch { DebugSettingsStore.debugEnabled.set(true) }
                                        }
                                    }
                                }
                            )
                        })

                        TextRow(stringResource(R.string.code_name_string), { CodeNameChip() })
                        TextRow(stringResource(R.string.version_code), { VersionCodeChip() })
                        TextRow(stringResource(R.string.build_type), { BuildTypeChip() })
                    }
                }

                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.titleLargeEmphasized,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = stringResource(R.string.app_tagline),
                    style = MaterialTheme.typography.bodyLargeEmphasized,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(24.dp)
    }

    if (showLanguageSheet) {
        LocalePickerSheet { showLanguageSheet = false }
    }
}

@Composable
private fun TextRow(
    text: String,
    tag: @Composable RowScope.() -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = "$text:",
            style = MaterialTheme.typography.bodySmallEmphasized
        )
        tag()
    }
}
