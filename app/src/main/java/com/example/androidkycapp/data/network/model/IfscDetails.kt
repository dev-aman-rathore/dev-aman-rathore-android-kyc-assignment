package com.example.androidkycapp.data.network.model

import com.google.gson.annotations.SerializedName

data class IfscDetails(
    @SerializedName("BANK")
    val bank: String? = null,
    @SerializedName("BRANCH")
    val branch: String? = null,
    @SerializedName("CITY")
    val city: String? = null,
    @SerializedName("STATE")
    val state: String? = null,
    @SerializedName("IFSC")
    val ifsc: String? = null
)