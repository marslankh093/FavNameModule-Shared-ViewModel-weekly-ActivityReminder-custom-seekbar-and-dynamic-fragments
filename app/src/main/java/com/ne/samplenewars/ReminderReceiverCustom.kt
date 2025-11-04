package com.ne.samplenewars

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Build
import android.widget.RemoteViews
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import java.util.Locale

class ReminderReceiverCustom : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val medName = intent.getStringExtra("medicineName") ?: "Your Medicine"
        val channelId = "MEDICINE_REMINDER_CHANNEL"

        // Channel create karte hain
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Medicine Reminder",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Reminds user to take medicine"
                enableLights(true)
                lightColor = Color.MAGENTA
            }
            val manager = context.getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel)
        }

        // Custom layout create karte hain
        val customView = RemoteViews(context.packageName, R.layout.custom_reminder_notification).apply {
            setTextViewText(R.id.title_text, medName)
            setTextViewText(R.id.date_text, java.text.SimpleDateFormat("EEE, dd MMM yyyy", Locale.getDefault()).format(System.currentTimeMillis()))
            setImageViewResource(R.id.icon_pill, R.drawable.ic_pill)
        }

        // Notification build
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.bottle_icon)
            .setStyle(NotificationCompat.DecoratedCustomViewStyle())
            .setCustomContentView(customView)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        if (ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }
        NotificationManagerCompat.from(context)
            .notify(System.currentTimeMillis().toInt(), notification)
    }
}
