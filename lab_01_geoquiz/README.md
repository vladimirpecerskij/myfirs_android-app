# Лабораторная работа 1: GeoQuiz (MVC, Жизненный цикл, ViewModel и SavedInstanceState)

## Изученные концепции (BNR Гл. 1–7, O'Reilly Гл. 1–2)
1. **Разделение ответственности (MVC + MVVM):** модель данных `Question` отделена от UI, а состояние переживает поворот экрана внутри `QuizViewModel`.
2. **Устойчивость к завершению процесса ОС:** сохранение `currentIndex` и `remainingHints` в `Bundle` через `onSaveInstanceState(Bundle)` и восстановление в `onCreate(Bundle?)`.
3. **Обратная совместимость SDK:** проверка `Build.VERSION.SDK_INT >= Build.VERSION_CODES.M` перед вызовом `ActivityOptions.makeClipRevealAnimation(...)`.
4. **Выполненные упражнения:** добавлена кнопка возврата `PREV`, отслеживание читерства по каждому отдельному вопросу и лимит из 3 подсказок.
