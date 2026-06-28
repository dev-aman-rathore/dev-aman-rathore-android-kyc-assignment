package com.example.androidkycapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class UserEntity(
    @PrimaryKey
    val id: Int = 0,
    val name: String,
    val isKycVerified: Boolean,
    val imagePath: String?,
    val ifsc: String? = null
)
