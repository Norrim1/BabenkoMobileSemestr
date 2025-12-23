package com.example.users.data

import android.content.Context
import androidx.room.Room
import com.example.users.network.NetworkModule
import com.example.users.network.RandomUserApi
import kotlin.jvm.java

class AppContainer(context: Context) {

    private val database = Room.databaseBuilder(
        context,
        UsersDatabase::class.java,
        "users.db"
    ).build()

    private val api: RandomUserApi =
        NetworkModule.provideApi()

    val usersRepository: UsersRepository =
        NetworkUsersRepository(
            api = api,
            userDao = database.userDao()
        )
}
