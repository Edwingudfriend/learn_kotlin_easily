# Build the Shop App Step by Step

How to create the packages and files of this app. New to Android Studio? Read the [Android Studio guide](android-studio-guide.md) first.

## 1. Create the project

In Android Studio, choose **New Project > Empty Activity** and set:

- **Name:** ShopOrderApp
- **Package name:** `com.example.shop`
- **Minimum SDK:** API 24

## 2. Set up Gradle

The app needs Room (database), ViewModel and Compose. Copy these files from this repository over the ones Android Studio generated:

- [`settings.gradle.kts`](../settings.gradle.kts)
- [`build.gradle.kts`](../build.gradle.kts)
- [`app/build.gradle.kts`](../app/build.gradle.kts)
- [`gradle.properties`](../gradle.properties)
- [`gradle/wrapper/gradle-wrapper.properties`](../gradle/wrapper/gradle-wrapper.properties)

Then click **Sync Now**.

## 3. Create the packages

Switch the Project panel to **Android** view. Right-click `com.example.shop`, choose **New > Package**, and create:

`models`, `repository`, `viewmodel`, `components`, `screens`

## 4. Create the files

Right-click a package and choose **New > Kotlin Class/File**. Work in this order, because each step uses the ones before it.

| Order | Package | File (choose this type) | What to write |
| --- | --- | --- | --- |
| 1 | `models` | `Goods` (Data class) | `@Entity` with id, name, price, stock |
| 2 | `models` | `Order` (File) | `Order` entity linked to `Goods`, plus `OrderRow` |
| 3 | `repository` | `ShopDao` (Interface) | `@Dao` queries: list, add, update, delete, receive |
| 4 | `repository` | `ShopDatabase` (Class) | Abstract `RoomDatabase` that creates `shop.db` |
| 5 | `repository` | `ShopRepository` (Class) | Calls the DAO; chooses add or update |
| 6 | `viewmodel` | `ShopViewModel` (Class) | Holds the goods and orders lists; calls the repository |
| 7 | `components` | `TextInput` (File) | One-line text box |
| 8 | `components` | `ItemCard` (File) | Card with title, detail and buttons |
| 9 | `components` | `GoodsDialog` (File) | Add or edit goods form, using `TextInput` |
| 10 | `components` | `OrderDialog` (File) | Add or edit order form |
| 11 | `screens` | `ShopScreen` (File) | Goods and Orders tabs, using the ViewModel and components |

Copy each file's code from the [source folder](../app/src/main/java/com/example/shop).

## 5. Show the screen

Replace the contents of `MainActivity.kt` with:

```kotlin
package com.example.shop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.example.shop.screens.ShopScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme { ShopScreen() }
        }
    }
}
```

## 6. Update the manifest

Copy [`AndroidManifest.xml`](../app/src/main/AndroidManifest.xml) over yours. The generated one refers to a theme and icons that you may not keep.

If the build then complains about the generated `ui/theme` files or tests, delete the `ui` package and the `test` and `androidTest` folders. This app does not use them.

## 7. Run it

Pick an emulator or phone and press **Run**. Then:

1. Add an item on the **Goods** tab.
2. Order it on the **Orders** tab.
3. Press **Receive** and check that the stock goes up.

## How the parts connect

`ShopScreen` → `ShopViewModel` → `ShopRepository` → `ShopDao` → database
