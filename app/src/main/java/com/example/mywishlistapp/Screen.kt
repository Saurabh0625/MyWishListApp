package com.example.mywishlistapp

sealed class Screen(val route: String) {
    object HoneScreen: Screen("home_screen")
    object AddScreen: Screen("add_screen")
}