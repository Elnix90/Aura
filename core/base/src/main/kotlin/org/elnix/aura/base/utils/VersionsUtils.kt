package org.elnix.aura.base.utils

import android.content.Context
import android.os.Build

public object VersionsUtils {
    private var _versionCode: Int? = null

    /**
     * @return the current app version code (e.g. `46`)
     */
    public fun Context.getVersionCode(): Int =
        _versionCode ?: run {
            _versionCode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                packageManager.getPackageInfo(packageName, 0).longVersionCode.toInt()
            } else {
                @Suppress("DEPRECATION")
                packageManager.getPackageInfo(packageName, 0).versionCode
            }
            _versionCode!!
        }

    private var _versionName: String? = null

    /**
     * @return the current app version name (e.g. `2.7.0-Glowel`)
     */
    public fun Context.getVersionName(): String =
        _versionName ?: run {
            _versionName = packageManager.getPackageInfo(packageName, 0).versionName ?: "unknown"
            _versionName!!
        }

    private var _versionNumber: String? = null

    /**
     * @return the current app version number (e.g. `4.1.1`)
     */
    public fun Context.getVersionNumber(): String =
        _versionNumber ?: run {
            _versionNumber = getVersionName().substringBefore(' ')
            _versionNumber!!
        }

    private var _codeName: String? = null

    /**
     * @return the current app code name (e.g. `Labyrinth`)
     */
    public fun Context.getCodeName(): String =
        _codeName ?: run {
            val fullVersion = getVersionName()
            _codeName = if ('(' in fullVersion && ')' in fullVersion) {
                fullVersion.substringAfter('(').substringBefore(')')
            } else {
                "Aura"
            }
            _codeName!!
        }

    private var _buildType: BuildType? = null

    public fun Context.getBuildType(): BuildType =
        _buildType ?: run {
            val fullVersion = getVersionName()
            val suffix = if ('-' in fullVersion) fullVersion.substringAfterLast('-') else "release"
            _buildType = BuildType.entries.firstOrNull { it.name == suffix } ?: BuildType.release
            _buildType!!
        }

    /**
     * @return the current app version name and code formatted (e.g. `2.7.0-Glowel (46)`)
     */
    public fun Context.getVersionNameAndCode(): String =
        "${getVersionName()} (${getVersionCode()})"

    /**
     * Checks if the current build is a `beta` version flavor
     *
     * @return [Boolean] whether the build is a `beta` or not
     */
    public fun Context.isBetaVersion(): Boolean =
        getVersionName().contains("beta")

    /**
     * Checks if the current build is a `debug` version flavor
     *
     * @return [Boolean] whether the build is a `debug` or not
     */
    public fun Context.isDebugVersion(): Boolean =
        getVersionName().contains("debug")

    @Suppress("EnumEntryName")
    public enum class BuildType {
        release,
        debug,
        beta,
        playstore
    }
}
