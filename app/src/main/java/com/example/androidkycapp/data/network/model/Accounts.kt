package com.example.androidkycapp.data.network.model

import com.google.gson.annotations.SerializedName

data class Accounts(
    @SerializedName("total")
    val total: Int? = 0,
    @SerializedName("users")
    val users: List<User>? = null
)

data class User(
    @SerializedName("id")
    val id: Int? = 0,
    @SerializedName("address")
    val address: Address? = Address(),
    @SerializedName("birthDate")
    val birthDate: String? = "",
    @SerializedName("firstName")
    val firstName: String? = "",
    @SerializedName("lastName")
    val lastName: String? = "",
    @SerializedName("image")
    val image: String? = "",
    @SerializedName("phone")
    val phone: String? = "",
    @SerializedName("email")
    val email: String? = ""
)

data class Address(
    @SerializedName("country")
    val country: String? = null,
    @SerializedName("address")
    val address: String? = null,
    @SerializedName("city")
    val city: String? = null,
    @SerializedName("state")
    val state: String? = null,
    @SerializedName("postalCode")
    val postalCode: String? = null
)
