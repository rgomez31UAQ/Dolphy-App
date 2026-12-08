package com.droid.dolphy

import android.content.Context
import android.content.res.Configuration
import android.os.Build
import java.util.Locale

object AppLocale {
    fun getString(context: Context, id: Int, vararg args: Any): String = wrap(context).getString(id, *args)

    /**
     * The app's own in-app language preference ("en" or "ru"), independent of
     * [Locale.getDefault] or the device/system locale. Anything that decides which
     * language to show the user (including dynamic/remote content such as the plugin
     * store) should read this instead of the JVM-global default locale, which can be
     * stale or unset depending on call timing.
     */
    fun language(context: Context): String {
        val prefs = context.getSharedPreferences("DolphyPrefs", Context.MODE_PRIVATE)
        return if (prefs.getString("app_language", "en") == "ru") "ru" else "en"
    }

    fun isRussian(context: Context): Boolean = language(context) == "ru"

    fun wrap(context: Context): Context {
        val language = language(context)
        val locale = Locale.forLanguageTag(if (language == "en") "en" else "ru")
        Locale.setDefault(locale)

        val config = Configuration(context.resources.configuration)
        config.setLocales(android.os.LocaleList(locale))

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            context.createConfigurationContext(config)
        } else {
            @Suppress("DEPRECATION")
            context.resources.updateConfiguration(config, context.resources.displayMetrics)
            context
        }
    }
}
