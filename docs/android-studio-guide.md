# Kotlin Project in Android Studio

Step-by-step setup and folder structure.

## 1. Create a New Kotlin Project

1. Open Android Studio.
2. Click **New Project**. If a project is already open, use **File > New > New Project**.
3. Choose **Empty Activity** (the Jetpack Compose template) and click **Next**.
4. Enter the project settings below.
5. Click **Finish** and wait for Gradle synchronisation to complete.

### 1.1 Suggested project settings

| Setting | Example |
| --- | --- |
| Name | MyKotlinApp |
| Package name | com.example.mykotlinapp |
| Save location | D:/AndroidProjects/MyKotlinApp (or your preferred location) |
| Language | Kotlin |
| Minimum SDK | API 23 or higher, depending on target devices |
| Template | Empty Activity (Jetpack Compose) |

The exact wizard fields and available SDK options can vary between Android Studio versions.

## 2. View the Project Folder Structure

After the project opens, find the **Project** tool window on the left. Use its view selector and choose **Project** to see the actual folders and files. The **Android** view presents a simplified grouping.

```text
MyKotlinApp/
├── .gradle/                          Gradle working files and cache
├── .idea/                            Android Studio project settings
├── app/                              Main Android application module
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml   App components, permissions and metadata
│   │   │   ├── java/
│   │   │   │   └── com/example/mykotlinapp/
│   │   │   │       └── MainActivity.kt
│   │   │   └── res/
│   │   │       ├── drawable/         Images and drawable resources
│   │   │       ├── mipmap/           Launcher icons
│   │   │       ├── values/           Strings, colours and themes
│   │   │       └── xml/              XML configuration resources
│   │   ├── test/                     Local unit tests
│   │   └── androidTest/              Instrumented Android tests
│   └── build.gradle.kts              App module build configuration
├── gradle/wrapper/                   Gradle wrapper files
├── build.gradle.kts                  Root project configuration
├── settings.gradle.kts               Project and module settings
├── gradle.properties                 Gradle properties
├── gradlew                           Gradle wrapper script (Unix/macOS)
└── gradlew.bat                       Gradle wrapper script (Windows)
```

## 3. Purpose of Important Folders and Files

| Folder or file | Purpose |
| --- | --- |
| `app/` | Contains the Android application module. |
| `app/src/main/` | Main application source code and resources. |
| `java/` | Source directory that can contain Kotlin and Java files. Its name does not mean the project uses Java. |
| `MainActivity.kt` | An activity that commonly hosts the initial Compose UI. |
| `AndroidManifest.xml` | Declares application components, permissions and metadata. |
| `res/drawable/` | Images and drawable resources. |
| `res/mipmap/` | Application launcher icons. |
| `res/values/` | Strings, colours and themes. |
| `res/xml/` | XML configuration resources. |
| `test/` | Local unit tests. |
| `androidTest/` | Instrumented tests run on an Android device or emulator. |
| `app/build.gradle.kts` | App module configuration, SDK settings and dependencies. |
| Root `build.gradle.kts` | Project-level Gradle plugin configuration. |
| `settings.gradle.kts` | Project name and included modules. |
| `gradle.properties` | Gradle configuration properties. |
| `gradle/wrapper/` | Gradle wrapper configuration and files. |

> **Note:** Kotlin files are normally stored in the `java` source directory. This is normal in Android projects.

## 4. Open MainActivity.kt

Navigate to `app/src/main/java/com/example/mykotlinapp/MainActivity.kt`. A simplified Compose example:

```kotlin
package com.example.mykotlinapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Text("Hello Kotlin Android!")
        }
    }
}
```

The generated template may include additional imports and a theme wrapper. Keep the generated theme when working with the complete template; the code above is a simplified illustration.

- `package` declares the namespace of the Kotlin file.
- `import` makes classes and functions from other packages available.
- `MainActivity` defines the Android activity class.
- `onCreate()` is a lifecycle callback invoked when the activity is created.
- `setContent` hosts the Jetpack Compose user interface.
- `Text` is a Compose function that displays text.

## 5. Create Your Own Kotlin Packages

In the Project panel, right-click `com.example.mykotlinapp`, select **New > Package**, enter a package name and press Enter. Suggested packages:

- `models/` holds data classes and application models.
- `screens/` holds application screens and page-level UI.
- `components/` holds reusable UI components.
- `viewmodel/` holds ViewModels and presentation state.
- `repository/` holds classes responsible for providing application data.
- `navigation/` holds navigation routes and setup.
- `utils/` holds helper functions and utilities.

These are optional packages you create yourself; Android Studio does not generate all of them automatically.

## 6. Example Organised Project Structure

```text
MyKotlinApp/
└── app/
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   └── com/example/mykotlinapp/
    │   │   │       ├── MainActivity.kt
    │   │   │       ├── models/
    │   │   │       ├── screens/
    │   │   │       ├── components/
    │   │   │       ├── viewmodel/
    │   │   │       ├── repository/
    │   │   │       ├── navigation/
    │   │   │       └── utils/
    │   │   ├── res/
    │   │   └── AndroidManifest.xml
    │   ├── test/
    │   └── androidTest/
    └── build.gradle.kts
```

You do not need to create every package at the beginning. Add packages as the application grows.

This repository follows this layout. See `app/src/main/java/com/example/shop/` for a working example with `models`, `repository`, `viewmodel`, `screens` and `components`.

## 7. Run the Kotlin Application

1. Wait for Gradle synchronisation to finish. If needed, use **File > Sync Project with Gradle Files**.
2. Open **Tools > Device Manager**.
3. Create a virtual Android device, such as a Pixel emulator, if one is not already available.
4. Start the emulator.
5. Select the app run configuration in the toolbar.
6. Click the green **Run** button and wait for Android Studio to build, install and launch the application.

Alternatively, connect a physical Android phone, enable Developer options and USB debugging, approve the debugging prompt on the phone, select the device in Android Studio and click **Run**.

## 8. Quick Checklist

- [ ] Android Studio is installed.
- [ ] A project was created using Empty Activity.
- [ ] Kotlin is selected as the programming language.
- [ ] Gradle synchronisation completed successfully.
- [ ] `MainActivity.kt` is visible in the source package.
- [ ] The purpose of `AndroidManifest.xml` and the `res` folder is understood.
- [ ] The app runs on an emulator or physical device.
- [ ] Additional packages are created only when needed.

## 9. Official Documentation

- Android Studio projects: https://developer.android.com/studio/projects
- Android Studio download: https://developer.android.com/studio
- Jetpack Compose: https://developer.android.com/compose
- Kotlin documentation: https://kotlinlang.org/docs/home.html
