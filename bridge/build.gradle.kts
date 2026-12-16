plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.renault19.smartbridge"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.renault19.smartbridge"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1"
    }
}
