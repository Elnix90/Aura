package aura.buildlogic

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project

@Suppress("unused")
class AuraAndroidLibraryPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.android.library")
            pluginManager.apply("com.autonomousapps.dependency-analysis")

            configureKotlinAndroid()
            forceKotlinMetadataResolution()

            extensions.configure(LibraryExtension::class.java) {
                compileSdk {
                    version = release(COMPILE_SDK) {
                        minorApiLevel = COMPILE_SDK_MINOR
                    }
                }

                lint {
                    checkReleaseBuilds = false
                    abortOnError = false
                }

                defaultConfig {
                    minSdk = MIN_SDK
                    consumerProguardFiles("consumer-rules.pro")
                }

                buildTypes {
                    getByName("release") {
                        isMinifyEnabled = false
                    }
                    getByName("debug") {
                        isMinifyEnabled = false
                    }
                    create("beta") {
                        isMinifyEnabled = false
                    }
                }

                compileOptions {
                    sourceCompatibility = JAVA_VERSION
                    targetCompatibility = JAVA_VERSION
                }
            }
        }
    }
}
