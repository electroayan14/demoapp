package com.example.myapplication.enums

sealed class AppScreen {
    object Splash : AppScreen()
    object Login : AppScreen()
    object Main : AppScreen() // Bottom Navigation
}
