# Progress Notes — Metrolist Customization

Branch: `anime-mode-and-quick-actions`

## Done
- **Quick Actions widget** — shuffle/repeat/like shortcuts on the home screen.
  Files: `widget/QuickActionsWidgetReceiver.kt`, `layout/widget_quick_actions.xml`,
  `xml/quick_actions_widget_info.xml`, wired into `MetrolistWidgetManager.kt` and `MusicService.kt`.

- **Anime Mode** — app-wide theming (colors + fonts) tied to a hardcoded list of 8 real anime titles,
  plus per-theme launcher icon switching and a user-supplied background image on the Player screen.
  Files: `ui/theme/AnimeThemes.kt`, `ui/screens/settings/AnimeModeSettings.kt`,
  `utils/AnimeBackgroundStorage.kt`, `res/mipmap-anydpi/ic_launcher_anime_*.xml`,
  `res/values/anime_icon_colors.xml`, changes in `Theme.kt`, `Type.kt`, `MainActivity.kt`,
  `Player.kt`, `IconUtils.kt`, `AppearanceSettings.kt`, `NavigationBuilder.kt`, `AndroidManifest.xml`.
  Fonts are all genuine OFL-licensed Google Fonts (see `assets/licenses/ANIME_FONTS_NOTICE.txt`),
  chosen for mood/style — no fan-made or logo-derived fonts were used.

## Pending / Next
- **Per-anime background frame** around the Player's album art — original geometric/vector
  decoration (not copyrighted art) keyed to each theme's seed color. Design direction agreed:
  Attack on Titan = jagged stencil corners, Demon Slayer = checker edge + flame wisp,
  One Piece = rope dashes + compass rivets — same idea needed for the other 5 themes.
  Not yet built into code — still at the concept/mockup stage.
- **Attack on Titan font** — currently uses "Black Ops One" (OFL-licensed, closest legitimate
  match to the show's stencil-military poster look). User wants to manually swap in a different
  font file themselves later (declined by Claude to source/embed directly — copyright/licensing
  concern with fan-made logo-derived fonts). Manual steps for the user to do this themselves are
  in earlier chat history if needed.

## Notes for future sessions
- No chat history needed to resume — this file + the code is the source of truth.
- Repo: this fork. Working branch: `anime-mode-and-quick-actions`.
