package com.example.users.ui.user;

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.users.data.User
import com.example.users.data.UsersRepository
import com.google.gson.Gson
import kotlinx.coroutines.launch

class UserDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: UsersRepository
) : ViewModel() {

    var uiState by mutableStateOf(UserDetailsUiState())
        private set

    init {
        val userJson = savedStateHandle.get<String>("user")
        val user = userJson?.let {
            Gson().fromJson(it, User::class.java)
        }
        uiState = UserDetailsUiState(user = user)
    }

    fun onSaveClick() {
        uiState.user?.let { user ->
            viewModelScope.launch {
                repository.saveUser(user)
                uiState = uiState.copy(
                    user = user.copy(isSaved = true)
                )
            }
        }
    }

    fun onDeleteClick() {
        uiState.user?.let { user ->
            viewModelScope.launch {
                repository.deleteUser(user.id)
                uiState = uiState.copy(
                    user = user.copy(isSaved = false)
                )
            }
        }
    }
}


data class UserDetailsUiState(
    val user: User? = null
)