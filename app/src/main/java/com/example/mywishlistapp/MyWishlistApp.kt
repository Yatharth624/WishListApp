package com.example.mywishlistapp

import android.app.Application

class MyWishlistApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize Room database + repository here
        Graph.provide(this)
    }
}
