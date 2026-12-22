# learn_kotlin_easily

[![License: MIT](https://img.shields.io/github/license/Edwingudfriend/learn_kotlin_easily)](LICENSE)

A very simple shop app.

- **Goods:** add, list, edit and delete items (name, price, stock).
- **Orders:** order goods from a supplier, edit or delete an order, and press
  **Receive** to add the quantity to stock.

Data is stored on the phone with Room (SQLite). The screens use Jetpack Compose.

New to Android Studio? Read the [step-by-step guide](docs/android-studio-guide.md) first: it covers creating a project, the folder structure and running an app.

To create the packages and files of this app yourself, follow [Build the shop app step by step](docs/build-the-app.md).

To run it, see [Run the app on an emulator or a phone](docs/run-the-app.md).

## Run it

1. Open this folder in Android Studio.
2. Wait for the Gradle sync (the first one downloads the libraries).
3. Pick a phone or emulator (Android 7.0 or newer) and press **Run**.

## Files

All code is in `app/src/main/java/com/example/shop/`, split into packages:

| Package | What it holds |
| --- | --- |
| `MainActivity.kt` | Starts the app and shows the screen |
| `models/` | `Goods` and `Order` (the data and the database tables) |
| `repository/` | `ShopDao` (queries), `ShopDatabase`, and `ShopRepository` (where data comes from) |
| `viewmodel/` | `ShopViewModel` (actions the screen calls) |
| `screens/` | `ShopScreen` (the Goods and Orders tabs) |
| `components/` | Reusable pieces: `ItemCard`, `TextInput`, `GoodsDialog`, `OrderDialog` |

A tap on the screen goes to the ViewModel, then the repository, then the database.

## Build from the command line

You need JDK 17 or newer and the Android SDK (open the project in Android Studio once, or set `ANDROID_HOME`).

```
./gradlew assembleDebug        # macOS or Linux
.\gradlew.bat assembleDebug    # Windows
```

## Licence

MIT, see [LICENSE](LICENSE).
