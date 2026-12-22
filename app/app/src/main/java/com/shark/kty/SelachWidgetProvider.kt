package com.shark.kty

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

/**
 * Home-screen widget: Shark-en title, current status and selected root
 * manager, read from the "pyb110" preferences. Tap opens the app.
 * Status is written through [Shark-enWidgetState.update].
 */
class Shark-enWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        appWidgetIds.forEach { id ->
            appWidgetManager.updateAppWidget(id, buildViews(context))
        }
    }

    companion object {
        internal fun buildViews(context: Context): RemoteViews {
            val prefs = context.getSharedPreferences(Shark-enWidgetState.PREFS, Context.MODE_PRIVATE)
            val status = prefs.getString(Shark-enWidgetState.KEY_STATUS, null) ?: "Shark-en"
            val manager = prefs.getString(Shark-enWidgetState.KEY_MANAGER, null) ?: "—"
            val openApp = PendingIntent.getActivity(
                context,
                0,
                Intent(context, MainActivity::class.java),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            return RemoteViews(context.packageName, R.layout.widget_selach).apply {
                setTextViewText(R.id.widget_status, status)
                setTextViewText(R.id.widget_manager, manager)
                setOnClickPendingIntent(R.id.widget_root, openApp)
            }
        }
    }
}

/** Writes widget status/manager and refreshes every placed widget. */
object Shark-enWidgetState {
    internal const val PREFS = "pyb110"
    internal const val KEY_STATUS = "selach_widget_status"
    internal const val KEY_MANAGER = "selach_widget_manager"

    fun update(context: Context, status: String, manager: String) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_STATUS, status)
            .putString(KEY_MANAGER, manager)
            .apply()
        val appWidgetManager = AppWidgetManager.getInstance(context)
        val ids = appWidgetManager.getAppWidgetIds(
            ComponentName(context, Shark-enWidgetProvider::class.java)
        )
        val views = Shark-enWidgetProvider.buildViews(context)
        ids.forEach { id -> appWidgetManager.updateAppWidget(id, views) }
    }
}
