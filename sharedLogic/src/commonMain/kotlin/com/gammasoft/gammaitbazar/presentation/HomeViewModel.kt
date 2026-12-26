package com.gammasoft.gammaitbazar.presentation

import com.gammasoft.gammaitbazar.connectivity.ConnectivityRepository
import com.gammasoft.gammaitbazar.core.model.AppState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * Shared Presentation ViewModel
 *
 * Android Compose এবং iOS SwiftUI উভয় প্ল্যাটফর্মের UI স্টেট ও ইউজার অ্যাকশন পরিচালনা করে।
 * অ্যাপের স্প্ল্যাশ স্ক্রিন টাইমার (১৫০০ms), অফলাইন স্ক্রিন রিট্রাই অ্যাকশন এবং ইন্টারনেট স্টেট ডিস্ট্রিবিউট করা এই ক্লাসের দায়িত্ব।
 */
class HomeViewModel(
    val repository: ConnectivityRepository
) {
    /** UI রেন্ডারিংয়ের জন্য এক্সপোজড AppState Flow */
    val appState: StateFlow<AppState> = repository.appState
    private val viewModelScope = CoroutineScope(Dispatchers.Main + Job())

    init {
        // স্প্ল্যাশ স্ক্রিনের ১৫০০ms স্থায়িত্বের পর ইন্টারনেট অ্যাক্সেস ভেরিফাই করে হোম পেজে রূপান্তর নিশ্চিত করা
        viewModelScope.launch {
            delay(1500)
            repository.onSplashFinished()
        }
    }

    /**
     * ইউজার যখন Offline Screen-এ "Retry" বাটনে চাপ দিবে।
     */
    fun onRetryClicked() {
        repository.triggerRetry()
    }

    /**
     * অ্যাপ ফোরগ্রাউন্ডে আসলে বা অন-ডিমান্ড সংযোগ স্ট্যাটাস পুনরায় চেক করতে।
     */
    fun refreshConnectionState() {
        repository.verifyInternetAccess()
    }

    /**
     * Swift / Native UI (iOS SwiftUI) থেকে স্টেট ফ্লো সাবস্ক্রাইব করার জন্য ক্লোজার ফাংশন।
     */
    fun observeState(onStateChanged: (AppState) -> Unit) {
        viewModelScope.launch {
            appState.collect { state ->
                onStateChanged(state)
            }
        }
    }

    /**
     * স্কোপ এবং লিসেনার ক্লিয়ার করার জন্য।
     */
    fun onCleared() {
        repository.cleanUp()
    }
}
