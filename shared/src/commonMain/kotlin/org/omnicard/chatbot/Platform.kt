package org.omnicard.chatbot

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform