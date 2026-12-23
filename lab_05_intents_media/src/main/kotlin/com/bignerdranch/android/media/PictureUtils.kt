package com.bignerdranch.android.media

import android.app.Activity
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Point
import kotlin.math.roundToInt

/**
 * Модуль 5 (BNR гл. 16): Эффективное масштабирование растровых изображений (Bitmap)
 * через inSampleSize для предотвращения OutOfMemoryError при загрузке фото с камеры.
 */
object PictureUtils {

    fun getScaledBitmap(path: String, activity: Activity): Bitmap {
        val size = Point()
        @Suppress("DEPRECATION")
        activity.windowManager.defaultDisplay.getSize(size)
        return getScaledBitmap(path, size.x, size.y)
    }

    fun getScaledBitmap(path: String, destWidth: Int, destHeight: Int): Bitmap {
        // 1. Читаем только габариты файла без загрузки пикселей в RAM
        var options = BitmapFactory.Options().apply {
            inJustDecodeBounds = true
        }
        BitmapFactory.decodeFile(path, options)

        val srcWidth = options.outWidth.toFloat()
        val srcHeight = options.outHeight.toFloat()

        // 2. Вычисляем коэффициент уменьшения (inSampleSize)
        var inSampleSize = 1
        if (srcHeight > destHeight || srcWidth > destWidth) {
            val heightScale = srcHeight / destHeight
            val widthScale = srcWidth / destWidth
            val sampleScale = maxOf(heightScale, widthScale)
            inSampleSize = sampleScale.roundToInt()
        }

        // 3. Декодируем уменьшенную версию изображения
        options = BitmapFactory.Options().apply {
            this.inSampleSize = inSampleSize
        }
        return BitmapFactory.decodeFile(path, options)
    }
}
