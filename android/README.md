# Matchant Android 展示 App

支援 Android 7.0 以上。開啟 App 後會顯示「App 已成功開啟」。

使用 JDK 17 以上及 Android SDK 36，設定 `ANDROID_HOME` 後執行 `gradlew.bat assembleDebug`。APK 位於 `app/build/outputs/apk/debug/app-debug.apk`，使用 Gradle debug 簽章供直接下載展示。

## Attrace SDK

本專案使用 app/libs 內的 Attrace AAR 1.0.2。於使用者的 Gradle 設定檔加入 attraceMerchantKey 屬性後重新建置，即可啟用歸因。測試商戶須對應 SDK 的環境，連結須使用 com.attrace.demo 作為 Android applicationId。商戶代碼會編入 APK，請選用可分發的測試商戶代碼。
