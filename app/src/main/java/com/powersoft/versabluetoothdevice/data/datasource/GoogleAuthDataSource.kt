package com.powersoft.versabluetoothdevice.data.datasource

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException
import java.security.MessageDigest
import java.util.UUID

class GoogleSignInDataSource(
    private val credentialManager: CredentialManager,
    private val serverClientId: String
) {
    suspend fun signIn(context: Context): GoogleIdTokenCredential {
        val rawNonce = UUID.randomUUID().toString()
        val bytes = rawNonce.toByteArray()
        val md = MessageDigest.getInstance("SHA-256")
        val hashedNonce = md.digest(bytes).joinToString("") { "%02x".format(it) }

        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(serverClientId)
            .setNonce(hashedNonce)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        try {
            val result = credentialManager.getCredential(context, request)
            val credential = result.credential
            return GoogleIdTokenCredential.createFrom(credential.data)
        } catch (e: GetCredentialException) {
            throw e
        } catch (e: GoogleIdTokenParsingException) {
            throw e
        }
    }
}