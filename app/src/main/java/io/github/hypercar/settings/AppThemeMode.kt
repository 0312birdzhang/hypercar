package io.github.hypercar.settings

enum class AppThemeMode(val value: String, val label: String) {
    System("system", "跟随系统"),
    Headlight("headlight", "跟随大灯"),
    Light("light", "浅色"),
    Dark("dark", "深色");

    fun isDark(systemDark: Boolean, receiverNight: Boolean? = null): Boolean = when (this) {
        System -> systemDark
        Headlight -> receiverNight ?: false
        Light -> false
        Dark -> true
    }

    companion object {
        fun fromValue(value: String?): AppThemeMode = entries.firstOrNull { it.value == value } ?: System
    }
}
