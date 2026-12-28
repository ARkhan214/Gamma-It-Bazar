import SwiftUI
import WebKit

/// Native iOS WKWebView Container for Gamma IT Bazar
///
/// Handles web navigation, JavaScript execution, DOM storage, and back/forward navigation gestures.
struct IOSWebViewContainer: UIViewRepresentable {
    let urlString: String

    func makeUIView(context: Context) -> WKWebView {
        let preferences = WKWebpagePreferences()
        preferences.allowsContentJavaScript = true

        let configuration = WKWebViewConfiguration()
        configuration.defaultWebpagePreferences = preferences

        let webView = WKWebView(frame: .zero, configuration: configuration)
        webView.allowsBackForwardNavigationGestures = true

        if let url = URL(string: urlString) {
            let request = URLRequest(url: url)
            webView.load(request)
        }

        return webView
    }

    func updateUIView(_ uiView: WKWebView, context: Context) {
        // Keeps current state intact
    }
}

struct IOSWebViewContainer_Previews: PreviewProvider {
    static var previews: some View {
        IOSWebViewContainer(urlString: "https://gammaitbazar.com/")
    }
}
