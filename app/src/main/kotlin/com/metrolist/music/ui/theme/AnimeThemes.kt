/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.music.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

/**
 * A single Anime Mode theme option.
 *
 * [seedColor] drives the whole Material color scheme (same mechanism used for the
 * existing custom "theme color" picker), [fontFamily]/[fontWeight] give the theme a
 * distinct typographic feel, and [id] doubles as the filename key used to look up any
 * background image the user has chosen for this theme (see AnimeBackgroundStorage).
 *
 * No copyrighted artwork, logos, or character art ships with the app - these are just
 * named color moods. Users who want matching background art add their own images via
 * the picker in Settings > Appearance > Anime Mode.
 */
data class AnimeTheme(
    val id: String,
    val displayName: String,
    val seedColor: Color,
    val fontFamily: FontFamily,
    val fontWeight: FontWeight = FontWeight.Normal,
    val letterSpacingBoost: Float = 0f,
)

val AnimeThemes = listOf(
    AnimeTheme(
        id = "shonen_crimson",
        displayName = "Attack on Titan",
        seedColor = Color(0xFFD32F2F),
        fontFamily = AnimeFontBlackOpsOne,
        fontWeight = FontWeight.Normal,
    ),
    AnimeTheme(
        id = "demon_teal",
        displayName = "Demon Slayer",
        seedColor = Color(0xFF00695C),
        fontFamily = AnimeFontYujiSyuku,
        fontWeight = FontWeight.Normal,
    ),
    AnimeTheme(
        id = "cursed_indigo",
        displayName = "Jujutsu Kaisen",
        seedColor = Color(0xFF4527A0),
        fontFamily = AnimeFontStalinistOne,
        fontWeight = FontWeight.Normal,
        letterSpacingBoost = 0.5f,
    ),
    AnimeTheme(
        id = "pirate_azure",
        displayName = "One Piece",
        seedColor = Color(0xFF0277BD),
        fontFamily = AnimeFontBangers,
        fontWeight = FontWeight.Normal,
    ),
    AnimeTheme(
        id = "hero_scarlet",
        displayName = "My Hero Academia",
        seedColor = Color(0xFFC62828),
        fontFamily = AnimeFontRampartOne,
        fontWeight = FontWeight.Normal,
        letterSpacingBoost = 0.3f,
    ),
    AnimeTheme(
        id = "ninja_amber",
        displayName = "Naruto",
        seedColor = Color(0xFFEF6C00),
        fontFamily = AnimeFontAnton,
        fontWeight = FontWeight.Normal,
    ),
    AnimeTheme(
        id = "notebook_noir",
        displayName = "Death Note",
        seedColor = Color(0xFF212121),
        fontFamily = AnimeFontCreepster,
        fontWeight = FontWeight.Normal,
        letterSpacingBoost = 0.8f,
    ),
    AnimeTheme(
        id = "family_rose",
        displayName = "Spy x Family",
        seedColor = Color(0xFFAD1457),
        fontFamily = AnimeFontBaloo2,
        fontWeight = FontWeight.Bold,
    ),
)

fun animeThemeById(id: String?): AnimeTheme? = AnimeThemes.find { it.id == id }
