package me.rerere.rikkahub.proactive

import android.content.Context
import android.util.Log
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object ProactiveScheduler {
    private const val TAG = "ProactiveScheduler"
    private const val WORK_NAME = "proactive_message"

    fun ensureScheduled(context: Context) {
        runCatching {
            val minutes = ProactiveSettings.intervalMinutes(context).coerceAtLeast(15L)
            val request = PeriodicWorkRequestBuilder<ProactiveWorker>(minutes, TimeUnit.MINUTES)
                .build()
            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                WORK_NAME,
                ExistingPeriodicWorkPolicy.UPDATE,
                request,
            )
            Log.i(TAG, "ensureScheduled: every $minutes min")
        }.onFailure {
            Log.e(TAG, "ensureScheduled failed", it)
        }
    }
}
