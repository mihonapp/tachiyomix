# 📚 TachiyomiX

Tachiyomi-based extensions library used in [Mihon](https://github.com/mihonapp/mihon).

## 📦 Usage

Add `jitpack.io` repository to your root `build.gradle.kts` file:
```kotlin
dependencyResolutionManagement {
    repositories {
        maven(url = "https://www.jitpack.io")
    }
}
```

Then add the dependency:

```kotlin
dependencies {
    compileOnly("com.github.mihonapp:tachiyomix:1.6")
}
```
> [!NOTE]
>
> `compileOnly` is used because `tachiyomix` provides stub interfaces only. The actual implementations are included in the host app.

## 📜 Extension Manifest Requirements

Extensions are required to declare the following features and metadata to be correctly recognized and loaded in the app.

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">
    <uses-feature android:name="tachiyomi.extension" />
    <application>
        <!-- The display name of the extension -->
        <meta-data android:name="tachiyomix.name" android:value="Mihon Manga" />

        <!-- Content Rating: 0 = Safe, 1 = Mixed, 2 = NSFW -->
        <meta-data android:name="tachiyomix.contentWarning" android:value="0" />

        <!-- Target library version -->
        <meta-data android:name="tachiyomix.extensionLib" android:value="1.6" />

        <!-- Only for a pre-release: its number, e.g. 1 with extensionLib 1.7 for 1.7.0-pr1 -->
        <!-- <meta-data android:name="tachiyomix.extensionLibPreRelease" android:value="1" /> -->

        <!-- The fully qualified (or relative to package name) class name of the extension -->
        <meta-data android:name="tachiyomi.extension.class" android:value=".Mihon" />

        <!-- Optional: the class name of a SourceMigrators, whose migrators move library entries into the extension's sources -->
        <!-- <meta-data android:name="tachiyomix.migratorClass" android:value=".MihonMigrators" /> -->
    </application>
</manifest>
```

## 🔧 App Requirements

Host apps using `tachiyomix` should have a min sdk of 26 and must include the following dependencies (or newer compatible versions) to ensure compatibility with version **1.7**:

| Dependency            | Artifact(s)                                                                                                                                                                 | Version      |
|-----------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------|
| Kotlin                | `org.jetbrains.kotlin:kotlin-stdlib`                                                                                                                                        | `2.4.21`     |
| kotlinx.coroutines    | `org.jetbrains.kotlinx:kotlinx-coroutines-core`                                                                                                                             | `1.11.0`     |
| kotlinx.serialization | `org.jetbrains.kotlinx:kotlinx-serialization-json` <br> `org.jetbrains.kotlinx:kotlinx-serialization-json-okio` <br> `org.jetbrains.kotlinx:kotlinx-serialization-protobuf` | `1.13.0`     |
| OkHttp                | `com.squareup.okhttp3:okhttp` <br> `com.squareup.okhttp3:okhttp-brotli` <br> `com.squareup.okhttp3:okhttp-zstd`                                                             | `5.5.1`      |
| jsoup                 | `org.jsoup:jsoup`                                                                                                                                                           | `1.24.1`     |
| Injekt                | `com.github.mihonapp:injekt`                                                                                                                                                | `91edab2317` |

## 📄 License

TachiyomiX is distributed under the [Mozilla Public License 2.0](./LICENSE-MPL).

The contents of the [library](./library) directory are licensed under the [Apache License 2.0](./LICENSE-APACHE).
