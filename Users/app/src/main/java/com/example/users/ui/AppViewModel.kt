package com.example.users.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.users.UsersApplication
import com.example.users.ui.home.HomeViewModel
import com.example.users.ui.user.UserDetailsViewModel

object AppViewModelProvider {

    @RequiresApi(Build.VERSION_CODES.O)
    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(
                usersApplication().container.usersRepository
            )
        }

        initializer {
            UserDetailsViewModel(
                this.createSavedStateHandle(),
                usersApplication().container.usersRepository
            )
        }
    }
}

fun CreationExtras.usersApplication(): UsersApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as UsersApplication)