package com.example.batterychecker


import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.BatteryManager
import android.widget.Toast
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class BatteryReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
        val scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
        val batteryPct = level * 100 / scale.toFloat()

        val status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1)
        val isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                status == BatteryManager.BATTERY_STATUS_FULL

        // Optional Toast for debugging
        // Toast.makeText(context, "Battery: $batteryPct%, Charging: $isCharging", Toast.LENGTH_SHORT).show()

        if (batteryPct >= 99 && isCharging) {
            // Show notification
//            val builder = NotificationCompat.Builder(context, NotificationHelper.CHANNEL_ID)
//                .setSmallIcon(R.drawable.ic_launcher_foreground) // Add a battery icon in res/drawable
//                .setContentTitle("Battery Alert")
//                .setContentText("Battery reached 99%! Please unplug to protect battery health.")
//                .setPriority(NotificationCompat.PRIORITY_HIGH)
//                .setAutoCancel(true)
//
//            val notificationManager = NotificationManagerCompat.from(context)
//            notificationManager.notify(1, builder.build())
        }
    }
}
