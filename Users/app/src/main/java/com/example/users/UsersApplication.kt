package com.example.users

import android.app.Application
import com.example.users.data.AppContainer

class UsersApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}