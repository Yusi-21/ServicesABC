package com.mirea.servicesabc.task7

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import kotlinx.coroutines.*

class RandomNumberService : Service() {

    private val binder = RandomNumberBinder()
    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var generateJob: Job? = null
    private var listeners = mutableListOf<(Int) -> Unit>()

    inner class RandomNumberBinder : Binder() {
        fun getService(): RandomNumberService = this@RandomNumberService

        fun setOnNumberUpdateListener(listener: (Int) -> Unit) {
            listeners.add(listener)
        }
    }

    override fun onCreate() {
        super.onCreate()
        startGeneratingNumbers()
    }

    private fun startGeneratingNumbers() {
        generateJob = serviceScope.launch {
            while (isActive) {
                val randomNumber = (0..100).random()

                withContext(Dispatchers.Main) {
                    listeners.forEach { it.invoke(randomNumber) }
                }

                delay(1000)
            }
        }
    }

    override fun onBind(intent: Intent?): IBinder = binder

    override fun onUnbind(intent: Intent?): Boolean {
        listeners.clear()
        return super.onUnbind(intent)
    }

    override fun onDestroy() {
        super.onDestroy()
        generateJob?.cancel()
        serviceScope.cancel()
        listeners.clear()
    }
}