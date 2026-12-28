import SwiftUI

/// Gamma IT Bazar iOS Offline Screen View
///
/// Implements exact branding and visual identity matching Android no_internet_layout.xml:
/// - Background color: #F8F9FA
/// - Decorative top and bottom circles (opacity 0.06)
/// - Center 200pt x 200pt circular card with shadow
/// - Title: "No Internet Connection" (#EB2627)
/// - Subtitle: "Please check your Wi-Fi or mobile data and try again"
/// - Outlined Retry button (#4F46E5)
/// - Filled Turn On Wi-Fi button (opens iOS Settings app)
/// - Loading overlay (2500ms experience during retry action)
struct IosOfflineView: View {
    var isLoadingOverlayVisible: Bool = false
    var onRetryClicked: () -> Void
    var onOpenSettingsClicked: () -> Void

    var body: some View {
        ZStack {
            Color(red: 248/255, green: 249/255, blue: 250/255)
                .edgesIgnoringSafeArea(.all)

            // Decorative Top Circle
            Circle()
                .fill(Color(red: 79/255, green: 70/255, blue: 229/255))
                .frame(width: 300, height: 300)
                .opacity(0.06)
                .offset(x: 100, y: -250)

            // Decorative Bottom Circle
            Circle()
                .fill(Color(red: 79/255, green: 70/255, blue: 229/255))
                .frame(width: 250, height: 250)
                .opacity(0.06)
                .offset(x: -120, y: 300)

            // Main Content
            VStack(spacing: 0) {
                Spacer()

                // 200pt x 200pt Circular White Card with Shadow
                ZStack {
                    Circle()
                        .fill(Color.white)
                        .frame(width: 200, height: 200)
                        .shadow(color: Color.black.opacity(0.12), radius: 12, x: 0, y: 6)

                    Image(systemName: "wifi.slash")
                        .font(.system(size: 72, weight: .semibold))
                        .foregroundColor(Color(red: 235/255, green: 38/255, blue: 39/255))
                }

                // Title
                Text("No Internet Connection")
                    .font(.system(size: 22, weight: .bold))
                    .foregroundColor(Color(red: 235/255, green: 38/255, blue: 39/255))
                    .padding(.top, 32)

                // Subtitle
                Text("Please check your Wi-Fi or mobile data and try again")
                    .font(.system(size: 14))
                    .foregroundColor(Color(red: 235/255, green: 38/255, blue: 39/255).opacity(0.4))
                    .multilineTextAlignment(.center)
                    .lineSpacing(4)
                    .frame(width: 280)
                    .padding(.top, 12)

                // Buttons Row
                HStack(spacing: 12) {
                    // Retry Button
                    Button(action: onRetryClicked) {
                        Text("↺  Retry")
                            .font(.system(size: 15, weight: .bold))
                            .foregroundColor(Color(red: 79/255, green: 70/255, blue: 229/255))
                            .frame(minWidth: 120, minHeight: 48)
                            .overlay(
                                RoundedRectangle(cornerRadius: 24)
                                    .stroke(Color(red: 79/255, green: 70/255, blue: 229/255), lineWidth: 2)
                            )
                    }

                    // Turn On Wi-Fi Button
                    Button(action: onOpenSettingsClicked) {
                        Text("Turn On Wi-Fi")
                            .font(.system(size: 15, weight: .bold))
                            .foregroundColor(.white)
                            .frame(minWidth: 120, minHeight: 48)
                            .background(Color(red: 235/255, green: 38/255, blue: 39/255).opacity(0.4))
                            .cornerRadius(24)
                    }
                }
                .padding(.top, 40)

                Spacer()
            }
            .padding(.horizontal, 24)

            // Loading Overlay for Retry Action
            if isLoadingOverlayVisible {
                ZStack {
                    Color(red: 248/255, green: 249/255, blue: 250/255)
                        .edgesIgnoringSafeArea(.all)

                    VStack(spacing: 12) {
                        ProgressView()
                            .progressViewStyle(CircularProgressViewStyle(tint: Color(red: 229/255, green: 62/255, blue: 62/255)))
                            .scaleEffect(1.5)

                        Text("Checking connection...")
                            .font(.system(size: 14, weight: .medium))
                            .foregroundColor(Color(red: 235/255, green: 38/255, blue: 39/255).opacity(0.4))
                    }
                }
            }
        }
    }
}

struct IosOfflineView_Previews: PreviewProvider {
    static var previews: some View {
        Group {
            IosOfflineView(
                isLoadingOverlayVisible: false,
                onRetryClicked: {},
                onOpenSettingsClicked: {}
            )
            .previewDisplayName("Offline State")

            IosOfflineView(
                isLoadingOverlayVisible: true,
                onRetryClicked: {},
                onOpenSettingsClicked: {}
            )
            .previewDisplayName("Retrying Loading State")
        }
    }
}
