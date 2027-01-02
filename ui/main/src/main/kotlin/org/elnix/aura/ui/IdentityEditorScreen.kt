package org.elnix.aura.ui

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.retain.retain
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import io.github.elnix90.runtime.asState
import io.github.elnix90.shared.theme.AppObjectsColors
import io.github.elnix90.shared.ui.base.components.BoxedIcon
import io.github.elnix90.shared.ui.base.modifiers.conditional
import io.github.elnix90.shared.ui.dragon.components.DragonGroupScope
import io.github.elnix90.shared.ui.dragon.components.DragonSettingsGroup
import io.github.elnix90.shared.ui.dragon.components.ResetIcon
import io.github.elnix90.shared.ui.dragon.text.TextWithDescription
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.elnix.aura.database.models.AddressData
import org.elnix.aura.database.models.IdentityCardShape
import org.elnix.aura.database.models.IdentityValues
import org.elnix.aura.database.random.GeneratorPreferences
import org.elnix.aura.database.remote.NearbyAddressResult
import org.elnix.aura.i18n.R
import org.elnix.aura.ktx.randomColor
import org.elnix.aura.ktx.showToast
import org.elnix.aura.ktx.toColor
import org.elnix.aura.ktx.toHexWithAlpha
import org.elnix.aura.models.IdentitiesViewModel
import org.elnix.aura.settings.stores.map.OnboardingSettingsStore
import org.elnix.aura.ui.base.activityViewModel
import org.elnix.aura.ui.base.compositionlocals.LocalNavigator
import org.elnix.aura.ui.components.burger.MoreOptions
import org.elnix.aura.ui.components.identity.address.RandomAddressSection
import org.elnix.aura.ui.components.identity.common.IdentityTextField
import org.elnix.aura.ui.components.identity.date.BirthdateField
import org.elnix.aura.ui.components.identity.email.EmailField
import org.elnix.aura.ui.components.identity.icon.IdentityIconSection
import org.elnix.aura.ui.components.identity.icon.identityIconInitials
import org.elnix.aura.ui.components.identity.icon.importCustomIcon
import org.elnix.aura.ui.components.identity.note.NotesField
import org.elnix.aura.ui.components.identity.phone.PhoneField
import org.elnix.aura.ui.dialogs.ColorPickerDialog
import org.elnix.aura.ui.dialogs.ShapePickerSheet
import org.elnix.aura.ui.dialogs.ShapePreview
import org.elnix.aura.ui.helpers.settings.BaseSettingsTitle
import org.elnix.aura.ui.helpers.settings.SettingsScaffold

