package com.example.users.data;

import com.example.users.data.mapper.toDomain
import com.example.users.data.mapper.toEntity
import com.example.users.network.RandomUserApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NetworkUsersRepository(
    private val api: RandomUserApi,
    private val userDao: UserDao
) : UsersRepository {

    override fun getSavedUsers(): Flow<List<User>> {
        return userDao.getUsersFlow()
            .map { list -> list.map { it.toDomain() } }
    }

    override suspend fun fetchUsers(): List<User> {
        val users = api.getUsers().results.map { it.toDomain() }
        return users
    }

    override suspend fun saveUser(user: User) {
        userDao.insert(user.toEntity())
    }

    override suspend fun deleteUser(userId: String) {
        userDao.deleteById(userId)
    }
}
