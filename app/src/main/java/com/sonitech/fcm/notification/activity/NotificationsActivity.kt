package com.sonitech.fcm.notification.activity

import android.Manifest
import android.app.ActivityManager
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.firestore.FirebaseFirestore
import com.sonitech.fcm.notification.adapter.NotificationAdapter
import com.sonitech.fcm.notification.databinding.ActivityNotificationsBinding
import com.sonitech.fcm.notification.model.NotificationModel
import com.google.firebase.firestore.ktx.toObjects
import com.sonitech.fcm.notification.TimerWork.FirestoreService
import com.sonitech.fcm.notification.TimerWork.ScheduleNotificationActivity
import com.sonitech.fcm.notification.dialog.ProgressDialog
import com.sonitech.fcm.notification.util.AppConstants
import java.util.ArrayList

class NotificationsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNotificationsBinding
    private lateinit var adapter: NotificationAdapter
    private val notifications = ArrayList<NotificationModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityNotificationsBinding.inflate(layoutInflater)
        setContentView(binding.root)

       // askNotificationPermission()

        setListener()

        setupRecyclerView()
        fetchNotifications()
    }
    private fun isServiceRunning(serviceClass: Class<*>): Boolean {
        val manager = getSystemService(ACTIVITY_SERVICE) as ActivityManager
        for (service in manager.getRunningServices(Int.MAX_VALUE)) {
            if (serviceClass.name == service.service.className) {
                return true
            }
        }
        return false
    }
    private fun askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                == PackageManager.PERMISSION_GRANTED) {

                // Check if the service is already running
                if (!isServiceRunning(FirestoreService::class.java)) {
                    showStartServiceDialog()
                } else {
                    Log.d("ServiceStart", "FirestoreService is already running. No need to start.")
                }
            } else {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        } else {
            // Check if the service is already running
            if (!isServiceRunning(FirestoreService::class.java)) {
                showStartServiceDialog()
            } else {
                Log.d("ServiceStart", "FirestoreService is already running. No need to start.")
            }
        }
    }
    private val requestPermissionLauncher: ActivityResultLauncher<String> =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                if (!isServiceRunning(FirestoreService::class.java)) {
                    showStartServiceDialog()
                } else {
                    Log.d("ServiceStart", "FirestoreService is already running. No need to start.")
                }


            }
        }


    private fun showStartServiceDialog() {
        val editText = EditText(this)
        editText.hint = "Enter code"

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(50, 40, 50, 10)
        layout.addView(editText)

        AlertDialog.Builder(this)
            .setTitle("Start Service")
            .setMessage("Enter the secret code to start the notification service.")
            .setView(layout)
            .setPositiveButton("Start") { _, _ ->
                val inputText = editText.text.toString().trim()

                if (inputText == "adminSM") {
                    if (!isServiceRunning(FirestoreService::class.java)) {
                        Log.d("ServiceStart", "Starting FirestoreService...")
                        val serviceIntent = Intent(this, FirestoreService::class.java)

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            startForegroundService(serviceIntent)
                        } else {
                            startService(serviceIntent)
                        }
                        Toast.makeText(this, "Service Started", Toast.LENGTH_SHORT).show()
                    } else {
                        Log.d("ServiceStart", "FirestoreService is already running.")
                        Toast.makeText(this, "Service is already running", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, "Incorrect code!", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun setListener() {
        binding.addBtn.setOnClickListener {
            startActivity(
                Intent(
                    this@NotificationsActivity,
                    CreateNotificationActivity::class.java
                )
            )
        }
        binding.createCustomBtn.setOnClickListener {
            startActivity(
                Intent(
                    this@NotificationsActivity,
                    CustomNotificationActivity::class.java
                )
            )
        }
//        binding.createScheduleBtn.setOnClickListener {
//            startActivity(
//                Intent(
//                    this@NotificationsActivity,
//                    ScheduleNotificationActivity::class.java
//                )
//            )
//        }
    }

    private fun setupRecyclerView() {
        adapter = NotificationAdapter(this@NotificationsActivity,notifications)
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
        ProgressDialog.getInstance(this@NotificationsActivity).showProgressDialog()

        val db = FirebaseFirestore.getInstance()
        db.collection("app_notifications")
            .addSnapshotListener { snapshot, e ->


                if (e != null) {
                    println("Error fetching notifications: $e")
                    return@addSnapshotListener
                }

                if (snapshot != null && !snapshot.isEmpty) {
                    val fetchedNotifications = snapshot.toObjects(NotificationModel::class.java)
                    notifications.clear()
                    notifications.addAll(fetchedNotifications)
                    adapter.notifyDataSetChanged()
                }

                ProgressDialog.getInstance(this@NotificationsActivity).dismissProgressDialog()

            }
    }

}