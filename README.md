# My Shop (Kotlin, Android)

A very simple shop app.

- **Goods:** add, list, edit and delete items (name, price, stock).
- **Orders:** order goods from a supplier, edit or delete an order, and press
  **Receive** to add the quantity to stock.

Data is stored on the phone with Room (SQLite). The screens use Jetpack Compose.

## Run it

1. Open this folder in Android Studio.
2. Wait for the Gradle sync (the first one downloads the libraries).
3. Pick a phone or emulator (Android 7.0 or newer) and press **Run**.

## Files

| File | What it holds |
| --- | --- |
| `app/src/main/java/com/example/shop/Data.kt` | Tables, queries, database |
| `app/src/main/java/com/example/shop/ShopViewModel.kt` | Actions used by the screen |
| `app/src/main/java/com/example/shop/MainActivity.kt` | Screen and dialogs |

## Build from the command line

You need JDK 17 or newer and the Android SDK (open the project in Android Studio once, or set `ANDROID_HOME`).

```
./gradlew assembleDebug        # macOS or Linux
.\gradlew.bat assembleDebug    # Windows
```

## Licence

MIT, see [LICENSE](LICENSE).
