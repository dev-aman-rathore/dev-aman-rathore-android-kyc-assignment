package com.example.androidkycapp.data

import com.example.androidkycapp.data.local.UserDao
import com.example.androidkycapp.data.local.UserEntity
import com.example.androidkycapp.data.network.api.AccountApiService
import com.example.androidkycapp.data.network.api.IfscApiService
import com.example.androidkycapp.data.network.model.IfscDetails
import com.example.androidkycapp.domain.Customer
import kotlinx.coroutines.flow.firstOrNull

class UserRepo(
    private val accountApiService: AccountApiService,
    private val ifscApiService: IfscApiService,
    private val userDao: UserDao
) {

    private val ifscCodes = listOf(
        "HDFC0CAGSBK",
        "SBIN0000001",
        "ICIC0000001",
        "UTIB0000001",
        "PUNB0244200",
        "BARB0ANDHER",
        "KKBK0000958",
        "YESB0000001",
        "IDIB000A001",
        "CNRB0000001"
    )

    suspend fun getCustomers(): List<Customer> {

        val apiUsers = accountApiService.getAccounts().users ?: emptyList()
        val localUsers = userDao.getAllUsers().firstOrNull()?.associateBy { it.id } ?: emptyMap()

        return apiUsers.map { dto ->

            val id = dto.id ?: 0
            val name = "${dto.firstName.orEmpty()} ${dto.lastName.orEmpty()}"

            var localUser = localUsers[id]

            if (localUser == null) {

                localUser = UserEntity(
                    id = id,
                    name = name,
                    ifsc = generateIfsc(),
                    isKycVerified = false,
                    imagePath = null
                )

                userDao.upsertUser(localUser)
            }

            Customer(
                id = id,
                name = name,
                birthDate = dto.birthDate.orEmpty(),
                balance = generateBalance(),
                ifsc = localUser.ifsc ?: "",
                bankName = "",
                branchName = "",
                isKycVerified = localUser.isKycVerified,
                imagePath = localUser.imagePath,
                avatarUrl = dto.image,
                nationality = dto.address?.country ?: "",
                address = dto.address?.address ?: "",
                accountNumber = "32145" + (100000..999999).random().toString(),
            )
        }
    }

    private fun generateBalance(): Double {
        return (5_000..1_00_000).random().toDouble()
    }
    suspend fun getCustomerById(id: Int): Customer? {
        return getCustomers().firstOrNull { it.id == id }
    }

    suspend fun updateKycStatus(
        customerId: Int,
        selfiePath: String
    ) {

        val user = userDao.getUserById(customerId) ?: return

        userDao.upsertUser(
            user.copy(
                isKycVerified = true,
                imagePath = selfiePath
            )
        )
    }

    private fun generateIfsc(): String {
        return ifscCodes.random()
    }

    suspend fun getIfscDetails(ifsc: String): IfscDetails {
        return ifscApiService.getIfscDetails(ifsc)
    }
}
