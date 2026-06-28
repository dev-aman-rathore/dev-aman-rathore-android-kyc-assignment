package com.example.androidkycapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidkycapp.data.UserRepo
import com.example.androidkycapp.domain.Customer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class AccountViewmodel(
    private val userRepo: UserRepo
): ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: MutableStateFlow<UiState> = _uiState

    init {
        getCustomers()
    }

     fun getCustomers() {
        viewModelScope.launch {
            try {
                val customer = userRepo.getCustomers()
                _uiState.value = UiState.Success(customer)
                }
            catch (e: Exception) {
                _uiState.value = UiState.Error(e.message.toString())
            }
        }
    }

}

sealed class UiState{
    data class Success(val data: List<Customer>): UiState()
    data class Error(val message: String): UiState()
    object Loading: UiState()
}

