package com.example.calsnap

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
