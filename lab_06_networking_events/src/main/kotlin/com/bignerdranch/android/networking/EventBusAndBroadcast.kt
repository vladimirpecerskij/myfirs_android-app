package com.bignerdranch.android.networking

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * Модуль 6 (O'Reilly гл. 5; BNR гл. 28): Потокобезопасная шина событий (Pub/Sub)
 * со слабой связностью и обязательной отпиской для защиты от утечек памяти.
 */
object AppEventBus {
    private val listeners = mutableMapOf<String, MutableList<(Any?) -> Unit>>()

    @Synchronized
    fun subscribe(topic: String, listener: (Any?) -> Unit) {
        listeners.getOrPut(topic) { mutableListOf() }.add(listener)
    }

    @Synchronized
    fun unsubscribe(topic: String, listener: (Any?) -> Unit) {
        listeners[topic]?.remove(listener)
    }

    @Synchronized
    fun publish(topic: String, payload: Any? = null) {
        listeners[topic]?.toList()?.forEach { it(payload) }
    }
}

/**
 * Динамический приёмник упорядоченной рассылки (BNR гл. 28):
 * регистрируется в onStart() и отменяется в onStop(). Если приложение на переднем плане,
 * гасит фоновое системное уведомление через resultCode = Activity.RESULT_CANCELED.
 */
class ForegroundNotificationSuppressor : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        resultCode = Activity.RESULT_CANCELED
    }
}
