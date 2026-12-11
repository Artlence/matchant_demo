# Matchant iOS 展示 App

SwiftUI App，最低支援 iOS 16，適用於 iPhone 和 iPad。開啟 App 後會顯示「App 已成功開啟」，方便展示從下載頁、TestFlight 到 App 的流程。

## 在 Mac 上執行

用 Xcode 開啟 `Matchant.xcodeproj`，選擇 Matchant scheme 與 iPhone 模擬器，再按 Run。

## 準備 TestFlight

1. 在 Matchant target 的 **Signing & Capabilities** 選擇 Apple Developer Team，將範例 Bundle ID `com.example.matchant.demo` 改為你註冊的識別碼。
2. 在 App Store Connect 建立對應的 App。於 Xcode 選擇 iOS 裝置目的地，使用 **Product → Archive** 並上傳至 App Store Connect。
3. 在 TestFlight 外部測試群組加入版本，依照 App Store Connect 提示送審並建立公開邀請。
4. 把公開邀請網址填入下載網站的 `public/config.json`，將 `ios.type` 設為 `testflight`。
