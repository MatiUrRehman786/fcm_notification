package com.sonitech.fcm.notification.TimerWork

import android.app.*
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.core.app.NotificationCompat
import com.google.firebase.firestore.FirebaseFirestore
import com.sonitech.fcm.notification.api.NotificationViewModel
import com.sonitech.fcm.notification.dialog.ProgressDialog
import com.sonitech.fcm.notification.model.AppsModel
import com.sonitech.fcm.notification.model.Data
import com.sonitech.fcm.notification.model.RequestBodyModel
import com.sonitech.fcm.notification.model.ScheduleNotificationModel
import com.sonitech.fcm.notification.util.AccessToken
import com.sonitech.fcm.notification.util.AppConstants
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.Timer
import java.util.TimerTask

class FirestoreService : Service() {

    private val firestore = FirebaseFirestore.getInstance()
    private val timer = Timer()
    private lateinit var viewModel: NotificationViewModel

    override fun onCreate() {
        super.onCreate()
        viewModel= NotificationViewModel()


        startForegroundService()
        startFetchingData()

    }

    private fun startForegroundService() {
        val channelId = "FirestoreServiceChannel"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Firestore Background Service",
                NotificationManager.IMPORTANCE_HIGH
            )
            getSystemService(NotificationManager::class.java)?.createNotificationChannel(channel)
        }

//        val notification = NotificationCompat.Builder(this, channelId)
//            .setContentTitle("SoniTech ")
//            .setContentText("Live updates, no time wasted!")
//            .setSmallIcon(android.R.drawable.ic_popup_sync)
//            .build()

        val notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("SoniTech ")
            .setContentText("Live updates, no time wasted!")
            .setSmallIcon(android.R.drawable.ic_popup_sync)
            .setOngoing(true)
            .setAutoCancel(false)// Prevent user from dismissing it
            .setCategory(NotificationCompat.CATEGORY_SERVICE) // Ensures it is a service notification
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        notification.flags = Notification.FLAG_NO_CLEAR // Ensure it cannot be cleared

       // startForeground(1, notification)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(1, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC)
        } else {
            startForeground(1, notification)
        }
    }

    private fun startFetchingData() {
        timer.scheduleAtFixedRate(object : TimerTask() {
            override fun run() {
                fetchFirestoreData()
            }
        }, 0, 32000) // 32 seconds interval
    }

//    private fun fetchFirestoreData() {
//        firestore.collection("app_notifications")
//            .get()
//            .addOnSuccessListener { documents ->
//                for (document in documents) {
//                    Log.d("FirestoreService", "Fetched: ${document.data}")
//                }
//            }
//            .addOnFailureListener { e ->
//                Log.e("FirestoreService", "Error fetching Firestore", e)
//            }
//    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        val restartServiceIntent = Intent(applicationContext, FirestoreService::class.java).apply {
            setPackage(packageName)
        }
        val restartServicePendingIntent = PendingIntent.getService(
            this, 1, restartServiceIntent, PendingIntent.FLAG_IMMUTABLE
        )

        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.set(AlarmManager.ELAPSED_REALTIME_WAKEUP, System.currentTimeMillis() + 1000, restartServicePendingIntent)

        super.onTaskRemoved(rootIntent)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_STICKY
    }

    private fun fetchFirestoreData() {
        firestore.collection("schedule_notification")
            .get()
            .addOnSuccessListener { documents ->
                val appsList = documents.mapNotNull { it.toObject(ScheduleNotificationModel::class.java) }
                Log.d("FirestoreService22", "list size: ${appsList.size}}")
                sendNotificationToSelectedApps(appsList)
            }
            .addOnFailureListener { e ->
                Log.e("FirestoreService", "Error fetching Firestore", e)
            }
    }

    private fun sendNotificationToSelectedApps(appsList: List<ScheduleNotificationModel>) {
        val currentTime = getCurrentTime()

        val selectedApps = appsList.filter { app ->
            Log.d("FirestoreService22", "Current Time: $currentTime / App Time: ${app.time} / Status: ${app.status}")

            val isTimeMatch = app.time == currentTime
            val isStatusMatch = app.status == "1"

            // Both conditions must be true for the app to be selected
            isTimeMatch && isStatusMatch
        }
        if (selectedApps.isEmpty()) {
            Log.d("FirestoreService22", "No matching apps for the current time")
            return
        }

        CoroutineScope(Dispatchers.IO).launch {
            val deferredResults = selectedApps.map { app ->
                async {
                    val accessT = AccessToken()
                    val token = accessT.getAccessToken(AppConstants.appList.firstOrNull { it.title == app.json }?.json)

                    if (token.isNotEmpty()) {
                        val data = Data(
                            story_id = "story_12345",
                            icon = app.icon,
                            title = app.title,
                            short_desc = app.short_desc,
                            long_desc_ = app.long_desc_,
                            feature = app.feature,
                            app_url = app.playStoreLink
                        )

                        val requestBodyModel = RequestBodyModel(
                            topic = app.topic,
                            data = data
                        )

                        viewModel.sendNotification(requestBodyModel, token, app.projectID)
                    }
                }
            }

            deferredResults.awaitAll()
        }
    }

    private fun getCurrentTime(): String {
        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault()) // Format as 10:00 AM
        return sdf.format(Date())
    }


    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        timer.cancel()
        super.onDestroy()
    }
}
