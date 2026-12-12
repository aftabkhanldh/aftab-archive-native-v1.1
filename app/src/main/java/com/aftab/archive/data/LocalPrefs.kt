package com.aftab.archive.data

import android.content.Context
import android.content.SharedPreferences

class LocalPrefs(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("aftab_archive_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_ACCESS_TOKEN = "auth_access_token"
        private const val KEY_REFRESH_TOKEN = "auth_refresh_token"
        private const val KEY_USER_ID = "auth_user_id"
        private const val KEY_USER_EMAIL = "auth_user_email"
        private const val KEY_USER_NAME = "auth_user_name"
        private const val KEY_BOOKMARKS = "saved_essay_ids"
        private const val KEY_READER_FONT_SIZE = "reader_font_size"
        private const val KEY_READER_THEME = "reader_theme"
        private const val KEY_BATTERY_SAVER = "battery_saver"
    }

    fun getUserSession(): UserSession? {
        val token = prefs.getString(KEY_ACCESS_TOKEN, null) ?: return null
        val userId = prefs.getString(KEY_USER_ID, null) ?: return null
        val email = prefs.getString(KEY_USER_EMAIL, null) ?: return null
        val name = prefs.getString(KEY_USER_NAME, null) ?: email.substringBefore('@')
        val refresh = prefs.getString(KEY_REFRESH_TOKEN, "") ?: ""
        if (token.isBlank() || userId.isBlank()) return null
        return UserSession(
            accessToken = token,
            refreshToken = refresh,
            userId = userId,
            email = email,
            name = name
        )
    }

    fun saveUserSession(session: UserSession) {
        prefs.edit()
            .putString(KEY_ACCESS_TOKEN, session.accessToken)
            .putString(KEY_REFRESH_TOKEN, session.refreshToken)
            .putString(KEY_USER_ID, session.userId)
            .putString(KEY_USER_EMAIL, session.email)
            .putString(KEY_USER_NAME, session.name)
            .apply()
    }

    fun clearUserSession() {
        prefs.edit()
            .remove(KEY_ACCESS_TOKEN)
            .remove(KEY_REFRESH_TOKEN)
            .remove(KEY_USER_ID)
            .remove(KEY_USER_EMAIL)
            .remove(KEY_USER_NAME)
            .apply()
    }

    fun getBookmarks(): Set<String> =
        prefs.getStringSet(KEY_BOOKMARKS, emptySet())?.toSet() ?: emptySet()

    fun saveBookmarks(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_BOOKMARKS, ids).apply()
    }

    fun getReaderFontSize(): Float = prefs.getFloat(KEY_READER_FONT_SIZE, 17f)

    fun saveReaderFontSize(sizeSp: Float) {
        prefs.edit().putFloat(KEY_READER_FONT_SIZE, sizeSp).apply()
    }

    fun getReaderTheme(): ReaderTheme {
        val raw = prefs.getString(KEY_READER_THEME, ReaderTheme.ANCIENT_PARCHMENT.name)
        return runCatching { ReaderTheme.valueOf(raw ?: "") }
            .getOrDefault(ReaderTheme.ANCIENT_PARCHMENT)
    }

    fun saveReaderTheme(theme: ReaderTheme) {
        prefs.edit().putString(KEY_READER_THEME, theme.name).apply()
    }

    fun isBatterySaver(): Boolean = prefs.getBoolean(KEY_BATTERY_SAVER, false)

    fun setBatterySaver(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_BATTERY_SAVER, enabled).apply()
    }
}
