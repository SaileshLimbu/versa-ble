package com.powersoft.versabluetoothdevice.presentation.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.powersoft.versabluetoothdevice.domain.model.User
import com.powersoft.versabluetoothdevice.domain.usecases.GoogleSignInUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import jakarta.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val googleSignInUseCase: GoogleSignInUseCase
) : ViewModel() {

    private val _user = MutableStateFlow<Result<User>?>(null)
    val user: StateFlow<Result<User>?> = _user

    fun signInWithGoogle(context: Context) {
        viewModelScope.launch {
            googleSignInUseCase(
                context
            ).collect {
                _user.value = it
            }
        }
    }
}