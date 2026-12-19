# LazyKotlin - AI Repository Guide

```text
├── .github/
│   └── workflows/
│       ├── [build.yml](https://github.com/potatochad/LazyKotlin/blob/main/.github/workflows/build.yml)
│       └── [update-ai-guide.yml](https://github.com/potatochad/LazyKotlin/blob/main/.github/workflows/update-ai-guide.yml)
├── gradle/
│   └── wrapper/
│       ├── [gradle-wrapper.jar](https://github.com/potatochad/LazyKotlin/blob/main/gradle/wrapper/gradle-wrapper.jar)
│       └── [gradle-wrapper.properties](https://github.com/potatochad/LazyKotlin/blob/main/gradle/wrapper/gradle-wrapper.properties)
├── library/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/
│   │       │       └── lazy/
│   │       │           └── kotlin/
│   │       │               ├── ui/
│   │       │               │   ├── [Buttons.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/ui/Buttons.kt)
│   │       │               │   ├── [Draw.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/ui/Draw.kt)
│   │       │               │   ├── [Icons.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/ui/Icons.kt)
│   │       │               │   ├── [Input.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/ui/Input.kt)
│   │       │               │   ├── [Layout.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/ui/Layout.kt)
│   │       │               │   ├── [Lazy.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/ui/Lazy.kt)
│   │       │               │   ├── [Notification.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/ui/Notification.kt)
│   │       │               │   ├── [Popup.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/ui/Popup.kt)
│   │       │               │   ├── [Text.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/ui/Text.kt)
│   │       │               │   ├── [TimeAndDate.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/ui/TimeAndDate.kt)
│   │       │               │   └── [UI_any.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/ui/UI_any.kt)
│   │       │               ├── utils/
│   │       │               │   ├── apps/
│   │       │               │   │   ├── [Apps.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/apps/Apps.kt)
│   │       │               │   │   └── [MyApp.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/apps/MyApp.kt)
│   │       │               │   ├── classes/
│   │       │               │   │   ├── [ComplexStuff_toStr.md](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/classes/ComplexStuff_toStr.md)
│   │       │               │   │   ├── [StrToClass.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/classes/StrToClass.kt)
│   │       │               │   │   ├── [ToStr.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/classes/ToStr.kt)
│   │       │               │   │   ├── [ToValueOrNull.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/classes/ToValueOrNull.kt)
│   │       │               │   │   └── [ToX.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/classes/ToX.kt)
│   │       │               │   ├── list/
│   │       │               │   │   ├── [EasyList.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/list/EasyList.kt)
│   │       │               │   │   └── [ListStuff.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/list/ListStuff.kt)
│   │       │               │   ├── log/
│   │       │               │   │   ├── [AppCrash.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/log/AppCrash.kt)
│   │       │               │   │   └── [Log.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/log/Log.kt)
│   │       │               │   ├── navigation/
│   │       │               │   │   └── [Nav.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/navigation/Nav.kt)
│   │       │               │   ├── save/
│   │       │               │   │   ├── list/
│   │       │               │   │   │   ├── [List.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/save/list/List.kt)
│   │       │               │   │   │   ├── [ListData.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/save/list/ListData.kt)
│   │       │               │   │   │   ├── [SaveFormat.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/save/list/SaveFormat.kt)
│   │       │               │   │   │   └── [UsageRules.md](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/save/list/UsageRules.md)
│   │       │               │   │   ├── [Backup_Restore.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/save/Backup_Restore.kt)
│   │       │               │   │   └── [LazyData.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/save/LazyData.kt)
│   │       │               │   ├── string/
│   │       │               │   │   ├── [ListStr.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/string/ListStr.kt)
│   │       │               │   │   ├── [Str.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/string/Str.kt)
│   │       │               │   │   └── [UIStr.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/string/UIStr.kt)
│   │       │               │   ├── vars/
│   │       │               │   │   ├── [By.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/vars/By.kt)
│   │       │               │   │   └── [VarInfo.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/vars/VarInfo.kt)
│   │       │               │   ├── [Any.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/Any.kt)
│   │       │               │   ├── [Date&Time.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/Date%26Time.kt)
│   │       │               │   ├── [Device.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/Device.kt)
│   │       │               │   ├── [Executor.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/Executor.kt)
│   │       │               │   ├── [Input.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/Input.kt)
│   │       │               │   ├── [IsX.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/IsX.kt)
│   │       │               │   ├── [Mod.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/Mod.kt)
│   │       │               │   ├── [Notification.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/Notification.kt)
│   │       │               │   ├── [Permissions&Similar.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/Permissions%26Similar.kt)
│   │       │               │   ├── [Scroll.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/Scroll.kt)
│   │       │               │   └── [Service.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/utils/Service.kt)
│   │       │               ├── [Data.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/Data.kt)
│   │       │               └── [Globals.kt](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/java/com/lazy/kotlin/Globals.kt)
│   │       └── [AndroidManifest.xml](https://github.com/potatochad/LazyKotlin/blob/main/library/src/main/AndroidManifest.xml)
│   └── [build.gradle.kts](https://github.com/potatochad/LazyKotlin/blob/main/library/build.gradle.kts)
├── [build.gradle.kts](https://github.com/potatochad/LazyKotlin/blob/main/build.gradle.kts)
├── [gradle.properties](https://github.com/potatochad/LazyKotlin/blob/main/gradle.properties)
├── [gradlew](https://github.com/potatochad/LazyKotlin/blob/main/gradlew)
├── [gradlew.bat](https://github.com/potatochad/LazyKotlin/blob/main/gradlew.bat)
├── [jitpack.yml](https://github.com/potatochad/LazyKotlin/blob/main/jitpack.yml)
├── [LICENSE](https://github.com/potatochad/LazyKotlin/blob/main/LICENSE)
├── [README.md](https://github.com/potatochad/LazyKotlin/blob/main/README.md)
└── [settings.gradle.kts](https://github.com/potatochad/LazyKotlin/blob/main/settings.gradle.kts)
```

Generated automatically by build-ai-guide.sh.
