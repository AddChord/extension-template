import java.util.Properties

// The Kotlin and Compose versions have to be the ones ReChord is built with.
plugins {
    id("com.android.application") version "8.10.1"
    id("org.jetbrains.kotlin.android") version "2.3.20"
    id("org.jetbrains.kotlin.plugin.compose") version "2.3.20"
}

/** Your signing key, kept out of the repository. Without it the release APK is unsigned and ReChord refuses it. */
val signing = Properties().apply {
    file("signing.properties").takeIf(File::exists)?.inputStream()?.use(::load)
}

android {
    // The package name is the extension's identity: keep it from version to version.
    namespace = "com.example.myextension"
    compileSdk = 36
    defaultConfig {
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
    if (!signing.isEmpty) {
        signingConfigs.create("release") {
            storeFile = file(signing.getProperty("storeFile"))
            storePassword = signing.getProperty("storePassword")
            keyAlias = signing.getProperty("keyAlias")
            keyPassword = signing.getProperty("keyPassword")
        }
        buildTypes.getByName("release").signingConfig = signingConfigs.getByName("release")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin.compilerOptions.jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)

// compileOnly throughout: all of this is in ReChord, and a copy in here would be ignored.
dependencies {
    compileOnly(files("libs/rechord-extension-sdk.jar"))
    compileOnly("org.jetbrains.kotlin:kotlin-stdlib:2.4.21")
    compileOnly("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
    compileOnly("androidx.compose.foundation:foundation:1.10.5")
    compileOnly("androidx.compose.material3:material3:1.3.2")
    compileOnly("androidx.media3:media3-common:1.11.0")
}
