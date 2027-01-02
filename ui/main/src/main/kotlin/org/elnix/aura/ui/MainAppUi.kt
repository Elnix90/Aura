package org.elnix.aura.ui

import android.annotation.SuppressLint
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import io.github.elnix90.runtime.asState
import kotlinx.coroutines.launch
import org.elnix.aura.base.navigaton.NavigationRoute
import org.elnix.aura.database.models.IdentityValues
import org.elnix.aura.models.IdentitiesViewModel
import org.elnix.aura.settings.stores.map.OnboardingSettingsStore
import org.elnix.aura.settings.stores.map.UiSettingsStore
import org.elnix.aura.ui.base.Navigator
import org.elnix.aura.ui.base.activityViewModel
import org.elnix.aura.ui.base.animation.horizontalMetadata
import org.elnix.aura.ui.base.animation.verticalMetadata
import org.elnix.aura.ui.base.compositionlocals.LocalNavigator
import org.elnix.aura.ui.base.compositionlocals.ProvideGlobalCompositionLocals
import org.elnix.aura.ui.helpers.LauncherSnackbarHost
import org.elnix.aura.ui.settings.customization.AppearanceTab
import org.elnix.aura.ui.settings.customization.BehaviorTab
import org.elnix.aura.ui.settings.debug.DebugTab
import org.elnix.aura.ui.settings.debug.LogsTab
import org.elnix.aura.ui.settings.debug.LogsViewerScreen
import org.elnix.aura.ui.warning.SignatureWarningDialog
import org.elnix.aura.ui.welcome.WelcomeScreen
import org.elnix.aura.ui.whatsnew.ChangelogsScreen
import org.elnix.aura.ui.whatsnew.WhatsNewBottomSheet

@SuppressLint("LocalContextGetResourceValueCall")
@Composable
fun MainAppUi(
    identitiesViewModel: IdentitiesViewModel = activityViewModel()
) {
    val onboardingCompleted by OnboardingSettingsStore.completed.asState()
    val onboardingScope = rememberCoroutineScope()
    if (!onboardingCompleted) {
        WelcomeScreen { gender, ageRange, country, autoNearby ->
            onboardingScope.launch {
                OnboardingSettingsStore.gender.set(gender)
                OnboardingSettingsStore.ageRange.set(ageRange)
                OnboardingSettingsStore.country.set(country)
                UiSettingsStore.autoNearbyAddress.set(autoNearby)
                OnboardingSettingsStore.completed.set(true)
            }
        }
        return
    }

    val startScreen = NavigationRoute.Main
    val backStack = rememberNavBackStack(startScreen)

    val navigator: Navigator = object : Navigator {
        override fun navigate(screen: NavigationRoute) {
            backStack.remove(screen)
            backStack.add(screen)
        }

        override fun onBack() {
            // Popping the only screen will crash so this avoids it
            if (backStack.size == 1) return
            backStack.removeLastOrNull()
        }

        override fun popBackMainScreen() {
            backStack.clear()
            backStack.add(NavigationRoute.Main)
        }
    }

    ProvideGlobalCompositionLocals {
        CompositionLocalProvider(
            LocalNavigator provides navigator
        ) {
            Scaffold(
                snackbarHost = { LauncherSnackbarHost() },
                contentWindowInsets = WindowInsets(),
                containerColor = MaterialTheme.colorScheme.background
            ) { paddingValues ->

                NavDisplay(
                    backStack = backStack,
                    modifier = Modifier.padding(paddingValues),
                    onBack = { navigator.onBack() },
                    entryDecorators = listOf(
                        rememberSaveableStateHolderNavEntryDecorator(),
                        rememberViewModelStoreNavEntryDecorator()
                    ),
                    predictivePopTransitionSpec = {
                        ContentTransform(
                            fadeIn(),
                            slideOutHorizontally { it },
                        )
                    },
                    popTransitionSpec = {
                        ContentTransform(
                            fadeIn(),
                            slideOutHorizontally { it },
                        )
                    },
                    entryProvider = entryProvider {
                        entry<NavigationRoute.Main>(metadata = verticalMetadata) { MainScreen() }
                        entry<NavigationRoute.Settings>(metadata = horizontalMetadata) { SettingsScreen() }
                        entry<NavigationRoute.Appearance>(metadata = horizontalMetadata) { AppearanceTab() }
                        entry<NavigationRoute.Behavior>(metadata = horizontalMetadata) { BehaviorTab() }
                        entry<NavigationRoute.Changelogs>(metadata = horizontalMetadata) { ChangelogsScreen() }
                        entry<NavigationRoute.Debug>(metadata = horizontalMetadata) { DebugTab() }
                        entry<NavigationRoute.Logs>(metadata = horizontalMetadata) { LogsTab() }
                        entry<NavigationRoute.LogsViewer>(metadata = horizontalMetadata) { key -> LogsViewerScreen(key.filename) }
                        entry<NavigationRoute.EditIdentity>(metadata = horizontalMetadata) { key ->
                            val identityId = key.id
                            if (identityId == null) {
                                IdentityEditorScreen(
                                    identityId = null,
                                    initialValues = IdentityValues(),
                                    isCreatingNew = true,
                                )
                            } else {
                                val identity by identitiesViewModel.observeIdentity(identityId).collectAsState(null)
                                identity?.let { loaded ->
                                    IdentityEditorScreen(
                                        identityId = identityId,
                                        initialValues = loaded.toValues(),
                                        isCreatingNew = false,
                                    )
                                }
                            }
                        }
                    }
                )

                WhatsNewBottomSheet()
                SignatureWarningDialog()
            }
        }
    }
}
