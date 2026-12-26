package com.gammasoft.gammaitbazar.connectivity

import kotlinx.coroutines.suspendCancellableCoroutine
import platform.Foundation.NSHTTPURLResponse
import platform.Foundation.NSMutableURLRequest
import platform.Foundation.NSURL
import platform.Foundation.NSURLRequestReloadIgnoringLocalCacheData
import platform.Foundation.NSURLSession
import platform.Foundation.NSURLSessionConfiguration
import platform.Foundation.dataTaskWithRequest
import platform.Foundation.setHTTPMethod
import kotlin.coroutines.resume

/**
 * iOS Platform Actual Implementation of InternetChecker.
 *
 * NSURLSession ব্যবহার করে ৩ সেকেন্ডের টাইমআউট সহ https://clients3.google.com/generate_204 এন্ডপয়েন্টে ডিপ পিং পাঠায়।
 * HTTP Response Code 204 হলে ইন্টারনেটের প্রাপ্যতা নিশ্চিত হিসেবে বিবেচনা করে।
 */
actual class InternetChecker actual constructor() {
    actual suspend fun hasActualInternetAccess(): Boolean = suspendCancellableCoroutine { continuation ->
        val url = NSURL.URLWithString("https://clients3.google.com/generate_204")
        if (url == null) {
            continuation.resume(false)
            return@suspendCancellableCoroutine
        }

        val request = NSMutableURLRequest.requestWithURL(url)
        request.setHTTPMethod("GET")

        val config = NSURLSessionConfiguration.ephemeralSessionConfiguration()
        val session = NSURLSession.sessionWithConfiguration(config)

        val task = session.dataTaskWithRequest(request) { _, response, error ->
            if (error != null) {
                if (continuation.isActive) continuation.resume(false)
            } else {
                val httpResponse = response as? NSHTTPURLResponse
                val isSuccess = httpResponse?.statusCode?.toInt() == 204
                if (continuation.isActive) continuation.resume(isSuccess)
            }
        }
        task.resume()

        continuation.invokeOnCancellation {
            task.cancel()
        }
    }
}
