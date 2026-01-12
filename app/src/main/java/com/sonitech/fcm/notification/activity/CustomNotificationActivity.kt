package com.sonitech.fcm.notification.activity

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.firestore.FirebaseFirestore
import com.sonitech.fcm.notification.R
import com.sonitech.fcm.notification.adapter.CustomNotificationAdapter
import com.sonitech.fcm.notification.adapter.NotificationAdapter
import com.sonitech.fcm.notification.databinding.ActivityCustomNotificationBinding
import com.sonitech.fcm.notification.dialog.ProgressDialog
import com.sonitech.fcm.notification.model.CustomNotificationModel
import com.sonitech.fcm.notification.model.NotificationModel
import java.util.ArrayList

class CustomNotificationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCustomNotificationBinding
    private lateinit var adapter: CustomNotificationAdapter
    private val notifications = ArrayList<CustomNotificationModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCustomNotificationBinding.inflate(layoutInflater)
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
                    this@CustomNotificationActivity,
                    CreateCustomNotificationActivity::class.java
                )
            )
        }
    }

    private fun setupRecyclerView() {
        adapter = CustomNotificationAdapter(this@CustomNotificationActivity,notifications)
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
        ProgressDialog.getInstance(this@CustomNotificationActivity).showProgressDialog()

        val db = FirebaseFirestore.getInstance()
        db.collection("custom_notifications")
            .addSnapshotListener { snapshot, e ->


                if (e != null) {
                    println("Error fetching notifications: $e")
                    return@addSnapshotListener
                }

                if (snapshot != null && !snapshot.isEmpty) {
                    val fetchedNotifications = snapshot.toObjects(CustomNotificationModel::class.java)
                    notifications.clear()
                    notifications.addAll(fetchedNotifications)
                    adapter.notifyDataSetChanged()
                }

                ProgressDialog.getInstance(this@CustomNotificationActivity).dismissProgressDialog()

            }
    }

}