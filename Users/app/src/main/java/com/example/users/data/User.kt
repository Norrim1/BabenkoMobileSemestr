package com.example.users.data

data class User(
    val id: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val country: String,
    val isSaved: Boolean = false
)