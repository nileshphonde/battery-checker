package com.example.batterychecker

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.RingtoneManager
import android.os.BatteryManager
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

//    private lateinit var batteryReceiver: BatteryReceiver
    private lateinit var tvBattery: TextView
    private var notified = false


    private val batteryReceiver = object : BroadcastReceiver() {

        override fun onReceive(context: Context, intent: Intent) {

            val level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
            val scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
            val batteryPct = (level * 100 / scale.toFloat()).toInt()

            // 🔹 THIS IS THE ONLY NEW LINE THAT MATTERS
            tvBattery.text = "Battery: $batteryPct%"

            // keep your existing 99% notification logic here

            // 🔔 NOTIFICATION AT 99%
            if ((batteryPct >= 80) && !notified) {
                sendNotification()
                notified = true
            }

            // Reset when unplugged
            val status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1)
            val isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                    status == BatteryManager.BATTERY_STATUS_FULL

            if (!isCharging) {
                notified = false
            }
        }
    }

    private fun sendNotification() {

        val notificationSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

        val notification = NotificationCompat.Builder(this, NotificationUtil.CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_charging)
            .setContentTitle("Battery Alert")
            .setContentText("Battery reached 99%. Please unplug charger.")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setSound(notificationSoundUri)
            .build()

        NotificationManagerCompat.from(this).notify(1001, notification)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        NotificationUtil.createChannel(this)

        tvBattery = findViewById(R.id.tvBattery)

        registerReceiver(
            batteryReceiver,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        )

        // Create notification channel
//        NotificationHelper.createNotificationChannel(this)

//        // Register battery receiver
//        batteryReceiver = BatteryReceiver()
//        val intentFilter = IntentFilter(Intent.ACTION_BATTERY_CHANGED)
//        registerReceiver(batteryReceiver, intentFilter)
    }

    override fun onStart() {
        super.onStart()

    }

    override fun onStop() {
        super.onStop()
//        unregisterReceiver(batteryReceiver)
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(batteryReceiver)
    }
}