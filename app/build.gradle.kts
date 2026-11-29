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
        // CI passes these in; defaults are used for local builds.
        versionCode = (findProperty("appVersionCode") as String?)?.toInt() ?: 1
        versionName = (findProperty("appVersion") as String?) ?: "1.0"
    }

    signingConfigs {
        create("release") {
            // Set by the GitHub workflow from repository secrets.
            val ks = System.getenv("KEYSTORE_FILE")
            if (ks != null) {
                storeFile = file(ks)
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS")
                keyPassword = System.getenv("KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Without signing secrets, fall back to the debug key so the APK still installs.
            signingConfig = if (System.getenv("KEYSTORE_FILE") != null)
                signingConfigs.getByName("release")
            else
                signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.11.0")
}
