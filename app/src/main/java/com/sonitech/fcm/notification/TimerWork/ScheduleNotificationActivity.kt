package com.sonitech.fcm.notification.TimerWork

import android.content.Intent
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.firestore.FirebaseFirestore
import com.sonitech.fcm.notification.R
import com.sonitech.fcm.notification.activity.CreateNotificationActivity
import com.sonitech.fcm.notification.activity.CustomNotificationActivity
import com.sonitech.fcm.notification.adapter.NotificationAdapter
import com.sonitech.fcm.notification.adapter.ScheduleNotificationAdapter
import com.sonitech.fcm.notification.databinding.ActivityScheduleNotificationBinding
import com.sonitech.fcm.notification.dialog.ProgressDialog
import com.sonitech.fcm.notification.model.NotificationModel
import com.sonitech.fcm.notification.model.ScheduleNotificationModel
import java.util.ArrayList

class ScheduleNotificationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityScheduleNotificationBinding
    private lateinit var adapter: ScheduleNotificationAdapter
    private val notifications = ArrayList<ScheduleNotificationModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityScheduleNotificationBinding.inflate(layoutInflater)
        setContentView(binding.root)


        setListener()

        setupRecyclerView()
        fetchNotifications()
    }

//    fun storeAppsData() {
//        // Reference to Firestore collection
//        val db = FirebaseFirestore.getInstance()
//        val appsCollection = db.collection("apps")
//
//        AppConstants.appList.forEach { app ->
//
//            appsCollection.add(app)
//                .addOnSuccessListener {
//                }
//                .addOnFailureListener { e ->
//                }
//        }
//    }

    private fun setListener() {
        binding.addBtn.setOnClickListener {
            startActivity(
                Intent(
                    this@ScheduleNotificationActivity,
                    CreateScheduleNotificationActivity::class.java
                )
            )
        }
    }

    private fun setupRecyclerView() {
        adapter = ScheduleNotificationAdapter(this@ScheduleNotificationActivity,notifications)
        binding.recyclerViewNotifications.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewNotifications.adapter = adapter
    }

    //    private fun fetchNotifications() {
//        val db = FirebaseFirestore.getInstance()
//
//        db.collection("app_notifications")
//            .get()
//            .addOnSuccessListener { result ->
//                val fetchedNotifications = result.toObjects<NotificationModel>()
//                notifications.clear()
//                notifications.addAll(fetchedNotifications)
//                adapter.notifyDataSetChanged()
//            }
//            .addOnFailureListener { e ->
//                println("Error fetching notifications: $e")
//            }
//    }
    private fun fetchNotifications() {
        ProgressDialog.getInstance(this@ScheduleNotificationActivity).showProgressDialog()

        val db = FirebaseFirestore.getInstance()
        db.collection("schedule_notification")
            .addSnapshotListener { snapshot, e ->


                if (e != null) {
                    println("Error fetching notifications: $e")
                    return@addSnapshotListener
                }

                if (snapshot != null && !snapshot.isEmpty) {
                    val fetchedNotifications = snapshot.toObjects(ScheduleNotificationModel::class.java)
                    notifications.clear()
                    notifications.addAll(fetchedNotifications)
                    adapter.notifyDataSetChanged()
                }

                ProgressDialog.getInstance(this@ScheduleNotificationActivity).dismissProgressDialog()

            }
    }

}