package com.gammasoft.itbazar.ui.webview

import android.annotation.SuppressLint
import android.os.Build
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView

/**
 * Android Native WebView Jetpack Compose Container.
 *
 * বিদ্যমান Android অ্যাপের WebView Configuration সম্পূর্ণ অনুসরণ করে:
 * - JavaScript Enabled
 * - DOM Storage Enabled
 * - Safe Browsing Enabled (SDK >= 26)
 * - Load With Overview Mode Enabled
 * - Use Wide ViewPort Enabled
 * - Mixed Content Mode: MIXED_CONTENT_ALWAYS_ALLOW
 * - Default Cache Mode
 * - Back Press Navigation History Handling (canGoBack -> goBack, else show exit dialog)
 * - Save & Restore State for Orientation Changes
 * - Proper Memory Leak Prevention & Disposal on Destroy
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun AndroidWebViewContainer(
    url: String = "https://gammaitbazar.com/",
    savedState: Bundle? = null,
    onShowExitDialog: () -> Unit
) {

    // ⚠️ Android Studio Preview Mode-এ আসল Chromium/Webkit Engine না থাকার কারণে "Render problem" ওয়ার্নিং দেয়।
    // সমাধান: LocalInspectionMode ব্যবহার করে স্টুডিও প্রিভিউ চলাকালে আসল WebView-এর পরিবর্তে একটি ডামি প্লেসহোল্ডার (Placeholder) দেখানো হচ্ছে।
    if (LocalInspectionMode.current) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE0E0E0)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "🌐 WebView Preview Placeholder\n($url)")
        }
        return
    }

    var webViewInstance by remember { mutableStateOf<WebView?>(null) }

    // Android Hardware/System Back Handler Integration
    BackHandler(enabled = true) {
        val webView = webViewInstance
        if (webView != null && webView.canGoBack()) {
            webView.goBack()
        } else {
            onShowExitDialog()
        }
    }

    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->
            WebView(context).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                webViewClient = WebViewClient()

                settings.apply {
                    javaScriptEnabled = true
                    domStorageEnabled = true

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        safeBrowsingEnabled = true
                    }

                    loadWithOverviewMode = true
                    useWideViewPort = true
                    mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                    cacheMode = WebSettings.LOAD_DEFAULT
                }

                if (savedState != null) {
                    restoreState(savedState)
                } else {
                    loadUrl(url)
                }

                webViewInstance = this
            }
        },
        update = { webView ->
            webViewInstance = webView
        },
        onReset = { webView ->
            (webView.parent as? ViewGroup)?.removeView(webView)
            webView.stopLoading()
            webView.clearHistory()
            webView.clearCache(true)
            webView.destroy()
        }
    )

    DisposableEffect(Unit) {
        onDispose {
            webViewInstance?.let { webView ->
                (webView.parent as? ViewGroup)?.removeView(webView)
                webView.stopLoading()
                webView.clearHistory()
                webView.clearCache(true)
                webView.destroy()
            }
            webViewInstance = null
        }
    }
}

@Preview(showBackground = true,showSystemUi = true, name = "WebView Container")
@Composable
fun AndroidWebViewContainerPreview(){
    AndroidWebViewContainer(
        url = "https://gammaitbazar.com/",
        savedState = null,
        onShowExitDialog = {}
    )
}