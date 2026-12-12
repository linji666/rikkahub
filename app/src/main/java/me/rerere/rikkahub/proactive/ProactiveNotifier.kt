package me.rerere.rikkahub.proactive

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import me.rerere.rikkahub.RouteActivity

const val PROACTIVE_NOTIFICATION_CHANNEL_ID = "proactive_message"
private const val PROACTIVE_NOTIFICATION_ID = 8101

object ProactiveNotifier {
    fun ensureChannel(context: Context) {
        val manager = NotificationManagerCompat.from(context)
        val channel = NotificationChannelCompat
            .Builder(PROACTIVE_NOTIFICATION_CHANNEL_ID, NotificationManagerCompat.IMPORTANCE_HIGH)
            .setName("主动消息")
            .setDescription("到点自己走过来找你")
            .build()
        manager.createNotificationChannel(channel)
    }

    fun notify(context: Context, title: String, body: String) {
        ensureChannel(context)
        val manager = NotificationManagerCompat.from(context)
        val intent = Intent(context, RouteActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pending = PendingIntent.getActivity(
            context, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val notification = NotificationCompat.Builder(context, PROACTIVE_NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pending)
            .build()
        try {
            manager.notify(PROACTIVE_NOTIFICATION_ID, notification)
        } catch (_: SecurityException) {
        }
    }
}
