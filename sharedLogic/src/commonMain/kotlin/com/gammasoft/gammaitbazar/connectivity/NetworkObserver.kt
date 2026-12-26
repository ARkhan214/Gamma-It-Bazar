package com.gammasoft.gammaitbazar.connectivity

import kotlinx.coroutines.flow.StateFlow

/**
 * Tier 1 Network Observer (Expect Class)
 *
 * প্ল্যাটফর্ম নির্দিষ্ট নেটিভ API (Android-এ ConnectivityManager, iOS-এ NWPathMonitor) ব্যবহার করে
 * লোকাল নেটওয়ার্ক কানেক্টিভিটি (Wi-Fi, Cellular, Ethernet) স্টেট পরিবর্তন ট্র্যাক করার চুক্তি তৈরি করে।
 */
expect class NetworkObserver(context: Any? = null) {
    /**
     * লোকাল নেটওয়ার্ক স্টেট (True হলে সংযুক্ত, False হলে সংযোগ বিচ্ছিন্ন)
     */
    val isNetworkConnected: StateFlow<Boolean>

    /** নেটওয়ার্ক লিসেনার মনিটরিং শুরু করে */
    fun startMonitoring()

    /** নেটওয়ার্ক লিসেনার রিলিজ করে রিসোর্স অনাবশ্যক ব্যবহার রোধ করে */
    fun stopMonitoring()
}
