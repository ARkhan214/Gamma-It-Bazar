package com.gammasoft.gammaitbazar.connectivity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

/**
 * Android Platform Actual Implementation of InternetChecker.
 *
 * https://clients3.google.com/generate_204 এন্ডপয়েন্টে Dispatchers.IO ব্যাকগ্রাউন্ডে ৩ সেকেন্ডের টাইমার সেট করে HTTP GET পাঠায়।
 * Response Code 204 পেলে ইন্টারনেটের প্রাপ্যতা নিশ্চিত ধরে নেওয়া হয়।
 */
actual class InternetChecker actual constructor() {
    actual suspend fun hasActualInternetAccess(): Boolean = withContext(Dispatchers.IO) {
        try {
            val connection = URL("https://clients3.google.com/generate_204")
                .openConnection() as HttpURLConnection
            connection.apply {
                connectTimeout = 3000
                readTimeout = 3000
                requestMethod = "GET"
                instanceFollowRedirects = false
                useCaches = false
                connect()
            }
            val responseCode = connection.responseCode
            connection.disconnect()
            responseCode == 204
        } catch (e: Exception) {
            false
        }
    }
}
