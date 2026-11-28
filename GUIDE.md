# Composables 101 — Full Session Guide

Open each file in Android Studio. Switch to Split or Design view to see
the @Preview render live on the right side — no emulator needed.

---

## Session 1 — Compose Basics
Folder: guides/session1/

| File | Topic | Key Concepts |
|------|-------|--------------|
| 01_TextGuide.kt | Text | fontSize, fontWeight, color, fontStyle, MaterialTheme.typography |
| 02_ButtonGuide.kt | Button | Button, OutlinedButton, TextButton, onClick, enabled |
| 03_LayoutGuide.kt | Column / Row / Box | Arrangement, Alignment, Spacer, composing layouts |
| 04_ModifierGuide.kt | Modifier | padding, size, fillMaxWidth, background, clip, border, clickable |
| 05_StateGuide.kt | State | remember, mutableStateOf, rememberSaveable, recomposition |
| 06_CardGuide.kt | Card | Card, ElevatedCard, OutlinedCard, CardDefaults, clickable cards |

---

## Session 2 — Building Real Screens
Folder: guides/session2/

| File | Topic | Key Concepts |
|------|-------|--------------|
| 01_TextFieldGuide.kt | TextField | value, onValueChange, OutlinedTextField, password, keyboard types |
| 02_LazyListGuide.kt | LazyColumn / LazyRow | items {}, itemsIndexed, contentPadding, horizontal lists |
| 03_ImageGuide.kt | Image and Icon | Icon, clip, CircleShape, ContentScale, avatar pattern |
| 04_ScaffoldGuide.kt | Scaffold + TopAppBar | topBar, bottomBar, floatingActionButton, paddingValues |
| 05_NavigationGuide.kt | Navigation | State-based screen swapping, callbacks, NavController intro |

---

## Session 3 — Kotlin Language Essentials
Folder: guides/session3/

| File | Topic | Key Concepts |
|------|-------|--------------|
| 01_DataClassGuide.kt | Data Classes | data class, copy(), toString(), nested data classes, lists |
| 02_NullSafetyGuide.kt | Null Safety | ?, ?., ?:, !!, let {}, nullable vs non-nullable types |
| 03_LambdaGuide.kt | Lambdas and Functions | lambda syntax, higher-order functions, trailing lambdas, callbacks, filter/map |
| 04_WhenGuide.kt | when Expression | basic when, when as expression, ranges, sealed classes, UiState |
| 05_CoroutinesGuide.kt | Coroutines | suspend fun, launch, delay, LaunchedEffect, loading pattern |

---

## Session 4 — Architecture (MVVM)
Folder: guides/session4/

| File | Topic | Key Concepts |
|------|-------|--------------|
| 01_ViewModelGuide.kt | ViewModel | ViewModel class, viewModel(), StateFlow, collectAsStateWithLifecycle |
| 02_UiStateGuide.kt | UiState Pattern | single UiState data class, update {}, loading/success/error states |
| 03_RepositoryGuide.kt | Repository Pattern | repository class, suspend functions, try/catch, clean architecture flow |

---

## Snippet Pattern (every file)

```kotlin
// SNIPPET N - Title
// What it does and why
// Key parameters explained inline
@Composable
fun Example() { ... }

@Preview(showBackground = true)
@Composable
fun PreviewExample() = Example()
```

---

## Key Rules Summary

| Rule | Detail |
|------|--------|
| @Composable | Every UI function needs this annotation |
| Modifier order matters | padding before background is different from background before padding |
| State drives UI | Change state, Compose auto-redraws affected composables |
| remember | Keeps state alive during recomposition |
| rememberSaveable | Also survives screen rotation |
| LazyColumn for lists | Never use Column for long or dynamic lists |
| paddingValues in Scaffold | Always pass it to content or UI hides behind the top bar |
| ViewModel | Holds state and logic, survives rotation |
| Repository | Handles all data fetching, ViewModel does not care about the source |

---

## Folder Structure

```
guides/
  session1/     Compose basics
    01_TextGuide.kt
    02_ButtonGuide.kt
    03_LayoutGuide.kt
    04_ModifierGuide.kt
    05_StateGuide.kt
    06_CardGuide.kt

  session2/     Building real screens
    01_TextFieldGuide.kt
    02_LazyListGuide.kt
    03_ImageGuide.kt
    04_ScaffoldGuide.kt
    05_NavigationGuide.kt

  session3/     Kotlin language essentials
    01_DataClassGuide.kt
    02_NullSafetyGuide.kt
    03_LambdaGuide.kt
    04_WhenGuide.kt
    05_CoroutinesGuide.kt

  session4/     Architecture MVVM
    01_ViewModelGuide.kt
    02_UiStateGuide.kt
    03_RepositoryGuide.kt
```

---

## Dependency to add for Session 4

In app/build.gradle.kts add:

```kotlin
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
```
