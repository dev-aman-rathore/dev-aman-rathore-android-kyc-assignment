package com.example.androidkycapp.data.network.api

import com.example.androidkycapp.data.network.model.IfscDetails
import retrofit2.http.GET
import retrofit2.http.Path

interface IfscApiService {
    @GET("{ifsc}")
    suspend fun getIfscDetails(
        @Path("ifsc") ifsc: String
    ): IfscDetails
}
