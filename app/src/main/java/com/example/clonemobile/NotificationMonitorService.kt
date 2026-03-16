package com.example.clonemobile

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log

class NotificationMonitorService : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        super.onNotificationPosted(sbn)
        val packageName = sbn?.packageName
        val title = sbn?.notification?.extras?.getString("android.title")
        Log.d("NotificationMonitor", "Notification received from: $packageName, Title: $title")
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        super.onNotificationRemoved(sbn)
        Log.d("NotificationMonitor", "Notification removed from: ${sbn?.packageName}")
    }
}
