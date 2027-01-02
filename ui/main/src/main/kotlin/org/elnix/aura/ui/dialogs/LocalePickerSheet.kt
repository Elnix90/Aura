package org.elnix.aura.ui.dialogs

import android.app.LocaleConfig
import android.app.LocaleManager
import android.os.Build
import android.os.LocaleList
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import kotlinx.coroutines.launch
import org.elnix.aura.i18n.R
import java.util.Locale

private data class AppLocale(
    val locale: Locale,
    val name: String
)

// yeeted from nsh04/Tomato

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LocalePickerSheet(onDismissRequest: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    val currentLocales = remember {
        if (Build.VERSION.SDK_INT >= 33) {
            ctx.getSystemService(LocaleManager::class.java).applicationLocales
        } else {
            LocaleList.getEmptyLocaleList()
        }
    }

    val supportedLocaleList: List<AppLocale>? = remember {
        if (Build.VERSION.SDK_INT >= 33) {
            val supportedLocales = LocaleConfig(ctx).supportedLocales
            if (supportedLocales != null) {
                buildList {
                    for (i in 0 until supportedLocales.size()) {
                        val locale = supportedLocales.get(i)
                        add(
                            AppLocale(
                                locale,
                                locale.getDisplayName(locale).replaceFirstChar {
                                    it.uppercase()
                                },
                            )
                        )
                    }
                }.sortedBy { it.name }
            } else {
                null
            }
        } else {
            null
        }
    }

    val systemDefaultLabel = stringResource(R.string.system_default)
    val sections = remember(supportedLocaleList, currentLocales, systemDefaultLabel) {
        if (supportedLocaleList == null) {
            emptyList()
        } else {
            val defaultItem = PickerItem<Locale?>(
                value = null,
                label = systemDefaultLabel,
                selected = currentLocales.isEmpty,
                key = "default",
            )
            val localeItems = supportedLocaleList.map { item ->
                PickerItem<Locale?>(
                    value = item.locale,
                    label = item.name,
                    selected = !currentLocales.isEmpty && item.locale == currentLocales.get(0),
                    key = item.locale.toLanguageTag(),
                )
            }
            listOf(listOf(defaultItem), localeItems)
        }
    }

    SegmentedPickerSheet(
        sections = sections,
        onDismissRequest = onDismissRequest,
    ) { locale ->
        scope.launch {
            if (Build.VERSION.SDK_INT >= 33) {
                ctx.getSystemService(LocaleManager::class.java).applicationLocales =
                    if (locale == null) LocaleList() else LocaleList(locale)
            }
        }.invokeOnCompletion { onDismissRequest() }
    }
}

@Composable
fun listItemColors(): ListItemColors {
    return ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun segmentedListItemShapes(
    index: Int,
    count: Int,
    singleElement: Boolean = count == 1,
): ListItemShapes =
    ListItemDefaults.segmentedShapes(
        index,
        count,
        ListItemDefaults.shapes(
            shape = if (singleElement) shapes.large else shapes.extraSmall,
            selectedShape = shapes.extraLargeIncreased,
            pressedShape = shapes.extraLargeIncreased,
            focusedShape = shapes.large,
            hoveredShape = shapes.extraLarge,
            draggedShape = shapes.extraLargeIncreased,
        ),
    )
