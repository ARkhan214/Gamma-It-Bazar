package com.gammasoft.gammaitbazar.connectivity

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import platform.Network.nw_path_get_status
import platform.Network.nw_path_monitor_cancel
import platform.Network.nw_path_monitor_create
import platform.Network.nw_path_monitor_set_queue
import platform.Network.nw_path_monitor_set_update_handler
import platform.Network.nw_path_monitor_start
import platform.Network.nw_path_status_satisfied
import platform.darwin.dispatch_get_main_queue

/**
 * iOS Platform Actual Implementation of NetworkObserver.
 *
 * Apple-এর Network framework (NWPathMonitor) ব্যবহার করে রিয়েলটাইমে লোকাল নেটওয়ার্ক স্ট্যাটাস (Wi-Fi / Cellular) পরিবর্তনের খবর পর্যবেক্ষণ করে।
 */
actual class NetworkObserver actual constructor(context: Any?) {
    private val _isNetworkConnected = MutableStateFlow(false)
    actual val isNetworkConnected: StateFlow<Boolean> = _isNetworkConnected.asStateFlow()

    private var monitor = nw_path_monitor_create()

    actual fun startMonitoring() {
        monitor = nw_path_monitor_create()
        nw_path_monitor_set_update_handler(monitor) { path ->
            val status = nw_path_get_status(path)
            val connected = status == nw_path_status_satisfied
            _isNetworkConnected.value = connected
        }
        nw_path_monitor_set_queue(monitor, dispatch_get_main_queue())
        nw_path_monitor_start(monitor)
    }

    actual fun stopMonitoring() {
        if (monitor != null) {
            nw_path_monitor_cancel(monitor)
        }
    }
}
