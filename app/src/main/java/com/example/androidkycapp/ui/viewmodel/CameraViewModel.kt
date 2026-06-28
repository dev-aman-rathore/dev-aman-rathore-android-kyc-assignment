package com.example.androidkycapp.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidkycapp.data.UserRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CameraViewModel(
    private val userRepo: UserRepo
) : ViewModel() {

    private val _isSaving = MutableStateFlow(false)
    val isSaving: StateFlow<Boolean> = _isSaving

    fun saveSelfie(customerId: Int, selfiePath: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isSaving.value = true
            try {
                userRepo.updateKycStatus(customerId, selfiePath)
                onSuccess()
            } catch (e: Exception) {
                Log.d("tag", "Error saving selfie: ${e.message}")
            } finally {
                _isSaving.value = false
            }
        }
    }
}
