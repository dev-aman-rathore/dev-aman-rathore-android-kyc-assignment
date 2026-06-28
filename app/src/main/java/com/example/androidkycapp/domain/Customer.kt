package com.example.androidkycapp.domain

data class Customer(
    val id: Int,
    val name: String,
    val birthDate: String,
    val balance: Double,
    val ifsc: String,
    val bankName: String,
    val branchName: String,
    val isKycVerified: Boolean,
    val imagePath: String?,
    val avatarUrl: String?,
    val nationality: String,
    val address: String,
    val accountNumber: String
)
