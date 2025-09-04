package com.example.intentsdiscussion.helpers

import android.content.Context
import androidx.core.content.edit

class SharedPrefHelper(context: Context) {

    private val PREFS_NAME = "MyPrefs"
    private val KEY_NAME = "username"

    private val sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // Save name
    fun saveData(name: String) {
        sharedPreferences.edit {
            putString(KEY_NAME, name)
        }
    }

    // Get saved name
    fun getData(): String? {
        return sharedPreferences.getString(KEY_NAME, null)
    }

    // Clear saved name
    fun clearData() {
        sharedPreferences.edit {
            remove(KEY_NAME)
        }
    }
}