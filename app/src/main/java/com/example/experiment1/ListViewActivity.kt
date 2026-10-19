package com.example.experiment1

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat

/**
 * 实验三 · 1. ListView 的用法
 *
 * 用 SimpleAdapter 把「名称 + 图片」绑到自定义的列表项布局上；
 * 点击列表项时弹 Toast，并发送一条通知（图标为应用图标，标题为列表项文字）。
 */
class ListViewActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_view)

        createNotificationChannel()
        requestNotificationPermission()

        // SimpleAdapter 的数据：每个 Map 对应一行
        val data = defaultAnimals.map { mapOf("name" to it.name, "image" to it.imageRes) }
        val adapter = SimpleAdapter(
            this,
            data,
            R.layout.item_animal,
            arrayOf("name", "image"),
            intArrayOf(R.id.tvName, R.id.ivThumb),
        )

        val listView = findViewById<ListView>(R.id.listView)
        listView.adapter = adapter
        listView.setOnItemClickListener { _, _, position, _ ->
            val name = defaultAnimals[position].name
            Toast.makeText(this, name, Toast.LENGTH_SHORT).show()
            sendNotification(name)
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                getString(R.string.notification_channel_name),
                NotificationManager.IMPORTANCE_DEFAULT,
            ).apply {
                description = getString(R.string.notification_channel_desc)
            }
            getSystemService(NotificationManager::class.java)
                .createNotificationChannel(channel)
        }
    }

    /** Android 13 起发通知需要 POST_NOTIFICATIONS 运行时权限。 */
    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                REQUEST_NOTIFICATION,
            )
        }
    }

    private fun sendNotification(title: String) {
        if (!hasNotificationPermission()) return

        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(title)
            .setContentText(getString(R.string.notification_text, title))
            .setAutoCancel(true)
            .build()

        getSystemService(NotificationManager::class.java).notify(title.hashCode(), notification)
    }

    private fun hasNotificationPermission(): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) ==
            PackageManager.PERMISSION_GRANTED

    private companion object {
        const val CHANNEL_ID = "animal_click"
        const val REQUEST_NOTIFICATION = 1001
    }
}
