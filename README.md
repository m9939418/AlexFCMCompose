# FcmCompose

## 專案簡介

**FcmCompose** 是一個以 **Firebase Cloud Messaging (FCM)** 為核心的推播整合示範專案，展示如何在 Android 端完成：

* 前景／背景皆顯示系統通知（Notification）
* **僅在點擊通知後** 才更新 UI
* 點擊通知後：**Home 先顯示推播內容 → delay(1000) → 導航至 Detail 顯示 newsId**
* **Type-safe Navigation（Kotlin Serialization）**：以 `@Serializable` route 取代字串 route
* Hilt DI + 單一 Activity（`singleTop`）架構

整體設計以強調 **責任分離、可維護性與可測試性**，可直接套用於新聞／內容類 App。

---

## Demo

|                    |
| ------------------ |
| ![](docs/demo.png) |

---

## 功能特色

### 1. FCM 系統通知（Foreground / Background）

* App 前景與背景皆顯示系統通知
* 不在收到推播當下更新 UI（避免打斷使用者操作）

### 2. 點擊通知才更新 UI（Event-driven）

* `MainActivity` 只負責接收 intent、解析 payload
* 透過 `PushEventBus` 發送「通知點擊事件」
* `HomeViewModel` 收到事件後更新 `HomeScreen`

### 3. 推播導讀節奏（Home → delay → Detail）

* 點擊通知後，Home 先顯示 `title/body/url`
* `NewsIdExtractor` 從 url 解析 `newsId`
* `delay(1000)` 後導向 `DetailScreen(newsId)`

### 4. Type-safe Navigation

* 使用 `@Serializable AppRoute` 定義路由
* `navController.navigate(AppRoute.Detail(id))`
* `backStackEntry.toRoute<AppRoute.Detail>()` 取參數

---

## 技術棧

* **Kotlin**
* **Jetpack Compose (Material 3)**
* **Firebase Cloud Messaging (FCM)**
* **Navigation Compose（Type-safe）**
* **Kotlin Coroutines / Flow (StateFlow / SharedFlow)**
* **Hilt (DI)**
* **DataStore (Preferences)**

---

## ✨ 核心行為設計

### 推播整體流程

1. **收到推播（前景 / 背景）**

    * 一律顯示系統通知（Notification）
    * 不直接更新 UI

2. **使用者點擊系統通知**

    * `MainActivity`（singleTop）收到 `onNewIntent()`
    * 解析 Intent → PushContent
    * 透過 `PushEventBus` 發送「通知點擊事件」

3. **HomeViewModel 收到事件**

    * 立即更新 `HomeScreen`（顯示推播內容）
    * 從 url 解析 `newsId`
    * `delay(1000)`（UX 緩衝）
    * 發送一次性 Navigation Event

4. **HomeNavigation 接收事件**

    * 使用 **Type-safe Navigation** 導向 `DetailScreen(newsId)`

---

## 專案架構

```text
com.alex.yang.fcmcompose
├── core/
│   ├── navigation/
│   │   ├── AppNavGraph.kt
│   │   └── AppRoute.kt
│   └── notification/
│       ├── NotificationChannelInitializer.kt
│       └── NotificationChannels.kt
│
└── feature/
    ├── detail/
    │   └── presentation/
    │       ├── navigation/
    │       │   └── DetailNavigation.kt
    │       └── DetailScreen.kt
    │
    ├── home/
    │   └── presentation/
    │       ├── component/
    │       │   └── RequestPostNotificationsPermissionOnce.kt
    │       ├── navigation/
    │       │   └── HomeNavigation.kt
    │       ├── HomeScreen.kt
    │       └── HomeViewModel.kt
    │
    └── push/
        ├── data/
        │   ├── local/
        │   │   └── PushPrefs.kt
        │   └── repository/
        │       └── FcmTokenRepositoryImpl.kt
        │
        ├── domain/
        │   ├── model/
        │   │   ├── PushContent.kt
        │   │   └── PushIntentKeys.kt
        │   └── repository/
        │       └── FcmTokenRepository.kt
        │
        ├── presentation/
        │   ├── di/
        │   │   └── PushModule.kt
        │   └── PushNotificationPresenter.kt
        │
        ├── util/
        │   ├── AppForegroundTracker.kt
        │   ├── NewsIdExtractor.kt
        │   ├── PushEventBus.kt
        │   └── PushIntentParser.kt
        │
        └── FcmService.kt

```

