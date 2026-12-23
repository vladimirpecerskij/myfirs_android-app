package com.bignerdranch.android.concurrency

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.lifecycle.ViewModel
import java.util.UUID
import java.util.concurrent.Executor
import java.util.concurrent.Executors

data class CrimeRecord(val id: UUID, var title: String, var isSolved: Boolean)

interface CrimeDataSource {
    fun getCrime(id: UUID): LiveData<CrimeRecord?>
    fun updateCrime(crime: CrimeRecord)
}

/**
 * Шаблон Repository (BNR гл. 11–12): инкапсулирует фоновый поток Executor для операций записи
 * и возвращает реактивный LiveData для операций чтения.
 */
class CrimeRepository(
    private val dao: CrimeDataSource,
    private val executor: Executor = Executors.newSingleThreadExecutor()
) {
    fun getCrime(id: UUID): LiveData<CrimeRecord?> = dao.getCrime(id)

    fun updateCrime(crime: CrimeRecord) {
        executor.execute {
            dao.updateCrime(crime)
        }
    }
}

/**
 * ViewModel с реактивным переключением потока данных через Transformations.switchMap (BNR гл. 12).
 */
class CrimeDetailViewModel(private val repository: CrimeRepository) : ViewModel() {
    private val crimeIdLiveData = MutableLiveData<UUID>()

    val crimeLiveData: LiveData<CrimeRecord?> =
        Transformations.switchMap(crimeIdLiveData) { crimeId ->
            repository.getCrime(crimeId)
        }

    fun loadCrime(crimeId: UUID) {
        if (crimeIdLiveData.value != crimeId) {
            crimeIdLiveData.value = crimeId
        }
    }

    fun saveCrime(crime: CrimeRecord) {
        repository.updateCrime(crime)
    }
}
