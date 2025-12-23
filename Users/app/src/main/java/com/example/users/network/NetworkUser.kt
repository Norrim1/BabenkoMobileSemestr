package com.example.users.network

data class NetworkUser(
    val name: NetworkName,
    val email: String,
    val phone: String,
    val location: NetworkLocation
)

data class NetworkName(
    val first: String,
    val last: String
)

data class NetworkLocation(
    val country: String
)
