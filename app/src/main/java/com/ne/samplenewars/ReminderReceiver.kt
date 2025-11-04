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
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

/*
  Roman Urdu:
  Ye receiver AlarmManager ke trigger hone par chalti hai.
  Ye notification bhejta hai jisme medicine ka naam hota hai.
*/

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val medicineName = intent.getStringExtra("medicineName") ?: "Your Medicine"
        val message = "Time to take your $medicineName 💊"

        val channelId = "MEDICINE_REMINDER_CHANNEL"
        Log.d("REMINDER", "Broadcast received ✅")

        // Channel create karte hain Android 8+ ke liye
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Medicine Reminder",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Reminds user to take medicine"
                enableLights(true)
                lightColor = Color.RED
            }
            val manager = context.getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel)
        }

        // Notification create karte hain
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.bottle_icon)
            .setContentTitle("Medicine Reminder 💊")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        // Yahan 'context' ka use karo, 'this' nahi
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
/*
🔍 Summary (Roman Urdu):

Manifest me android:exported="true" rakho.

setExactAndAllowWhileIdle() use karo.

Receiver me Log.d laga ke confirm karo ke broadcast mil raha hai.

(Optional) Har alarm ke baad agla schedule karo for weekly repeat.

Ye changes karne ke baad alarm exact time pe fire karega aur notification properly dikhayega.*/
