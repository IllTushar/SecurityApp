package com.example.securityapp.shared_pref

import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import androidx.security.crypto.MasterKeys
import com.example.securityapp.MyApp

object SecuredPref {
    private val pref by lazy {
        val masterKey = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)
        EncryptedSharedPreferences.create(
            "secret_pref",
            masterKey,
            MyApp.instance,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    fun save(value: String) = pref.edit().putString("token", value).apply()
    fun getSaveToke(): String? = pref.getString("token", null)
}