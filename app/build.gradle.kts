plugins { id("com.android.application") }
android {
    namespace = "com.blokustasi.oyun"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.blokustasi.oyun"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            // Kendi cihazına kurmak için hata ayıklama anahtarıyla imzalanır
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
}
