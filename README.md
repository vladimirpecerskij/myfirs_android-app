# Android Development Labs (Kotlin)

[![Kotlin Unit Tests CI](https://github.commyfirs_android-app/actions/workflows/kotlin-ci.yml/badge.svg)](https://github.commyfirs_android-app/actions/workflows/kotlin-ci.yml)

Практические лабораторные работы по нативной Android-разработке на **Kotlin** на базе книг:
1. *«Android. Программирование для профессионалов»* (Big Nerd Ranch Guide, 4-е изд.)
2. *«Нативная разработка мобильных приложений. Перекрестный справочник»* (O'Reilly)

## Требования к окружению
- **Android Studio** (Ladybug / Hedgehog или новее) и **JDK 17+**
- **Android SDK:** `minSdk = 21` (Android 5.0), `targetSdk = 34+`
- **Стек:** Kotlin, AndroidX / Jetpack (`ViewModel`, `LiveData`, `Room`, `WorkManager`), `Retrofit`, `Gson`, `JUnit 4`

## Инструкция по запуску и проверке
1. **Клонирование репозитория:**
   `git clone https://github.com`
2. **Интеграция в проект Android Studio:**
   Создайте проект с шаблоном *Empty Views Activity* (Kotlin, API 21+) и скопируйте нужные модули из папок `lab_01_*` — `lab_07_*` в директорию `app/src/main/` (а тесты — в `app/src/test/`).
3. **Запуск модульных тестов из терминала:**
   `./gradlew testDebugUnitTest`

## Содержание лабораторных работ
- **`lab_01_geoquiz/`** — `Activity`, MVC, жизненный цикл, `ViewModel` и `onSaveInstanceState`.
- **`lab_02_criminal_list/`** — UI-фрагменты, `FragmentManager`, `RecyclerView` (`DiffUtil`) и `ConstraintLayout`.
- **`lab_03_persistence/`** — База данных `Room` (`Entity`, `DAO`, `TypeConverters`, `Migration 1->2`) и потоки `InputStream`/`OutputStream`.
- **`lab_04_concurrency/`** — Фоновые потоки (`Executor`, `WorkManager`) и реактивный `LiveData` (`switchMap`).
- **`lab_05_intents_media/`** — Неявные интенты, `FileProvider`, масштабирование `Bitmap` (`inSampleSize`) и локализация (`values-es`).
- **`lab_06_networking_events/`** — Сетевой клиент `Retrofit` + `Gson`, локальная шина событий и `BroadcastReceiver`.
- **`lab_07_testing_custom_view/`** — Кастомный `View` с обработкой касаний (`onTouchEvent`, `onDraw`) и тесты `JUnit 4`.
