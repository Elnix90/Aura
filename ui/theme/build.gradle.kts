import org.jetbrains.kotlin.gradle.dsl.ExplicitApiMode

plugins {
    alias(libs.plugins.aura.library)
    alias(libs.plugins.aura.compose)
}

kotlin {
    explicitApi = ExplicitApiMode.Disabled
}

android {
    namespace = "org.elnix.aura.ui.theme"
}

dependencies {
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui.unit)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.hilt.lifecycle.viewmodel.compose)
    implementation(libs.settings.core)
    implementation(libs.settings.runtime)

    runtimeOnly(libs.androidx.lifecycle.process)

    api(libs.androidx.compose.ui.text)
    api(libs.androidx.compose.runtime)
    api(libs.androidx.compose.ui.graphics)

    implementation(project(":ui:base"))

    api(project(":core:base"))
    implementation(project(":core:i18n"))
    api(project(":core:enumsui"))
    implementation(project(":core:settings"))
}
