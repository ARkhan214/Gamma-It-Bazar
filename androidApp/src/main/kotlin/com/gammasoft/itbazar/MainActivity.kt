package com.gammasoft.itbazar

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.gammasoft.gammaitbazar.connectivity.ConnectivityRepository
import com.gammasoft.gammaitbazar.connectivity.InternetChecker
import com.gammasoft.gammaitbazar.connectivity.NetworkObserver
import com.gammasoft.gammaitbazar.core.model.AppState
import com.gammasoft.gammaitbazar.presentation.HomeViewModel
import com.gammasoft.itbazar.ui.dialog.ExitConfirmationDialog
import com.gammasoft.itbazar.ui.offline.OfflineScreen
import com.gammasoft.itbazar.ui.splash.SplashScreen
import com.gammasoft.itbazar.ui.webview.AndroidWebViewContainer

/**
 * Gamma IT Bazar Main Activity.
 *
 * Kotlin Multiplatform (KMP) shared business logic এবং Jetpack Compose UI সমন্বয় করে পরিচালিত প্রধান অ্যান্ড্রয়েড অ্যাক্টিভিটি।
 * - Edge-to-Edge System Bars Padding (Status Bar & Navigation Bar Safe Insets)
 * - KMP ConnectivityRepository & StateFlow integration
 * - State Management (Splash -> Web Content / Offline Screen / Loading Overlay)
 * - Android WebView Save & Restore State for orientation changes
 * - System Back Navigation Handler & Exit App Confirmation Dialog
 * - Settings.ACTION_WIRELESS_SETTINGS integration
 */
class MainActivity : ComponentActivity() {

    private lateinit var viewModel: HomeViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // ১. KMP Shared Logic Architecture ইনিশিয়ালাইজেশন
        val networkObserver = NetworkObserver(context = this)
        val internetChecker = InternetChecker()
        val connectivityRepository = ConnectivityRepository(networkObserver, internetChecker)
        viewModel = HomeViewModel(connectivityRepository)

        setContent {
            // ২. Shared StateFlow কুইক অবসার্ভ
            val appState by viewModel.appState.collectAsState()
            var showExitDialog by remember { mutableStateOf(false) }

            // ৩. System Bars Insets (Status Bar & Navigation Bar)-এর ভেতর UI সীমাবদ্ধ রাখার জন্য Scaffold
            Scaffold(
                modifier = Modifier.fillMaxSize()
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    when (appState) {
                        is AppState.Splash -> {
                            SplashScreen()
                        }
                        is AppState.InternetAvailable -> {
                            AndroidWebViewContainer(
                                url = "https://gammaitbazar.com/",
                                savedState = savedInstanceState,
                                onShowExitDialog = { showExitDialog = true }
                            )
                        }
                        is AppState.InternetUnavailable -> {
                            OfflineScreen(
                                isLoadingOverlayVisible = false,
                                onRetryClicked = { viewModel.onRetryClicked() },
                                onOpenSettingsClicked = { openNetworkSettings() }
                            )
                        }
                        is AppState.CheckingConnection, is AppState.Retrying -> {
                            OfflineScreen(
                                isLoadingOverlayVisible = true,
                                onRetryClicked = { viewModel.onRetryClicked() },
                                onOpenSettingsClicked = { openNetworkSettings() }
                            )
                        }
                    }
                }
            }

            // ৪. এক্সিট ডায়ালগ রেন্ডারিং
            if (showExitDialog) {
                ExitConfirmationDialog(
                    onConfirmExit = { finish() },
                    onDismiss = { showExitDialog = false }
                )
            }
        }
    }

    /**
     * অ্যান্ড্রয়েড ওয়্যারলেস সেটিংস পেজ ওপেন করে।
     */
    private fun openNetworkSettings() {
        try {
            startActivity(Intent(Settings.ACTION_WIRELESS_SETTINGS))
        } catch (_: Exception) {
            try {
                startActivity(Intent(Settings.ACTION_SETTINGS))
            } catch (_: Exception) {
                // Fallback
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (::viewModel.isInitialized) {
            viewModel.refreshConnectionState()
        }
    }

    override fun onDestroy() {
        if (::viewModel.isInitialized) {
            viewModel.onCleared()
        }
        super.onDestroy()
    }
}
