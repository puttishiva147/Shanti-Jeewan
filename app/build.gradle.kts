plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.ezflexz.shantijeevan"
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    compileSdk = 35
    defaultConfig {
        applicationId = "com.ezflexz.shantijeevan"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
}
dependencies {
    implementation("com.google.android.gms:play-services-location:21.3.0")
    implementation("androidx.work:work-runtime-ktx:2.10.0")
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-ktx:1.10.0")
}

// Optional stable CI debug signing. Keep a unique signing key for this app.
val persistentDebugStoreFile = System.getenv("ANDROID_KEYSTORE_PATH")
val persistentDebugStorePassword = System.getenv("ANDROID_KEYSTORE_PASSWORD")
val persistentDebugKeyAlias = System.getenv("ANDROID_KEY_ALIAS")
val persistentDebugKeyPassword = System.getenv("ANDROID_KEY_PASSWORD")
val hasPersistentDebugSigning = !persistentDebugStoreFile.isNullOrBlank() && !persistentDebugStorePassword.isNullOrBlank() && !persistentDebugKeyAlias.isNullOrBlank() && !persistentDebugKeyPassword.isNullOrBlank() && file(persistentDebugStoreFile!!).isFile
android {
    if (hasPersistentDebugSigning) {
        signingConfigs.create("persistentDebug") {
            storeFile = file(persistentDebugStoreFile!!)
            storePassword = persistentDebugStorePassword
            keyAlias = persistentDebugKeyAlias
            keyPassword = persistentDebugKeyPassword
        }
        buildTypes.getByName("debug").signingConfig = signingConfigs.getByName("persistentDebug")
    }
}
