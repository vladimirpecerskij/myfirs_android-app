package com.bignerdranch.android.concurrency

import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit

/**
 * Утилита безопасного выполнения операций из O'Reilly (гл. 5):
 * централизует try/catch и передачу результата в UI-обработчики.
 */
object Safely {
    inline fun <T> handle(
        action: () -> T,
        onSuccess: (T) -> Unit,
        onError: (Exception) -> Unit
    ) {
        try {
            val result = action()
            onSuccess(result)
        } catch (e: Exception) {
            onError(e)
        }
    }
}

/**
 * Периодический фоновый воркер WorkManager (BNR гл. 27):
 * выполняется раз в 15 минут только при наличии безлимитной сети (Wi-Fi).
 */
class PollWorker(context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    override fun doWork(): Result {
        // Фоновая проверка обновлений на сервере
        return Result.success()
    }

    companion object {
        private const val POLL_WORK_NAME = "PeriodicPollWork"

        fun schedulePeriodicPoll(context: Context) {
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.UNMETERED)
                .build()

            val periodicRequest = PeriodicWorkRequestBuilder<PollWorker>(15, TimeUnit.MINUTES)
                .setConstraints(constraints)
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                POLL_WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                periodicRequest
            )
        }
    }
}
