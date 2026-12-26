package com.gammasoft.gammaitbazar.connectivity

import android.annotation.SuppressLint
import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Android Platform Actual Network Observer Implementation.
 *
 * Android Context গ্রহণ করে ConnectivityManager এবং NetworkCallback-এর সাহায্যে Wi-Fi, Cellular এবং Ethernet সংযোগ রিয়েলটাইমে ট্র্যাক করে।
 */
actual class NetworkObserver actual constructor(context: Any?) {
    private val androidContext = context as? Context
    private val _isNetworkConnected = MutableStateFlow(checkInitialConnection())
    actual val isNetworkConnected: StateFlow<Boolean> = _isNetworkConnected.asStateFlow()

    private val connectivityManager =
        androidContext?.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager

    private val networkCallback = object : ConnectivityManager.NetworkCallback() {
        override fun onAvailable(network: Network) {
            _isNetworkConnected.value = true
        }

        override fun onLost(network: Network) {
            _isNetworkConnected.value = checkInitialConnection()
        }

        @SuppressLint("MissingPermission")
        override fun onCapabilitiesChanged(
            network: Network,
            networkCapabilities: NetworkCapabilities
        ) {
            val hasCapability = networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            _isNetworkConnected.value = hasCapability
        }
    }

    @SuppressLint("MissingPermission")
    private fun checkInitialConnection(): Boolean {
        val cm = connectivityManager ?: return false
        val network = cm.activeNetwork ?: return false
        val capabilities = cm.getNetworkCapabilities(network) ?: return false
        return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
    }

    @SuppressLint("MissingPermission")
    actual fun startMonitoring() {
        _isNetworkConnected.value = checkInitialConnection()
        val cm = connectivityManager ?: return
        val request = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .build()
        try {
            cm.registerNetworkCallback(request, networkCallback)
        } catch (_: Exception) {
            // Fallback gracefully
        }
    }

    actual fun stopMonitoring() {
        val cm = connectivityManager ?: return
        try {
            cm.unregisterNetworkCallback(networkCallback)
        } catch (_: Exception) {
            // Unregistered already
        }
    }
}
