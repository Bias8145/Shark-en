import java.io.FileInputStream
import java.util.Properties

val keystorePropsFile = rootProject.file("keystore.properties")
val keystoreProps = Properties().apply {
    if (keystorePropsFile.exists()) FileInputStream(keystorePropsFile).use { load(it) }
}

// CI supplies the release key through the environment so the keystore never
// enters the repository. SELACH_* is read first, SHARK_* kept as fallback.
fun selachEnv(name: String): String? =
    System.getenv("SELACH_$name")?.takeIf { it.isNotBlank() }
        ?: System.getenv("SHARK_$name")?.takeIf { it.isNotBlank() }

val envKeystore = selachEnv("KEYSTORE")

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.mikepenz.aboutlibraries.plugin")
}

android {
    namespace = "com.selach.kty"
    compileSdk {
        version = release(37) {
            minorApiLevel = 0
        }
    }
    buildToolsVersion = "37.0.0"
    defaultConfig {
        applicationId = "com.selach.kty"
        minSdk = 33
        targetSdk = 37
        // CI stamps the release tag so the in-app updater can compare versions.
        versionCode = selachEnv("VERSION_CODE")?.toIntOrNull() ?: 20604
        versionName = selachEnv("VERSION_NAME") ?: "2.6.4"
        buildConfigField(
            "boolean",
            "ALLOW_EXPERIMENTAL_PROFILES",
            selachEnv("ALLOW_EXPERIMENTAL") ?: "false",
        )
        ndk {
            abiFilters.add("arm64-v8a")
        }
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    signingConfigs {
        create("release") {
            if (keystorePropsFile.exists()) {
                storeFile = rootProject.file(keystoreProps["storeFile"] as String)
                storePassword = keystoreProps["storePassword"] as String
                keyAlias = keystoreProps["keyAlias"] as String
                keyPassword = keystoreProps["keyPassword"] as String
            } else if (envKeystore != null) {
                storeFile = file(envKeystore)
                storePassword = selachEnv("STORE_PASSWORD")
                keyAlias = selachEnv("KEY_ALIAS") ?: "shark"
                keyPassword = selachEnv("KEY_PASSWORD")
            }
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    packaging {
        jniLibs {
            useLegacyPackaging = true
            keepDebugSymbols.add("**/libk61821.so")
            keepDebugSymbols.add("**/libksud_universal.so")
            keepDebugSymbols.add("**/libk61269.so")
            keepDebugSymbols.add("**/libk61258.so")
            keepDebugSymbols.add("**/libv2502.so")
            keepDebugSymbols.add("**/libv2562.so")
            keepDebugSymbols.add("**/libcph2841.so")
            keepDebugSymbols.add("**/libk61238.so")
            keepDebugSymbols.add("**/libk66118.so")
            keepDebugSymbols.add("**/libsusfs_guard_lkm.so")
            keepDebugSymbols.add("**/libsusfs_guard_lkm_612.so")
            keepDebugSymbols.add("**/libhybridmount.so")
        }
    }
}


aboutLibraries {
    library {
        duplicationMode = com.mikepenz.aboutlibraries.plugin.DuplicateMode.MERGE
        duplicationRule = com.mikepenz.aboutlibraries.plugin.DuplicateRule.SIMPLE
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2026.09.00"))
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.compose.material3:material3:1.5.0")
    implementation("com.airbnb.android:lottie-compose:6.7.1")
    implementation("dev.chrisbanes.haze:haze:1.7.2")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.11.0")
    implementation("io.github.itoseo:coui:0.0.1-alpha7")
    implementation("com.mikepenz:aboutlibraries-core:15.2.0")
    implementation("dev.rikka.shizuku:api:13.1.5")
    implementation("dev.rikka.shizuku:aidl:13.1.5")
    implementation("dev.rikka.shizuku:provider:13.1.5")
    implementation("dev.rikka.hidden:compat:4.4.0")
    compileOnly("dev.rikka.hidden:stub:4.4.0")
    implementation("com.github.roro2239:Stellar-API:1.0.3")
    testImplementation("junit:junit:4.13.2")
    implementation("org.bouncycastle:bcprov-jdk18on:1.80")
    implementation("org.bouncycastle:bcpkix-jdk18on:1.80")
}

// CI runs assembleDebug only (workflow cannot be edited from here);
// hook unit tests into it so they run in CI without a workflow change.
tasks.matching { it.name == "assembleDebug" }.configureEach {
    dependsOn("testDebugUnitTest")
}
