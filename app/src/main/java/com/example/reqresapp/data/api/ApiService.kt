package com.example.reqresapp.data.api

import com.example.reqresapp.data.model.LoginRequest
import com.example.reqresapp.data.model.LoginResponse
import com.example.reqresapp.data.model.UserResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST


interface ApiService {
    @POST("api/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("api/users?page=1")
    suspend fun getUsers(): Response<UserResponse>
}