---

## Navigation（Type-safe）

本專案使用 **Navigation Compose + Kotlin Serialization** 的 type-safe route 寫法，避免 route string 與參數拼接。

```kotlin
@Serializable
sealed interface AppRoute {
    @Serializable
    data object Home : AppRoute

    @Serializable
    data class Detail(val id: String) : AppRoute
}
```

### 導頁

```kotlin
navController.navigate(AppRoute.Detail(newsId))
```

### 取參數

```kotlin
val args = backStackEntry.toRoute<AppRoute.Detail>()
val newsId = args.id
```

---

## 架構設計說明

### 推播點擊事件的責任切分

* **MainActivity（ui）**

    * 只處理 Android 入口：`onCreate / onNewIntent`
    * 解析 Intent（透過 `PushIntentParser`）
    * 發送事件到 `PushEventBus`
    * **不直接持有 HomeViewModel**（避免 scope 分裂與狀態不一致）

* **HomeViewModel（feature/home/presentation）**

    * collect `PushEventBus` 事件
    * 更新 `UiState` 讓 HomeScreen 顯示推播內容
    * 解析 url → `newsId`
    * `delay(1000)` 後發出一次性 navigation event

* **HomeNavigation（feature/home/presentation/navigation）**

    * collect navigation event
    * 透過 type-safe route 導航到 `DetailScreen`

因此本專案使用 `PushEventBus (SharedFlow)` 作為跨層橋樑：

```text
MainActivity (Intent) → PushIntentParser → PushEventBus → HomeViewModel → UiState / NavEvent
```

---

## ⏱ 推播點擊節奏控制

```kotlin
pushEventBus.events.collect { content ->
    onPushOpened(content)       // Home 先顯示
    val newsId = extract(content)
    delay(1000)
    emit(ToDetail(newsId))      // 再導頁
}
```

### 為什麼 delay？

* 使用者能「看到推播內容」
* 避免畫面瞬間跳轉造成困惑
* 實務 UX 常見於新聞 / 內容型 App

---

## ⚙️ Activity 設定（避免重建）

### AndroidManifest

```xml
<activity
    android:name=".MainActivity"
    android:launchMode="singleTop"
    android:exported="true" />
```

### Notification Intent flags

```kotlin
Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
```

✔ 點通知不會重建 Activity
✔ 一律走 `onNewIntent()`

---

## 🧪 測試資料（FCM HTTP v1 payload）

以下是本專案用來測試 FCM 測試資料（`data.url` 會被解析出 `newsId = 9208222`）：

```json
{
  "message": {
    "token": "dSF_27TmRJmWvM2NzVo7YL:APA91bGY3dUF6cX5mfBwmP8e1aZygOyZsslSwR8pE2oSZiEXLgzDyFZVsdV3JlYNqyUX_8s-VuZqOOUR0noofBN2PRlk2xwB6k7WqrxeTLzVW65xpQblR4E",
    "data": {
      "title": "不用健身器材也能練肌力？",
      "body": "專家解析自重訓練如何有效強化全身",
      "url": "https://health.udn.com/health/story/6033/9208222?from=udn_indexrecommend_ch1005"
    }
  }
}
```

### 預期結果（驗收標準）

* App 前景／背景：皆顯示系統通知（Notification）。
* **僅在點擊通知後**：

    1. HomeScreen 先顯示 `title/body/url`（PushContent）
    2. 解析 url → `newsId=9208222`
    3. `delay(1000)` 後以 type-safe route 導航到 `DetailScreen(id=9208222)` 並顯示 `newsId`

---

## 🔐 Android 13+ 通知權限

使用 Compose 官方建議方式：

* `rememberLauncherForActivityResult`
* 僅在 Android 13+ 請求
* 避免 recomposition 重複彈窗

---

## 🧪 適用場景

* 新聞 / 媒體 App
* 內容推薦 / 推播導讀
* 影音 / 文章 Detail 導頁
* 需要「點通知才導頁」的產品

---

## 🏁 總結

這個專案示範了一套：

* **可維護**（責任清楚）
* **可擴充**（Type-safe Navigation）
* **符合實務 UX**（Home → Detail 節奏）
* **Production-ready** 的 FCM × Compose 架構

非常適合直接作為實際產品或技術範例專案使用。

---
## Author

**Alex Yang**  
Android Engineer
🌐 [github.com/m9939418](https://github.com/m9939418)
