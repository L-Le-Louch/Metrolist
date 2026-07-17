/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.music.utils

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

/**
 * Stores Anime Mode background images the user picks from their own device gallery.
 *
 * Images are copied into the app's private files directory, keyed by anime theme id.
 * Nothing is downloaded or bundled - these are only ever images the user explicitly
 * selects via the system photo picker.
 */
object AnimeBackgroundStorage {
    private const val DIR_NAME = "anime_mode_backgrounds"

    private fun dir(context: Context): File =
        File(context.filesDir, DIR_NAME).apply { if (!exists()) mkdirs() }

    private fun fileFor(context: Context, themeId: String): File =
        File(dir(context), "$themeId.jpg")

    /**
     * Copies the picked image into app-private storage for [themeId].
     * Returns true on success.
     */
    fun saveBackground(context: Context, themeId: String, sourceUri: Uri): Boolean =
        try {
            context.contentResolver.openInputStream(sourceUri)?.use { input ->
                FileOutputStream(fileFor(context, themeId)).use { output ->
                    input.copyTo(output)
                }
            }
            true
        } catch (e: Exception) {
            false
        }

    /** Returns the saved background file for [themeId], or null if none has been set. */
    fun getBackground(context: Context, themeId: String): File? {
        val file = fileFor(context, themeId)
        return if (file.exists()) file else null
    }

    fun removeBackground(context: Context, themeId: String) {
        fileFor(context, themeId).delete()
    }
}
