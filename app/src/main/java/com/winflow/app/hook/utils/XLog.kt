package com.winflow.app.hook.utils

import de.robv.android.xposed.XposedBridge

object XLog {

    fun d(s: Any) {
        XposedBridge.log("[WinFlow/D] $s")
    }
}