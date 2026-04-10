package com.app.parkmate.app

import android.app.Application
import android.util.Log
import com.app.parkmate.data.User

class CustomApp : Application() {
    private val user = User("text", "1111")
    override fun onCreate() {
        super.onCreate()

        Log.e("Custom App", "onCreate is called")
    }

    fun getUser() = this.user
}