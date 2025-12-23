package com.example.users.ui.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.users.data.User
import com.example.users.data.UsersRepository
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

data class HomeUiState(
    val users: List<User> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class HomeViewModel(
    private val repository: UsersRepository
) : ViewModel() {

    private val tempUsers = mutableListOf<User>()

    var uiState by mutableStateOf(HomeUiState())
        private set

    init {
        loadUsers()
    }

    private fun loadUsers() {
        viewModelScope.launch {
            val saved = repository.getSavedUsers().firstOrNull() ?: emptyList()
            tempUsers.clear()
            tempUsers.addAll(saved)
            uiState = uiState.copy(users = tempUsers, isLoading = true)

            try {
                val networkUsers = repository.fetchUsers()
                val newUsers = networkUsers.filter { nu ->
                    tempUsers.none { it.email == nu.email && it.phone == nu.phone }
                }
                tempUsers.addAll(newUsers)
                uiState = uiState.copy(users = tempUsers, isLoading = false)
            } catch (e: Exception) {
                uiState = uiState.copy(error = "Ошибка загрузки данных", isLoading = false)
            }
        }
    }
}

