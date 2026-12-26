import SwiftUI
import SharedLogic

/// ViewModel Wrapper for SwiftUI observing Shared Kotlin HomeViewModel
final class ObservableHomeViewModel: ObservableObject {
    let viewModel: HomeViewModel
    @Published var appState: AppState = AppState.Splash()

    init() {
        let networkObserver = NetworkObserver(context: nil)
        let internetChecker = InternetChecker()
        let repository = ConnectivityRepository(networkObserver: networkObserver, internetChecker: internetChecker)
        self.viewModel = HomeViewModel(repository: repository)

        // Subscribe to state updates from Kotlin Shared HomeViewModel
        self.viewModel.observeState { [weak self] newState in
            DispatchQueue.main.async {
                self?.appState = newState
            }
        }
    }

    func onRetryClicked() {
        viewModel.onRetryClicked()
    }

    func refreshConnectionState() {
        viewModel.refreshConnectionState()
    }
}

struct ContentView: View {
    @StateObject private var observableViewModel = ObservableHomeViewModel()

    var body: some View {
        ZStack {
            switch observableViewModel.appState {
            case is AppState.Splash:
                IosSplashView()

            case is AppState.InternetAvailable:
                IOSWebViewContainer(urlString: "https://gammaitbazar.com/")
                    .edgesIgnoringSafeArea(.bottom)

            case is AppState.InternetUnavailable:
                IosOfflineView(
                    isLoadingOverlayVisible: false,
                    onRetryClicked: {
                        observableViewModel.onRetryClicked()
                    },
                    onOpenSettingsClicked: {
                        openIosSettings()
                    }
                )

            case is AppState.CheckingConnection, is AppState.Retrying:
                IosOfflineView(
                    isLoadingOverlayVisible: true,
                    onRetryClicked: {
                        observableViewModel.onRetryClicked()
                    },
                    onOpenSettingsClicked: {
                        openIosSettings()
                    }
                )

            default:
                IosSplashView()
            }
        }
        .onAppear {
            observableViewModel.refreshConnectionState()
        }
    }

    /// Opens native iOS Application Settings page
    private func openIosSettings() {
        if let settingsUrl = URL(string: UIApplication.openSettingsURLString) {
            if UIApplication.shared.canOpenURL(settingsUrl) {
                UIApplication.shared.open(settingsUrl)
            }
        }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
