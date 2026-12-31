# Extension template

A starting point for a [ReChord](https://github.com/dabestakoh/ReChord) extension. It adds a line of text to the top of Home.

AddChord is unofficial: it is not run, reviewed or endorsed by the ReChord team.

## Start

1. Choose **Use this template** on GitHub.
2. Change `com.example.myextension` to a package name of your own in `build.gradle.kts` and `MyExtension.kt`, and move the source folder to match. ReChord knows the extension by this name, so don't change it later.
3. Change the name in `src/main/res/values/strings.xml` and in `settings.gradle.kts`.

[ReChord's extension guide](https://github.com/dabestakoh/ReChord/blob/develop/docs/EXTENSIONS.md) has everything an extension can do.

## Build

You need JDK 17 and the Android SDK. Extensions are compiled against ReChord's own classes, which are not published, so make that file first in a checkout of ReChord:

```bash
./gradlew :app:extensionSdkJar
```

Copy `app/build/outputs/extension-sdk/rechord-extension-sdk.jar` from there into `libs/` here. Then:

```bash
./gradlew assembleDebug     # signed with your debug key, to try it
./gradlew assembleRelease   # to publish
```

The APKs are in `build/outputs/apk/`. Add one in ReChord with **Settings → Extensions → Add from file**.

## Sign

ReChord refuses an unsigned extension, and an update signed with another key. Make one key and keep a backup:

```bash
keytool -genkeypair -keystore release.jks -alias extension -keyalg RSA -keysize 4096 -validity 10000
```

Then create `signing.properties`:

```properties
storeFile=release.jks
storePassword=...
keyAlias=extension
keyPassword=...
```

Git ignores both files. Never commit them.

## Publish

1. Raise `versionCode` and `versionName`.
2. Attach the release APK to a GitHub release.
3. Add or update its entry in [AddChord/store](https://github.com/AddChord/store#the-list).

## Licence

[GPL-3.0](LICENSE). Based on the `extension-hello` sample in ReChord.
