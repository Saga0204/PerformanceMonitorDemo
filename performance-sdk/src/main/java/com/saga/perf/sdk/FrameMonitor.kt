package com.saga.perf.sdk

import android.view.Choreographer
import com.saga.perf.sdk.utils.LogUtil

object FrameMonitor : Choreographer.FrameCallback {
    private var lastFrameTimeNanos = 0L
    private const val DROP_FRAME_THRESHOLD_NANOS = 33_333_333L

    fun start() {
        Choreographer.getInstance().postFrameCallback(this)
        LogUtil.d("帧数监测已启动")
    }

    override fun doFrame(frameTimeNanos: Long) {
        if (lastFrameTimeNanos != 0L) {
            val diff = frameTimeNanos - lastFrameTimeNanos
            if (diff > DROP_FRAME_THRESHOLD_NANOS) {
                val droppedMs = diff / 1_000_000
                LogUtil.w("监测到掉帧 持续时间： ${droppedMs} ms")
            }
        }
        lastFrameTimeNanos = frameTimeNanos
        Choreographer.getInstance().postFrameCallback(this)
    }
}