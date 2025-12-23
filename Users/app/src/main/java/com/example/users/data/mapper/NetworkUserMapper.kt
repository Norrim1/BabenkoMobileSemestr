package com.example.users.data.mapper

import com.example.users.data.User
import com.example.users.network.NetworkUser

fun NetworkUser.toDomain(): User =
    User(
        id = email,
        fullName = "${name.first} ${name.last}",
        email = email,
        phone = phone,
        country = location.country
    )
