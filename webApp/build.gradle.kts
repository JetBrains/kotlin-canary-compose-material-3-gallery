import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

// CMP-10999 Workaround to save compatibility in e2e tests for 1.13 and 1.14 releases TODO Remove after 1.14.0 stable release
fun hasWebA11yActivationApi(version: String): Boolean {
    val (major, minor, patch) = version.substringBefore('+').substringBefore('-').split('.').map { it.toInt() }
    return major > 1 || (major == 1 && (minor > 13 || (minor == 13 && patch >= 10)))
}

// CMP-10999 Workaround to save compatibility in e2e tests for 1.13 and 1.14 releases TODO Remove after 1.14.0 stable release
val webA11yEager = hasWebA11yActivationApi(libs.plugins.composeMultiplatform.get().version.requiredVersion)

kotlin {
    js {
        browser()
        binaries.executable()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(projects.shared)
            implementation(compose.ui)
        }

        // CMP-10999 Workaround to save compatibility in e2e tests for 1.13 and 1.14 releases TODO Remove after 1.14.0 stable release
        configureEach {
            if (name == "webMain") {
                if (webA11yEager) kotlin.srcDir("src/a11yNew/kotlin") else kotlin.srcDir("src/a11yOld/kotlin")
            }
        }
    }
}
