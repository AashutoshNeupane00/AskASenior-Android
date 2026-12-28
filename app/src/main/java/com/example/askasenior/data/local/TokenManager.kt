
package com.example.askasenior.data.local

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

private val Context.tokenDataStore by preferencesDataStore(
    name = "secure_token_storage"
)

class TokenManager(context: Context) {

    private val appContext = context.applicationContext

    companion object {
        private const val KEY_ALIAS = "ask_a_senior_token_key"
        private const val ANDROID_KEYSTORE = "AndroidKeyStore"
        private const val TRANSFORMATION = "AES/GCM/NoPadding"
        private const val IV_LENGTH = 12

        private val TOKEN_KEY = stringPreferencesKey("encrypted_token")
    }

    private fun getSecretKey(): SecretKey {
        val keyStore = KeyStore.getInstance(ANDROID_KEYSTORE)
        keyStore.load(null)

        val existingKey = keyStore.getKey(KEY_ALIAS, null) as? SecretKey

        if (existingKey != null) {
            return existingKey
        }

        val keyGenerator = KeyGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_AES,
            ANDROID_KEYSTORE
        )

        val keySpec = KeyGenParameterSpec.Builder(
            KEY_ALIAS,
            KeyProperties.PURPOSE_ENCRYPT or
                    KeyProperties.PURPOSE_DECRYPT
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(
                KeyProperties.ENCRYPTION_PADDING_NONE
            )
            .setKeySize(256)
            .build()

        keyGenerator.init(keySpec)
        return keyGenerator.generateKey()
    }

    private fun encrypt(token: String): String {
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, getSecretKey())

        val encryptedBytes = cipher.doFinal(
            token.toByteArray(Charsets.UTF_8)
        )

        val combined = cipher.iv + encryptedBytes

        return Base64.encodeToString(
            combined,
            Base64.NO_WRAP
        )
    }

    private fun decrypt(encryptedToken: String): String {
        val combined = Base64.decode(
            encryptedToken,
            Base64.NO_WRAP
        )

        require(combined.size > IV_LENGTH) {
            "Invalid encrypted token"
        }

        val iv = combined.copyOfRange(0, IV_LENGTH)
        val encryptedBytes = combined.copyOfRange(
            IV_LENGTH,
            combined.size
        )

        val cipher = Cipher.getInstance(TRANSFORMATION)

        cipher.init(
            Cipher.DECRYPT_MODE,
            getSecretKey(),
            GCMParameterSpec(128, iv)
        )

        return String(
            cipher.doFinal(encryptedBytes),
            Charsets.UTF_8
        )
    }

    suspend fun saveToken(token: String) {
        val encryptedToken = encrypt(token)

        appContext.tokenDataStore.edit { preferences ->
            preferences[TOKEN_KEY] = encryptedToken
        }
    }

    suspend fun getToken(): String? {
        val preferences = appContext.tokenDataStore.data.first()
        val encryptedToken = preferences[TOKEN_KEY]

        return encryptedToken?.let { decrypt(it) }
    }

    suspend fun clearToken() {
        appContext.tokenDataStore.edit { preferences ->
            preferences.remove(TOKEN_KEY)
        }
    }
}
