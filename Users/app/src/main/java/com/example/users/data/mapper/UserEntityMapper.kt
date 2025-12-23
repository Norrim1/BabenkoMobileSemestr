package com.example.users.data.mapper

import com.example.users.data.User
import com.example.users.data.UserEntity

fun UserEntity.toDomain(): User =
    User(
        id = id,
        fullName = fullName,
        email = email,
        phone = phone,
        country = country
    )

fun User.toEntity(): UserEntity =
    UserEntity(
        id = id,
        fullName = fullName,
        email = email,
        phone = phone,
        country = country
    )
