# Progress — Metrolist Customization
Branch: `anime-mode-and-quick-actions`

## Done
- **Quick Actions widget** (shuffle/repeat/like)
  `widget/QuickActionsWidgetReceiver.kt`, `layout/widget_quick_actions.xml`,
  `xml/quick_actions_widget_info.xml` + hooks in `MetrolistWidgetManager.kt`, `MusicService.kt`

- **Anime Mode** (app-wide colors + fonts, 8 hardcoded anime titles, per-theme launcher icon,
  user-picked background image on Player screen)
  `ui/theme/AnimeThemes.kt`, `ui/screens/settings/AnimeModeSettings.kt`,
  `utils/AnimeBackgroundStorage.kt`, `res/mipmap-anydpi/ic_launcher_anime_*.xml`,
  `res/values/anime_icon_colors.xml` + edits in `Theme.kt`, `Type.kt`, `MainActivity.kt`,
  `Player.kt`, `IconUtils.kt`, `AppearanceSettings.kt`, `NavigationBuilder.kt`, `AndroidManifest.xml`
  Fonts: OFL-licensed Google Fonts only, mood-matched — no fan-made/logo fonts.

## Pending
- **Per-anime frame** around Player album art — original vector shapes, keyed to theme seed color.
  Agreed so far: AoT = jagged stencil corners · Demon Slayer = checker edge + flame wisp ·
  One Piece = rope dashes + compass rivets. Need 5 more + actual Compose Canvas code. Not started.
- **AoT font swap** — currently Black Ops One (OFL). User will manually add their own font file
  later (Claude won't source/embed fan-made logo fonts — copyright). No action needed from Claude.

## For next session
Just need this file + the code — no chat history required.
