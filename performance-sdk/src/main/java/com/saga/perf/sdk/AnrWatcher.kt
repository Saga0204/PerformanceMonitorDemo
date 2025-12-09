package com.saga.perf.sdk

import android.os.Handler
import android.os.HandlerThread
import android.os.Looper
import com.saga.perf.sdk.utils.LogUtil

object AnrWatcher {
    private val mainHandler = Handler(Looper.getMainLooper())
    private val bgHandler = Handler(createBackgroundHandlerThread().looper)

    private var reported = false

    fun start() {
        bgHandler.post(::check)
        LogUtil.d("ANR 监测已启动")
    }

    private fun createBackgroundHandlerThread(): HandlerThread {
        return HandlerThread("PerfSDK-AnrBg").apply { start() }
    }

    private fun check() {
        var responded = false
        mainHandler.post { responded = true }

        bgHandler.postDelayed({
            if (!responded && !reported) {
                LogUtil.e("监测到 ANR")
                reported = true
            } else if (responded && reported) {
                LogUtil.d("从 ANR 状态恢复")
                reported = false
            }
            bgHandler.postDelayed(::check, 5000)
        }, 500)
    }
}