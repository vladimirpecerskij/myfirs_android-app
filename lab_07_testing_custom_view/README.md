# Лабораторная работа 7: Модульное тестирование (JUnit) и Пользовательские View

## Изученные концепции (BNR Гл. 20, 30; O'Reilly Гл. 3–4, 14)
1. **Кастомный компонент `BoxDrawingView`:** обработка событий касания `MotionEvent` (`ACTION_DOWN`, `ACTION_MOVE`, `ACTION_UP`), рендеринг на `Canvas` в `onDraw()` и сохранение состояния в `Parcelable`/`Bundle` при повороте экрана.
2. **Изолированное модульное тестирование (`SoundViewModelTest`):** проверка MVVM-слоя на JVM без запуска эмулятора с помощью `FakeAudioEngine` и JUnit 4.
