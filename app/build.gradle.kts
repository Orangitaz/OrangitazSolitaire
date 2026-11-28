plugins {
    id("com.android.application")
}

android {
    namespace = "com.orangitaz.solitaire"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.orangitaz.solitaire"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
