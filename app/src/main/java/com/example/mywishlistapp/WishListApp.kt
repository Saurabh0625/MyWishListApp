package com.example.mywishlistapp

import android.app.Application

class WishListApp: Application() {
    override fun onCreate() {
        super.onCreate()
        Graph.provide(this)
    }
}

/*
* the database initializer needs to be called from a global
* context that will trigger its creation at the launch of the app.
* In android we have the app class that is useful for init. any global
* state that needs to be available throughout the app.This class is
* instantiated before any other class when the process of an app is created.
* to use the app class,you are req. to subclass it by creating a new class
* and extending it.
* to ensure proj is aware of the App class,it must be registered within
* the and. manifest
* */