package me.rerere.rikkahub.proactive

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class ProactiveWorker(
    context: Context,
    params: WorkerParameters,
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            if (!ProactiveSettings.isEnabled(applicationContext)) {
                return Result.success()
            }
            ProactiveNotifier.notify(
                context = applicationContext,
                title = "我在",
                body = "到点了，过来看看你在干嘛。",
            )
            Result.success()
        } catch (e: Throwable) {
            Log.e("ProactiveWorker", "doWork failed", e)
            Result.retry()
        }
    }
}
