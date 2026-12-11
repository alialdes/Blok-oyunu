# Blok Ustası (Android, reklamsız)

8x8 blok bulmaca oyunu. Tamamen Türkçe, reklamsız, internet izni yok, çevrimdışı çalışır.

## APK nasıl yapılır

**Yol 1 – Android Studio (bilgisayarda):**
1. Android Studio'yu kur, bu klasörü "Open" ile aç.
2. Gradle eşitlemesi bitince: Build > Build App Bundle(s) / APK(s) > Build APK(s).
3. APK: `app/build/outputs/apk/debug/app-debug.apk`. Telefona at, "bilinmeyen kaynaklardan yükleme"ye izin verip kur.

**En son APK:** https://github.com/alialdes/Blok-oyunu/releases/latest/download/BlokUstasi.apk

**Yol 2 – GitHub (bilgisayarsız da olur):**
1. Bu klasörü yeni bir GitHub deposuna yükle.
2. Actions sekmesinde "APK derle" kendiliğinden çalışır (birkaç dakika).
3. Bitince çalışmanın sayfasından `BlokUstasi-apk` dosyasını indir, içindeki APK'yı kur.

Oyunun kendisi `app/src/main/assets/index.html` dosyasındadır.
