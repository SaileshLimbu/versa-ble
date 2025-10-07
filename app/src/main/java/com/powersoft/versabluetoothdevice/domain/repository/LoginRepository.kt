package com.powersoft.versabluetoothdevice.domain.repository

import android.content.Context
import com.powersoft.versabluetoothdevice.domain.model.User
import kotlinx.coroutines.flow.Flow

interface LoginRepository {
    suspend fun signInWithGoogle(context: Context): Flow<Result<User>>
}