@SuppressLint("LocalContextGetResourceValueCall")
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun IdentityEditorScreen(
    identityId: Long?,
    isCreatingNew: Boolean,
    initialValues: IdentityValues,
    identitiesViewModel: IdentitiesViewModel = activityViewModel(),
) {
    val ctx = LocalContext.current
    val navigator = LocalNavigator.current
    val scope = rememberCoroutineScope()
    val randomIdentityProvider = identitiesViewModel.randomIdentityProvider

    val gender by OnboardingSettingsStore.gender.asState()
    val ageRange by OnboardingSettingsStore.ageRange.asState()
    val country by OnboardingSettingsStore.country.asState()
    val generatorPreferences = remember(gender, ageRange, country) {
        GeneratorPreferences(gender = gender, ageRange = ageRange, country = country)
    }

    var editIdentity by retain(identityId) {
        mutableStateOf(
            if (isCreatingNew) {
                with(randomIdentityProvider) { initialValues.randomizeAll(generatorPreferences) }
            } else {
                initialValues
            }
        )
    }

    var currentId by remember(identityId) { mutableStateOf(identityId) }
    var lastSaved by remember(identityId) {
        mutableStateOf<IdentityValues?>(if (isCreatingNew) null else initialValues)
    }
    var dirty by remember(identityId) { mutableStateOf(isCreatingNew) }
    val saveMutex = remember { Mutex() }
    val latestValues by rememberUpdatedState(editIdentity)

    fun applyEdit(newValues: IdentityValues) {
        if (newValues == editIdentity) return
        editIdentity = newValues
        dirty = true
    }

    suspend fun persistIdentity() {
        saveMutex.withLock {
            val values = latestValues
            if (!dirty || values == lastSaved) {
                dirty = false
                return
            }
            val id = currentId
            if (id == null) {
                val newId = identitiesViewModel.createIdentity(values)
                if (newId != null) {
                    currentId = newId
                    lastSaved = values
                }
            } else if (identitiesViewModel.updateIdentity(id, values)) {
                lastSaved = values
            }
            if (latestValues == values) dirty = false
        }
    }

    fun leaveEditor() {
        scope.launch {
            persistIdentity()
            navigator.onBack()
        }
    }

    LaunchedEffect(editIdentity, dirty) {
        if (!dirty) return@LaunchedEffect
        delay(350)
        persistIdentity()
    }

    val editColor = retain(identityId, editIdentity.color) {
        try {
            editIdentity.color?.toColor() ?: return@retain null
        } catch (_: Exception) {
            null
        }
    }
    val editSecondaryColor = retain(identityId, editIdentity.colorSecondary) {
        try {
            editIdentity.colorSecondary?.toColor() ?: return@retain null
        } catch (_: Exception) {
            null
        }
    }

    var isLoadingNearby by remember { mutableStateOf(false) }
    var addressErrorRes by remember { mutableStateOf<Int?>(null) }
    var locationDisabled by remember { mutableStateOf(false) }

    fun hasLocationPermission(): Boolean =
        ContextCompat.checkSelfPermission(ctx, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(ctx, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
    var locationPermissionGranted by remember { mutableStateOf(hasLocationPermission()) }

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        locationPermissionGranted = hasLocationPermission()
    }

    var showPrimaryColorPicker by remember { mutableStateOf(false) }
    var showSecondaryColorPicker by remember { mutableStateOf(false) }
    var showCardShapePicker by remember { mutableStateOf(false) }
    var showDecorShapePicker by remember { mutableStateOf(false) }

    val pickCustomIcon = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            importCustomIcon(ctx, uri)?.let { encoded ->
                applyEdit(editIdentity.copy(icon = encoded))
            }
        }
    }

    @SuppressLint("LocalContextGetResourceValueCall")
    fun fetchNearbyAddress() {
        if (isLoadingNearby) return
        isLoadingNearby = true
        addressErrorRes = null
        locationDisabled = false
        identitiesViewModel.randomNearbyAddress { result ->
            isLoadingNearby = false
            when (result) {
                is NearbyAddressResult.Success -> {
                    val newAddress = (editIdentity.address ?: AddressData()).copy(
                        street = result.address.street,
                        houseNumber = result.address.houseNumber,
                        city = result.address.city,
                        postalCode = result.address.postalCode,
                        state = result.address.state,
                        country = result.address.country,
                        additionalInfo = result.address.additionalInfo
                    )

                    applyEdit(editIdentity.copy(address = newAddress))
                    addressErrorRes = null
                    locationDisabled = false
                    ctx.showToast(ctx.getString(R.string.address_generated))
                }

                NearbyAddressResult.LocationUnavailable -> {
                    addressErrorRes = R.string.location_unavailable
                }

                NearbyAddressResult.LocationDisabled -> {
                    addressErrorRes = R.string.location_disabled
                    locationDisabled = true
                }

                NearbyAddressResult.NoAddressFound -> {
                    addressErrorRes = R.string.no_address_found
                }

                NearbyAddressResult.ServiceUnreachable -> {
                    addressErrorRes = R.string.address_service_unreachable
                }
            }
        }
    }

    fun onRandomAddressClicked() {
        if (!hasLocationPermission()) {
            locationPermissionGranted = false
            addressErrorRes = R.string.location_permission_required
            return
        }
        locationPermissionGranted = true
        fetchNearbyAddress()
    }

    val requestLocationPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { grants ->
        if (grants.values.any { it }) {
            locationPermissionGranted = true
            addressErrorRes = null
            fetchNearbyAddress()
        } else {
            locationPermissionGranted = false
            addressErrorRes = R.string.location_permission_required
        }
    }

    fun randomizeAll() {
        with(randomIdentityProvider) {
            applyEdit(editIdentity.randomizeAll(generatorPreferences))
        }
    }

    val screenTitle = stringResource(if (isCreatingNew) R.string.create_new_identity else R.string.edit_identity)
    val focusLossModifier = Modifier.onFocusChanged { focusState ->
        if (!focusState.hasFocus && dirty) {
            scope.launch { persistIdentity() }
        }
    }

    SettingsScaffold(
        title = stringResource(R.string.save),
        helpText = null,
        onReset = null,
        resetText = null,
        modifier = focusLossModifier,
        onBack = { leaveEditor() },
        specialSettingsTitle = {
            BaseSettingsTitle(
                title = stringResource(R.string.save),
                onBack = { leaveEditor() },
                moreOptions = { dismiss ->
                    listOf(
                        MoreOptions(
                            text = { stringResource(R.string.randomize_all) },
                            onClick = {
                                randomizeAll()
                                dismiss()
                            },
                            icon = R.drawable.shuffle,
                        )
                    )
                }
            ) {}
        }
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            EditorHero(title = screenTitle, dirty = dirty)

            val focusRequester = remember { FocusRequester() }

            LaunchedEffect(Unit) {
                if (isCreatingNew) {
                    focusRequester.requestFocus()
                }
            }

            OutlinedTextField(
                value = editIdentity.label.orEmpty(),
                onValueChange = { applyEdit(editIdentity.copy(label = it)) },
                label = {
                    Text(stringResource(R.string.identity_label))
                },
                placeholder = {
                    Text(stringResource(R.string.what_is_this_identity_for))
                },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences
                ),
                singleLine = true,
                shape = MaterialTheme.shapes.extraLarge,
                colors = AppObjectsColors.outlinedTextFieldColors(
                    backgroundColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    onBackgroundColor = MaterialTheme.colorScheme.onSurface,
                    removeBorder = true
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 2.dp)
                    .focusRequester(focusRequester)
            )

            DragonSettingsGroup(R.string.basic_infos) basicGroup@{
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    this@basicGroup.IdentityTextField(
                        value = editIdentity.name.orEmpty(),
                        onValueChange = { applyEdit(editIdentity.copy(name = it)) },
                        onShuffle = {
                            applyEdit(editIdentity.copy(name = randomIdentityProvider.randomName(generatorPreferences)))
                        },
                        label = stringResource(R.string.identity_name),
                        modifier = Modifier.weight(1f),
                        horizontalPadding = 0.dp,
                    )

                    this@basicGroup.IdentityTextField(
                        value = editIdentity.surname.orEmpty(),
                        onValueChange = { applyEdit(editIdentity.copy(surname = it)) },
                        onShuffle = {
                            applyEdit(editIdentity.copy(surname = randomIdentityProvider.randomSurname(generatorPreferences)))
                        },
                        label = stringResource(R.string.identity_surname),
                        modifier = Modifier.weight(1f),
                        horizontalPadding = 0.dp,
                    )
                }

                EmailField(
                    value = editIdentity.email.orEmpty(),
                    onValueChange = { applyEdit(editIdentity.copy(email = it)) },
                    onShuffle = {
                        applyEdit(editIdentity.copy(email = randomIdentityProvider.randomEmail(generatorPreferences)))
                    }
                )

                PhoneField(
                    value = editIdentity.phone.orEmpty(),
                    onValueChange = { applyEdit(editIdentity.copy(phone = it)) },
                    onShuffle = {
                        applyEdit(editIdentity.copy(phone = randomIdentityProvider.randomPhone(generatorPreferences)))
                    },
                )
            }

            DragonSettingsGroup(R.string.identity_birthdate) {
                BirthdateField(
                    value = editIdentity.birthdate.orEmpty(),
                    onValueChange = { applyEdit(editIdentity.copy(birthdate = it)) },
                    onShuffle = {
                        applyEdit(editIdentity.copy(birthdate = randomIdentityProvider.randomBirthdate(generatorPreferences)))
                    },
                )
            }

            IdentityIconSection(
                selectedIcon = editIdentity.icon,
                initials = identityIconInitials(
                    editIdentity.name,
                    editIdentity.surname,
                    editIdentity.label,
                ),
                onSelect = { applyEdit(editIdentity.copy(icon = it)) },
                onImport = { pickCustomIcon.launch("image/*") },
            )

            NotesField(
                value = editIdentity.customNoteDetail.orEmpty(),
                onValueChange = { applyEdit(editIdentity.copy(customNoteDetail = it)) }
            )

            DragonSettingsGroup(R.string.identity_address) addressGroup@{
                val address by rememberUpdatedState(editIdentity.address)

                fun editAddress(new: (old: AddressData) -> AddressData) {
                    val newAddress = new(editIdentity.address ?: AddressData())
                    applyEdit(editIdentity.copy(address = newAddress))
                }

                RandomAddressSection(
                    onGenerate = ::onRandomAddressClicked,
                    isLoading = isLoadingNearby,
                    permissionGranted = locationPermissionGranted,
                    message = addressErrorRes?.takeIf { locationPermissionGranted }?.let { stringResource(it) },
                    canOpenLocationSettings = locationDisabled,
                    onRequestPermission = {
                        requestLocationPermission.launch(
                            arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION,
                            )
                        )
                    },
                    onOpenLocationSettings = {
                        runCatching {
                            ctx.startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
                        }
                    },
                )

                IdentityTextField(
                    value = address?.street.orEmpty(),
                    onValueChange = { editAddress { old -> old.copy(street = it) } },
                    onShuffle = { editAddress { old -> old.copy(street = randomIdentityProvider.randomStreet()) } },
                    label = stringResource(R.string.identity_address_street),
                )

                IdentityTextField(
                    value = address?.houseNumber.orEmpty(),
                    onValueChange = { editAddress { old -> old.copy(houseNumber = it) } },
                    onShuffle = { editAddress { old -> old.copy(houseNumber = randomIdentityProvider.randomHouseNumber()) } },
                    label = stringResource(R.string.identity_address_house_number),
                    keyboardType = KeyboardType.Number,
                )

                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    this@addressGroup.IdentityTextField(
                        value = address?.postalCode.orEmpty(),
                        onValueChange = { editAddress { old -> old.copy(postalCode = it) } },
                        onShuffle = { editAddress { old -> old.copy(postalCode = randomIdentityProvider.randomPostalCode()) } },
                        label = stringResource(R.string.identity_address_postal_code),
                        modifier = Modifier.weight(1f),
                        horizontalPadding = 0.dp,
                    )

                    this@addressGroup.IdentityTextField(
                        value = address?.city.orEmpty(),
                        onValueChange = { editAddress { old -> old.copy(city = it) } },
                        onShuffle = { editAddress { old -> old.copy(city = randomIdentityProvider.randomCity()) } },
                        label = stringResource(R.string.identity_address_city),
                        modifier = Modifier.weight(1f),
                        horizontalPadding = 0.dp,
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    this@addressGroup.IdentityTextField(
                        value = address?.state.orEmpty(),
                        onValueChange = { editAddress { old -> old.copy(state = it) } },
                        onShuffle = { editAddress { old -> old.copy(state = randomIdentityProvider.randomState()) } },
                        label = stringResource(R.string.identity_address_state),
                        modifier = Modifier.weight(1f),
                        horizontalPadding = 0.dp,
                    )

                    this@addressGroup.IdentityTextField(
                        value = address?.country.orEmpty(),
                        onValueChange = { editAddress { old -> old.copy(country = it) } },
                        onShuffle = { editAddress { old -> old.copy(country = generatorPreferences.country.displayName) } },
                        label = stringResource(R.string.identity_address_country),
                        modifier = Modifier.weight(1f),
                        horizontalPadding = 0.dp,
                    )
                }

                IdentityTextField(
                    value = address?.additionalInfo.orEmpty(),
                    onValueChange = { editAddress { old -> old.copy(additionalInfo = it) } },
                    onShuffle = null,
                    label = stringResource(R.string.identity_address_additional_info),
                )
            }

            DragonSettingsGroup(R.string.appearance) {
                val cardShape = IdentityCardShape.cardShape(editIdentity.cardShape)
                val decorShape = IdentityCardShape.decorShape(editIdentity.decorShape, identityId ?: 0L)

                AppearanceColorRow(
                    title = stringResource(R.string.identity_primary_color),
                    color = editColor,
                    onPick = { showPrimaryColorPicker = true },
                    onReset = { applyEdit(editIdentity.copy(color = null)) },
                    onRandom = { applyEdit(editIdentity.copy(color = randomColor().toHexWithAlpha)) },
                )

                AppearanceColorRow(
                    title = stringResource(R.string.identity_secondary_color),
                    color = editSecondaryColor,
                    onPick = { showSecondaryColorPicker = true },
                    onReset = { applyEdit(editIdentity.copy(colorSecondary = null)) },
                    onRandom = { applyEdit(editIdentity.copy(colorSecondary = randomColor().toHexWithAlpha)) },
                )

                AppearanceShapeRow(
                    title = stringResource(R.string.identity_card_shape),
                    shape = cardShape,
                    resetEnabled = editIdentity.cardShape != null,
                    onClick = { showCardShapePicker = true },
                    onReset = { applyEdit(editIdentity.copy(cardShape = null)) },
                )

                AppearanceShapeRow(
                    title = stringResource(R.string.identity_decor_shape),
                    shape = decorShape,
                    resetEnabled = editIdentity.decorShape != null,
                    onClick = { showDecorShapePicker = true },
                    onReset = { applyEdit(editIdentity.copy(decorShape = null)) },
                )
            }
        }
    }

    if (showPrimaryColorPicker) {
        ColorPickerDialog(
            initialColor = editColor,
            onDismissRequest = { showPrimaryColorPicker = false }
        ) {
            applyEdit(editIdentity.copy(color = it.toHexWithAlpha))
        }
    }

    if (showSecondaryColorPicker) {
        ColorPickerDialog(
            initialColor = editSecondaryColor,
            onDismissRequest = { showSecondaryColorPicker = false }
        ) {
            applyEdit(editIdentity.copy(colorSecondary = it.toHexWithAlpha))
        }
    }

    if (showCardShapePicker) {
        ShapePickerSheet(
            selected = IdentityCardShape.cardShape(editIdentity.cardShape),
            shapes = IdentityCardShape.entries,
            onDismissRequest = { showCardShapePicker = false },
            onPicked = { applyEdit(editIdentity.copy(cardShape = it.name)) },
        )
    }

    if (showDecorShapePicker) {
        ShapePickerSheet(
            selected = IdentityCardShape.decorShape(editIdentity.decorShape, identityId ?: 0L),
            shapes = IdentityCardShape.decorShapes,
            onDismissRequest = { showDecorShapePicker = false },
            onPicked = { applyEdit(editIdentity.copy(decorShape = it.name)) },
        )
    }
}

