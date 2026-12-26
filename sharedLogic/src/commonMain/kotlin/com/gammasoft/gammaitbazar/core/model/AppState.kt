package com.gammasoft.gammaitbazar.core.model

/**
 * অ্যাপ্লিকেশন-এর সামগ্রিক UI State নির্দেশকারী Sealed Interface/Class।
 *
 * Android Compose এবং iOS SwiftUI উভয় UI Layer এই State টি Observe করে
 * সংশ্লিষ্ট UI Screen (Splash, WebView, Offline Screen, Loading Overlay) রেন্ডার করবে।
 */
sealed class AppState {
    /** অ্যাপ লঞ্চ হওয়ার পর স্প্ল্যাশ স্ক্রিনে অবস্থান করছে (১৫০০ মিমি স্থায়িত্ব) */
    data object Splash : AppState()

    /** ব্যাকগ্রাউন্ডে ২-টায়ার ইন্টারনেট কানেক্টিভিটি চেক করা হচ্ছে */
    data object CheckingConnection : AppState()

    /** ইন্টারনেট সংযোগ সক্রিয় রয়েছে এবং WebView লোড করার জন্য প্রস্তুত */
    data object InternetAvailable : AppState()

    /** ইন্টারনেট সংযোগ পাওয়া যায়নি (অফলাইন স্ক্রিন প্রদর্শন করা হবে) */
    data object InternetUnavailable : AppState()

    /** ইউজার Retry চাপলে ২৫০০ মিমি লোডিং ওভারলে সহ নেটওয়ার্ক পুনঃযাচাই প্রক্রিয়া নির্দেশ করে */
    data object Retrying : AppState()
}
