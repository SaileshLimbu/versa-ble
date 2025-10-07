package com.powersoft.versabluetoothdevice.domain.usecases

import android.content.Context
import com.powersoft.versabluetoothdevice.domain.repository.LoginRepository

class GoogleSignInUseCase(private val repository: LoginRepository) {
    suspend operator fun invoke(context: Context) = repository.signInWithGoogle(context)
}