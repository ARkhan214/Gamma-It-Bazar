package com.gammasoft.gammaitbazar

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
