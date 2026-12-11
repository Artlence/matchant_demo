import SwiftUI

@main
struct MatchantApp: App {
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}

struct ContentView: View {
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
