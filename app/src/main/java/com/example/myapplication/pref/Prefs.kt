package com.example.myapplication.pref

import android.content.Context

object Prefs {
    private const val PREFS_NAME = "my_app_prefs"
    private const val KEY_EMAIL = "key_email"
    private const val KEY_PASSWORD = "key_password"

    fun saveLogin(context: Context, email: String, password: String) {
        val sharedPref = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString(KEY_EMAIL, email)
            putString(KEY_PASSWORD, password)
            apply()
        }
    }

    fun getLogin(context: Context): Pair<String?, String?> {
        val sharedPref = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val email = sharedPref.getString(KEY_EMAIL, null)
        val password = sharedPref.getString(KEY_PASSWORD, null)
        return email to password
    }
}
