import Attrace
import SwiftUI

@main
@MainActor
struct MatchantApp: App {
    @State private var attributionResult: AttributionResult?
    private let isAttraceConfigured: Bool

    init() {
        let merchantKey = (Bundle.main.object(forInfoDictionaryKey: "AttraceMerchantKey") as? String)?.trimmingCharacters(in: .whitespacesAndNewlines) ?? ""
        isAttraceConfigured = !merchantKey.isEmpty
        if isAttraceConfigured {
            AttraceSDK.shared.initialize(merchantKey: merchantKey) { link in
                link.host?.caseInsensitiveCompare("matchant-demo.pages.dev") == .orderedSame
                    && link.path.hasPrefix("/open/")
                    && !link.path.hasPrefix("/open/private/")
            }
        }
    }

    var body: some Scene {
        WindowGroup {
            ContentView(attributionResult: attributionResult, isAttraceConfigured: isAttraceConfigured)
                .onOpenURL { url in
                    if let result = AttraceSDK.handleUri(url), result.trackingCode != nil {
                        attributionResult = result
                    }
                }
                .task {
                    guard isAttraceConfigured, attributionResult == nil else { return }
                    let result = await AttraceSDK.getResult()
                    if !Task.isCancelled, attributionResult == nil, let result, result.trackingCode != nil {
                        attributionResult = result
                    }
                }
        }
    }
}

struct ContentView: View {
    let attributionResult: AttributionResult?
    let isAttraceConfigured: Bool

    var body: some View {
        ZStack {
            Color(red: 0.93, green: 0.96, blue: 0.94)
                .ignoresSafeArea()

            VStack(spacing: 16) {
                Image(systemName: "checkmark.circle.fill")
                    .font(.system(size: 56, weight: .medium))
                    .foregroundStyle(Color(red: 0.09, green: 0.33, blue: 0.25))
                    .accessibilityHidden(true)

                Text("Matchant")
                    .font(.largeTitle.bold())
                    .accessibilityAddTraits(.isHeader)

                Text("App 已成功開啟")
                    .font(.body)

                VStack(spacing: 4) {
                    Text("Tracking code")
                        .font(.headline)
                    if let attributionResult, let trackingCode = attributionResult.trackingCode {
                        Text(trackingCode)
                            .font(.body.monospaced())
                            .textSelection(.enabled)
                        Text(attributionResult.isDeepLink ? "來源：Deep Link" : "來源：Resolve（首次安裝歸因）")
                            .font(.subheadline)
                    } else if isAttraceConfigured {
                        Text("尚未收到歸因結果")
                    } else {
                        Text("尚未設定 Attrace Merchant Key")
                    }
                }
            }
            .multilineTextAlignment(.center)
            .foregroundStyle(Color(red: 0.08, green: 0.18, blue: 0.15))
            .padding(32)
            .frame(maxWidth: 380)
            .background(.white, in: RoundedRectangle(cornerRadius: 28))
            .padding(24)
        }
    }
}
