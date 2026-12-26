package com.gammasoft.gammaitbazar.connectivity

/**
 * Tier 2 Internet Access Verifier (Expect Class)
 *
 * শুধু স্থানীয় Wi-Fi বা Mobile Data সংযুক্ত থাকলেই ইন্টারনেট পাওয়ার নিশ্চয়তা দেয় না।
 * এই expect ক্লাসটি https://clients3.google.com/generate_204 এন্ডপয়েন্টে HTTP GET পিং পাঠিয়ে
 * প্রকৃত ইন্টারনেট অ্যাক্সেস পাওয়া যাচ্ছে কিনা (Response Code 204) তা সুনিশ্চিত করে।
 * 
 * Android এবং iOS প্ল্যাটফর্ম নিজ নিজ নেটিভ নেটওয়ার্ক API ব্যবহার করে এটি বাস্তবায়ন করবে।
 */
expect class InternetChecker() {
    /**
     * প্রকৃত ইন্টারনেট সংযোগ রয়েছে কিনা তা সুনির্দিষ্ট ৩ সেকেন্ডের টাইমআউট সহ যাচাই করে।
     * HTTP Response Code 204 পেলে true রিটার্ন করে, অন্যথায় false।
     */
    suspend fun hasActualInternetAccess(): Boolean
}
