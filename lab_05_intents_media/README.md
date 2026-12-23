# Лабораторная работа 5: Неявные интенты, FileProvider, Bitmap и Локализация

## Изученные концепции (BNR Гл. 15–18)
1. **Неявные интенты (`ACTION_SEND`, `ACTION_PICK`, `ACTION_IMAGE_CAPTURE`):** делегирование задач системным приложениям и предварительная проверка `PackageManager.resolveActivity`.
2. **Безопасный обмен файлами (`FileProvider`):** точечная выдача и отзыв `FLAG_GRANT_WRITE_URI_PERMISSION` для приложения камеры.
3. **Оптимизация памяти (`PictureUtils.getScaledBitmap`):** двухпроходное декодирование (`inJustDecodeBounds` + `inSampleSize`) для загрузки полноразмерных снимков.
4. **Локализация и доступность:** ресурсные квалификаторы (`values-es`) и атрибуты `contentDescription` для `TalkBack`.
