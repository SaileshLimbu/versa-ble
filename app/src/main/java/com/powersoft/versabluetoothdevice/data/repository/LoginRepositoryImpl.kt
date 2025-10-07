package com.powersoft.versabluetoothdevice.data.repository

import android.content.Context
import com.powersoft.versabluetoothdevice.data.datasource.GoogleSignInDataSource
import com.powersoft.versabluetoothdevice.domain.model.User
import com.powersoft.versabluetoothdevice.domain.repository.LoginRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class LoginRepositoryImpl(
    private val dataSource: GoogleSignInDataSource
) : LoginRepository {

    override suspend fun signInWithGoogle(context: Context): Flow<Result<User>> = flow {
        try {
            val credential = dataSource.signIn(context)
            val user = User(
                id = credential.idToken,
                name = credential.displayName,
                email = credential.id
            )
            emit(Result.success(user))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}