@Composable
private fun DragonGroupScope.AppearanceColorRow(
    title: String,
    color: Color?,
    onPick: () -> Unit,
    onReset: () -> Unit,
    onRandom: () -> Unit,
) {
    Row(
        modifier = Modifier
            .dragonSettingGroup()
            .clickable(onClick = onPick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        BoxedIcon(R.drawable.colorize_filled)
        TextWithDescription(
            text = title,
            description = color?.toHexWithAlpha,
            modifier = Modifier.weight(1f),
        )
        ResetIcon(onReset = onReset)
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .conditional(color != null, fallback = {
                    background(
                        Brush.sweepGradient(
                            listOf(
                                Color.Black,
                                Color.Red,
                                Color.White,
                                Color.Green,
                                Color(0xFF930093),
                                Color.Blue,
                                Color.Black
                            )
                        ),
                        CircleShape
                    )
                }) {
                    background(color!!, CircleShape)
                }
                .border(2.dp, Color.White, CircleShape)
                .clickable(onClick = onRandom)
        )
    }
}

@Composable
private fun DragonGroupScope.AppearanceShapeRow(
    title: String,
    shape: IdentityCardShape,
    resetEnabled: Boolean,
    onClick: () -> Unit,
    onReset: () -> Unit,
) {
    Row(
        modifier = Modifier
            .dragonSettingGroup()
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        BoxedIcon(R.drawable.shapes)
        TextWithDescription(
            text = title,
            description = null,
            modifier = Modifier.weight(1f),
        )
        ResetIcon(enabled = resetEnabled, onReset = onReset)
        ShapePreview(shape = shape, size = 40.dp)
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun EditorHero(
    title: String,
    dirty: Boolean,
) {
    val colorScheme = MaterialTheme.colorScheme
    val motion = rememberInfiniteTransition(label = "editorHeroMotion")
    val rotation by motion.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(22000, easing = LinearEasing)),
        label = "editorHeroRotation"
    )
    val pulse by motion.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "editorHeroPulse"
    )
    val drift by motion.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(3200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "editorHeroDrift"
    )

    val heroShape = MaterialTheme.shapes.extraLarge
    val blobShape = MaterialTheme.shapes.large
    val badgeShape = MaterialTheme.shapes.large

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(heroShape)
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        colorScheme.primaryContainer,
                        colorScheme.tertiaryContainer,
                        colorScheme.secondaryContainer
                    )
                )
            )
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 32.dp, y = (-28).dp)
                .size(130.dp)
                .graphicsLayer {
                    rotationZ = rotation
                    scaleX = pulse
                    scaleY = pulse
                    translationY = drift
                }
                .background(colorScheme.primary.copy(alpha = 0.24f), blobShape)
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-26).dp, y = 26.dp)
                .size(100.dp)
                .graphicsLayer {
                    rotationZ = -rotation * 0.8f
                    scaleX = pulse
                    scaleY = pulse
                }
                .background(colorScheme.tertiary.copy(alpha = 0.24f), blobShape)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(54.dp)
                        .graphicsLayer {
                            rotationZ = drift * 0.3f
                            scaleX = pulse
                            scaleY = pulse
                        }
                        .background(colorScheme.primary, badgeShape)
                ) {
                    Icon(
                        painter = painterResource(if (dirty) R.drawable.save else R.drawable.check_circle),
                        contentDescription = null,
                        tint = colorScheme.onPrimary,
                        modifier = Modifier.size(26.dp)
                    )
                }

                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMediumEmphasized,
                    color = colorScheme.onSurface
                )
            }
        }
    }
}
