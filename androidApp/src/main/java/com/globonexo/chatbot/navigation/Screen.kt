package com.globonexo.chatbot.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Chats : Screen("chats")
    object Folders : Screen("folders")
    object Account : Screen("account")
    object SpeakingToAI : Screen("speaking_to_ai")
    object ChatWithAI : Screen("chat_with_ai")
}
