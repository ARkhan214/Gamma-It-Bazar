package com.gammasoft.gammaitbazar.connectivity

import com.gammasoft.gammaitbazar.core.model.AppState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ২-টায়ার (2-Tier) নেটওয়ার্ক কানেক্টিভিটি ম্যানেজমেন্ট রিপোজিটরি।
 *
 * Tier 1: NetworkObserver - লোকাল সকেট সংযোগ মনিটর করে।
 * Tier 2: InternetChecker - https://clients3.google.com/generate_204 তে ডিপ পিং পাঠায়।
 *
 * এই রিপোজিটরিটি অ্যাপ্লিকেশনের সার্বিক কানেক্টিভিটি স্টেট সমন্বয় এবং পরিচালনা করে।
 */
class ConnectivityRepository(
    private val networkObserver: NetworkObserver,
    private val internetChecker: InternetChecker
) {
    private val _appState = MutableStateFlow<AppState>(AppState.Splash)
    val appState: StateFlow<AppState> = _appState.asStateFlow()

    private val repositoryScope = CoroutineScope(Dispatchers.IO + Job())
    private var verificationJob: Job? = null

    init {
        networkObserver.startMonitoring()
        // লোকাল নেটওয়ার্কের পরিবর্তনের সাথে সাথেই ডিপ চেকিং অথবা অফলাইন আপডেট
        repositoryScope.launch {
            networkObserver.isNetworkConnected.collect { isConnected ->
                if (_appState.value != AppState.Splash) {
                    if (isConnected) {
                        verifyInternetAccess()
                    } else {
                        _appState.value = AppState.InternetUnavailable
                    }
                }
            }
        }
    }

    /**
     * ডিপ পিং পাঠায়ে ইন্টারনেটের সত্যতা যাচাই করে।
     */
    fun verifyInternetAccess() {
        verificationJob?.cancel()
        verificationJob = repositoryScope.launch {
            if (!networkObserver.isNetworkConnected.value) {
                _appState.value = AppState.InternetUnavailable
                return@launch
            }
            _appState.value = AppState.CheckingConnection
            val hasInternet = internetChecker.hasActualInternetAccess()
            _appState.value = if (hasInternet) AppState.InternetAvailable else AppState.InternetUnavailable
        }
    }

    /**
     * অফলাইন স্ক্রিনে Retry চাপলে ২৫০০ms ওভারলে টাইম ব্যাকগ্রাউন্ড চেকসহ এক্সিকিউট করে।
     */
    fun triggerRetry() {
        verificationJob?.cancel()
        verificationJob = repositoryScope.launch {
            _appState.value = AppState.Retrying
            delay(2500)
            val hasInternet = internetChecker.hasActualInternetAccess()
            _appState.value = if (hasInternet) AppState.InternetAvailable else AppState.InternetUnavailable
        }
    }

    /**
     * স্প্ল্যাশ স্ক্রিন সময়কাল (১৫০০ মিমি) পূর্ণ হলে হোম ফ্লোতে প্রবেশ করার জন্য কল করা হয়।
     */
    fun onSplashFinished() {
        verifyInternetAccess()
    }

    /**
     * রিসোর্স ক্লিনআপ
     */
    fun cleanUp() {
        networkObserver.stopMonitoring()
    }
}
