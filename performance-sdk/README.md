# PerfSDK - Android 性能监控基础版

一个轻量级 Android 客户端性能监控 SDK，用于实时检测 主线程卡顿（潜在 ANR） 和UI 掉帧（流畅性问题）

## 功能

| 功能           | 说明                                                   |
| -------------- |------------------------------------------------------|
| **ANR 监控**   | 通过心跳机制（每500ms）检测主线程卡顿（默认 5000ms 超时），在系统弹出 ANR 对话框前预警 |
| **流畅性监控** | 基于 `Choreographer` 监听每一帧绘制，当单帧耗时 >33ms（即掉帧）时输出警告     |

---

## 集成方式

### 初始化（建议在 `Application.onCreate()` 中）

```kotlin
class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        PerformanceMonitor.init(this)
    }
}
```