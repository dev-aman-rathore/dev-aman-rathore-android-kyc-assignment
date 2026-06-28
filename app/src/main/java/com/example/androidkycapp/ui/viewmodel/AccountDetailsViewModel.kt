package com.example.androidkycapp.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidkycapp.data.UserRepo
import com.example.androidkycapp.domain.Customer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AccountDetailsViewModel(
    private val userRepo: UserRepo
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailsUiState>(DetailsUiState.Loading)
    val uiState: StateFlow<DetailsUiState> = _uiState

    fun loadCustomerDetails(customerId: Int) {
        viewModelScope.launch {
            _uiState.value = DetailsUiState.Loading
            try {
                val customer = userRepo.getCustomerById(customerId)
                if (customer != null) {
                    var bankName = "Unknown Bank"
                    var branch = "Unknown Branch"
                    try {
                        val ifscData = userRepo.getIfscDetails(customer.ifsc)
                        bankName = ifscData.bank ?: "Unknown Bank"
                        branch = ifscData.branch ?: "Unknown Branch"
                    } catch (e: Exception) {
                        Log.d("tag", "Error fetching : ${e.message}")
                    }

                    _uiState.value = DetailsUiState.Success(
                        customer = customer.copy(
                            bankName = bankName,
                            branchName = branch
                        )
                    )
                } else {
                    _uiState.value = DetailsUiState.Error("Customer not found")
                }
            } catch (e: Exception) {
                _uiState.value = DetailsUiState.Error(e.message ?: "An error occurred")
            }
        }
    }
}

sealed class DetailsUiState {
    object Loading : DetailsUiState()
    data class Success(val customer: Customer) : DetailsUiState()
    data class Error(val message: String) : DetailsUiState()
}
