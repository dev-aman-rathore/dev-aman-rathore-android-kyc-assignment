package com.example.androidkycapp.data.network.api

import com.example.androidkycapp.data.network.model.Accounts
import retrofit2.http.GET

interface AccountApiService {
    @GET("users")
    suspend fun getAccounts(): Accounts
}