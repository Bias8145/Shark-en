package com.shark.kty

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat

/**
 * Live root-activity notification: ongoing with a chronometer and
 * indeterminate progress while rooting runs, then replaced in place by a
 * result notification that dismisses itself after 10 seconds.
 * Silently skipped when POST_NOTIFICATIONS is not granted (API 33+).
 */
object RootActivityNotifier {
    private const val CHANNEL_ID = "selach_root_activity"
    private const val NOTIFICATION_ID = 98261

    fun start(context: Context, startedAtMs: Long) {
        if (!canPost(context)) return
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_stat_falcate)
            .setContentTitle("Shark-en")
            .setContentText(context.getString(R.string.root_activity_running))
            .setColor(0xFF007AFF.toInt())
            .setCategory(NotificationCompat.CATEGORY_PROGRESS)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setWhen(startedAtMs)
            .setShowWhen(true)
            .setUsesChronometer(true)
            .setProgress(0, 0, true)
            .setContentIntent(openAppIntent(context))
            .build()
        notify(context, notification)
    }

    fun finish(context: Context, success: Boolean) {
        if (!canPost(context)) return
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_stat_falcate)
            .setContentTitle("Shark-en")
            .setContentText(
                context.getString(
                    if (success) R.string.root_activity_success
                    else R.string.root_activity_failed
                )
            )
            .setColor(0xFF007AFF.toInt())
            .setCategory(NotificationCompat.CATEGORY_STATUS)
            .setOngoing(false)
            .setAutoCancel(true)
            .setUsesChronometer(false)
            .setProgress(0, 0, false)
            .setTimeoutAfter(10_000)
            .setContentIntent(openAppIntent(context))
            .build()
        notify(context, notification)
    }

    private fun canPost(context: Context): Boolean =
        Build.VERSION.SDK_INT < 33 ||
            context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) ==
            PackageManager.PERMISSION_GRANTED

    private fun openAppIntent(context: Context): PendingIntent =
        PendingIntent.getActivity(
            context,
            NOTIFICATION_ID,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

    private fun notify(context: Context, notification: android.app.Notification) {
        val manager = context.getSystemService(NotificationManager::class.java) ?: return
        if (manager.getNotificationChannel(CHANNEL_ID) == null) {
            manager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL_ID,
                    "Shark-en root activity",
                    NotificationManager.IMPORTANCE_LOW
                ).apply { setShowBadge(false) }
            )
        }
        runCatching { manager.notify(NOTIFICATION_ID, notification) }
    }
}
