package com.example.users.data

import kotlinx.coroutines.flow.Flow

interface UsersRepository {
    fun getSavedUsers(): Flow<List<User>>
    suspend fun fetchUsers(): List<User>
    suspend fun saveUser(user: User)
    suspend fun deleteUser(userId: String)
}

