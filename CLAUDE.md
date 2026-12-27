# CLAUDE.md — Lost & Found (A2)

Read `SPEC.md` first. The assignment brief wins if anything disagrees.

## Stack
- Kotlin, Jetpack Compose, Material 3. **No XML layouts**, no View system, no `findViewById`.
- No libraries we did not ask for. No Room, SQLite, DataStore, Hilt, Navigation Compose.

## Architecture
- 4 separate `ComponentActivity` classes, each opened with an explicit `Intent`:
  `ItemsListActivity` (launcher), `NewItemActivity`, `ItemDetailsActivity`, `EditItemActivity`.
- The list is a `LazyColumn` with a stable `key` (the internal key).
- Data lives in an in-memory singleton `object ItemRepository`. Data is lost when the app closes.
- Pass only the item's internal key in the `Intent` extra, never the whole item.
- One static drawable is the picture for every item.

## Rules
- Editing an item's visible `id` must update the same item: find it by its immutable internal key, never by the visible id. No duplicates, no lost items.
- Screens re-read the repository in `onResume()` so they show fresh data after returning.
- If an item no longer exists (deleted), the screen calls `finish()` instead of crashing. No `!!`.
- User-visible text goes in `strings.xml`.
- Keep code simple: both of us must explain every line without the agent.
- Never commit secrets: `google-services.json`, keystores, `local.properties`, video files.
- Do not push, tag, or change git history without asking.
- A checkbox with a text label is one toggleable row: tapping the label also changes it. (log 1)

## Commands
- `./gradlew assembleDebug`
- `./gradlew test`
- `./gradlew lintDebug`
