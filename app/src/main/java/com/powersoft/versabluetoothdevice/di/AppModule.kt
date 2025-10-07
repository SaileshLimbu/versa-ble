package com.powersoft.versabluetoothdevice.di

import android.content.Context
import androidx.credentials.CredentialManager
import com.powersoft.versabluetoothdevice.data.datasource.GoogleSignInDataSource
import com.powersoft.versabluetoothdevice.data.repository.LoginRepositoryImpl
import com.powersoft.versabluetoothdevice.domain.repository.LoginRepository
import com.powersoft.versabluetoothdevice.domain.usecases.GoogleSignInUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    private val SERVER_CLIENT_ID = "890698954155-j3k691ocsqjbf0vndchbtepg4kqr6bc1.apps.googleusercontent.com"

    @Provides
    @Singleton
    fun provideCredentialManager(@ApplicationContext context: Context): CredentialManager =
        CredentialManager.create(context)

    @Provides
    @Singleton
    fun provideGoogleSignInDataSource(
        credentialManager: CredentialManager
    ): GoogleSignInDataSource =
        GoogleSignInDataSource(credentialManager, SERVER_CLIENT_ID)

    @Provides
    @Singleton
    fun provideRepository(
        dataSource: GoogleSignInDataSource
    ): LoginRepository = LoginRepositoryImpl(dataSource)

    @Provides
    @Singleton
    fun provideGoogleSignInUseCase(repository: LoginRepository): GoogleSignInUseCase =
        GoogleSignInUseCase(repository)
}