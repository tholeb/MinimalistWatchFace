plugins {
    id("com.android.application")
}

android {
    namespace = "com.watch9.minimalhybrid"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.watch9.minimalhybrid"
        // Watch Face Format v4 (background photo) requires Wear OS 6 = API 36
        minSdk = 36
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}
