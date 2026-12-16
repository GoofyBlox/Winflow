# WinFlow integration

Launch `com.winflow.app.ui.floating.FloatingActivity` to show the app picker while the keep-alive service is running. Alternatively, send this broadcast with the target package, exported activity and optional profile ID (default 0).

```kotlin
val packageName: String = "com.winflow.app"
val activityName: String = "com.winflow.app.ui.main.MainActivity"
val userId: Int = 0
val intent = Intent("com.winflow.app.start_freeform").apply {
                    setPackage("com.winflow.app")
                    putExtra("packageName", packageName)
                    putExtra("activityName", activityName)
                    putExtra("userId", userId)
                }
context.sendBroadcast(intent)
```