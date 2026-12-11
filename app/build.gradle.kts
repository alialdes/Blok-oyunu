plugins { id("com.android.application") }

val vCode = (project.findProperty("vCode") as String?)?.toIntOrNull() ?: 1
// İmza anahtarı depoda DEĞİL; GitHub "Secrets" içinden gelir (KEYSTORE_B64, KEYSTORE_PASS).
val ksFile = file("imza.jks")
val ksPass = System.getenv("KEYSTORE_PASS")

android {
    namespace = "com.blokustasi.oyun"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.blokustasi.oyun"
        minSdk = 21
        targetSdk = 35
        versionCode = vCode
        versionName = "1.$vCode"
    }
    signingConfigs {
        if (ksFile.exists() && !ksPass.isNullOrEmpty()) create("sabit") {
            storeFile = ksFile; storePassword = ksPass
            keyAlias = "blokustasi"; keyPassword = ksPass
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.findByName("sabit") ?: signingConfigs.getByName("debug")
        }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
}
