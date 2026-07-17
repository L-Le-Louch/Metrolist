package com.metrolist.music.utils

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import com.metrolist.music.ui.theme.AnimeThemes

object IconUtils {
    fun setIcon(context: Context, enabled: Boolean) {
        val pm = context.packageManager
        val dynamic = ComponentName(context, "com.metrolist.music.MainActivityAlias")
        val static = ComponentName(context, "com.metrolist.music.MainActivityStatic")

        pm.setComponentEnabledSetting(
            dynamic,
            if (enabled) PackageManager.COMPONENT_ENABLED_STATE_ENABLED else PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP
        )
        pm.setComponentEnabledSetting(
            static,
            if (enabled) PackageManager.COMPONENT_ENABLED_STATE_DISABLED else PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP
        )
    }

    /** anime theme id -> activity-alias class name suffix, e.g. "shonen_crimson" -> "ShonenCrimson" */
    private fun aliasSuffix(themeId: String): String =
        themeId.split("_").joinToString("") { it.replaceFirstChar(Char::uppercase) }

    private fun allAnimeAliases(context: Context): List<ComponentName> =
        AnimeThemes.map { theme ->
            ComponentName(context, "com.metrolist.music.MainActivityAnime${aliasSuffix(theme.id)}")
        }

    /**
     * Switches the launcher icon to match the selected Anime Mode theme, disabling every
     * other icon alias (default dynamic/static + all other anime variants). Pass null
     * [animeThemeId] to fall back to the normal (non-anime) icon, respecting [dynamicIconEnabled]
     * the same way [setIcon] does.
     */
    fun setAnimeIcon(context: Context, animeThemeId: String?, dynamicIconEnabled: Boolean = true) {
        val pm = context.packageManager
        val animeAliases = allAnimeAliases(context)
        val targetAlias = animeThemeId?.let { id ->
            ComponentName(context, "com.metrolist.music.MainActivityAnime${aliasSuffix(id)}")
        }

        // Disable every anime alias first, then enable only the target one (if any).
        animeAliases.forEach { alias ->
            val shouldEnable = alias == targetAlias
            pm.setComponentEnabledSetting(
                alias,
                if (shouldEnable) PackageManager.COMPONENT_ENABLED_STATE_ENABLED else PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                PackageManager.DONT_KILL_APP
            )
        }

        // The default dynamic/static aliases are only active when no anime icon is selected.
        setIcon(context, if (targetAlias != null) false else dynamicIconEnabled)
        if (targetAlias != null) {
            // setIcon(context, false) above enables the static default icon as a side effect;
            // explicitly disable it too so only the anime alias remains active.
            val static = ComponentName(context, "com.metrolist.music.MainActivityStatic")
            pm.setComponentEnabledSetting(
                static,
                PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                PackageManager.DONT_KILL_APP
            )
        }
    }
}
