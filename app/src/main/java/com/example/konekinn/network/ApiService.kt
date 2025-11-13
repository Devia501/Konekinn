package com.example.konekinn.network

import retrofit2.Call
import com.example.konekinn.model.Users
import retrofit2.http.GET

interface ApiService {
    @GET("employees")
    fun getAllUsers(): Call<Users>
}