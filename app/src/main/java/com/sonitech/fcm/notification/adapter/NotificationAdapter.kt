package com.sonitech.fcm.notification.adapter


import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.firebase.firestore.FirebaseFirestore
import com.sonitech.fcm.notification.activity.EditNotificationActivity
import com.sonitech.fcm.notification.activity.ListOfAppsActivity
import com.sonitech.fcm.notification.databinding.ItemDesignNotificationBinding
import com.sonitech.fcm.notification.dialog.ProgressDialog
import com.sonitech.fcm.notification.model.NotificationModel

class NotificationAdapter(
    private val con:Context,
    private val notifications: ArrayList<NotificationModel>
) : RecyclerView.Adapter<NotificationAdapter.NotificationViewHolder>() {

    inner class NotificationViewHolder(private val binding: ItemDesignNotificationBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(notification: NotificationModel, position: Int) {
            // Bind data to UI components
            binding.titleTV.text = notification.title
            binding.shoertDesTV.text = notification.shortDesc
            binding.appUrlTV.text = notification.appUrl
            binding.crossTitleTV.text = notification.crossAppTitle

            // Load image using Glide
            Glide.with(binding.notificationIconIV.context)
                .load(notification.icon)
                .into(binding.notificationIconIV)
            Glide.with(binding.notificationFeatureIV.context)
                .load(notification.feature)
                .into(binding.notificationFeatureIV)

            Glide.with(binding.crossIconIV.context)
                .load(notification.crossAppIcon)
                .into(binding.crossIconIV)

            binding.deleteBtn.setOnClickListener {
                deleteNotification(notification,position)
            }
            binding.sendBtn.setOnClickListener {
                navigateToDetailScreen(notification)
            }
            binding.editBtn.setOnClickListener {
                navigateToEditScreen(notification)
            }
            binding.crossCL.setOnClickListener {
                openPlayStore(con,notification.appUrl)
            }
        }


        private fun openPlayStore(context: Context, playStoreUrl: String) {
            try {
                val intent = Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse(playStoreUrl)
                }
                if (intent.resolveActivity(context.packageManager) != null) {
                    context.startActivity(intent)
                } else {
                    println("No application found to handle the intent")
                }
            } catch (e: Exception) {
                println("Error opening Play Store: ${e.message}")
            }
        }
        private fun deleteNotification(notification: NotificationModel, position: Int) {

            ProgressDialog.getInstance(con as Activity).showProgressDialog()

            val db = FirebaseFirestore.getInstance()

            db.collection("app_notifications")
                .whereEqualTo("title", notification.title) // Adjust based on unique field
                .get()
                .addOnSuccessListener { querySnapshot ->
                    for (document in querySnapshot.documents) {
                        ProgressDialog.getInstance(con as Activity).dismissProgressDialog()

                        db.collection("app_notifications").document(document.id)
                            .delete()
                            .addOnSuccessListener {
                                // Remove from the list and notify adapter
                                notifications.remove(notification)
                                notifyItemRemoved(position)
                                Toast.makeText(
                                    binding.root.context,
                                    "Notification deleted",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                            .addOnFailureListener { e ->
                                Toast.makeText(
                                    binding.root.context,
                                    "Failed to delete: $e",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                    }
                }
                .addOnFailureListener { e ->
                    Toast.makeText(binding.root.context, "Error finding notification: $e", Toast.LENGTH_SHORT).show()
                }
        }

        private fun navigateToDetailScreen(notification: NotificationModel) {
            val context = binding.root.context
            val intent = Intent(context, ListOfAppsActivity::class.java)
            intent.putExtra("notification", notification)
            context.startActivity(intent)
        }

        private fun navigateToEditScreen(notification: NotificationModel) {
            val context = binding.root.context
            val intent = Intent(context, EditNotificationActivity::class.java)
            intent.putExtra("notification", notification)
            context.startActivity(intent)
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
        val binding = ItemDesignNotificationBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return NotificationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        holder.bind(notifications[position],position)
    }

    override fun getItemCount(): Int = notifications.size
}