package com.example.users.network

import retrofit2.http.GET
import retrofit2.http.Query

interface RandomUserApi {

    @GET("api/")
    suspend fun getUsers(
        @Query("results") results: Int = 10
    ): NetworkUserResponse
}