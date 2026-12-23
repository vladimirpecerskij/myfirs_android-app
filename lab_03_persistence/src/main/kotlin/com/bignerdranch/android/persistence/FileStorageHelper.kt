package com.bignerdranch.android.persistence

import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

/**
 * Модуль 3 (O'Reilly, гл. 6): Потоковая работа с файлами через InputStream/OutputStream
 * с буферизацией и гарантированным закрытием потоков через .use {}.
 */
object FileStorageHelper {

    fun writeBytes(target: File, data: ByteArray) {
        target.parentFile?.mkdirs()
        FileOutputStream(target).use { out ->
            out.write(data)
        }
    }

    fun readText(source: File): String {
        return FileInputStream(source).use { input ->
            input.bufferedReader(Charsets.UTF_8).readText()
        }
    }

    fun copyBuffered(source: File, destination: File, bufferSize: Int = 8192) {
        destination.parentFile?.mkdirs()
        FileInputStream(source).use { input ->
            FileOutputStream(destination).use { output ->
                val buffer = ByteArray(bufferSize)
                var bytesRead: Int
                while (input.read(buffer).also { bytesRead = it } != -1) {
                    output.write(buffer, 0, bytesRead)
                }
            }
        }
    }
}
