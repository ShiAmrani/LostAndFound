# Lost & Found (A2)

Course 681180, assignment A2. Pair: Eliran & Shira.
A simple lost and found board for campus. Spec: [SPEC.md](SPEC.md).

## Build and run
You need Android Studio with the Android 36 SDK, and JDK 17 or newer for the command line
(it comes with Android Studio). The app runs on Android 7.0 (API 24) and newer.
```
./gradlew assembleDebug   # build the app
./gradlew test            # unit tests (ItemRepository)
./gradlew lintDebug       # lint
```
Or open the project in Android Studio and press **Run** on an emulator or device.

## Screens
Each screen is a separate Activity, opened with an Intent.
- **Items list** (`ItemsListActivity`): every item, with its picture, title, id and a
  returned checkbox. Tap the checkbox to change the status, tap a row to open the details,
  tap **+** to report a new item.
- **New item** (`NewItemActivity`): title, id, contact phone, location and returned.
  **SAVE** adds the item to the list.
- **Item details** (`ItemDetailsActivity`): every field of the item, and **EDIT**.
- **Edit item** (`EditItemActivity`): every field can be changed, including the id.
  **SAVE** updates the same item, **DELETE** removes it and goes back to the list.

The data is kept in memory (`ItemRepository`), so it is gone when the app closes.
Every item uses the same static picture.

## Screen recording (1–3 minutes)
<!-- TODO Eliran/Shira: paste the final video link here before tagging a2. Do not commit the video file. -->
**Video link:** _TODO – add link before tagging `a2`_
