package com.sonitech.fcm.notification.adapter


import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.firebase.firestore.FirebaseFirestore
import com.sonitech.fcm.notification.databinding.ItemDesignScheduleNotificationBinding
import com.sonitech.fcm.notification.dialog.ProgressDialog
import com.sonitech.fcm.notification.model.ScheduleNotificationModel

class ScheduleNotificationAdapter(
    private val con:Context,
    private val notifications: ArrayList<ScheduleNotificationModel>
) : RecyclerView.Adapter<ScheduleNotificationAdapter.NotificationViewHolder>() {

    inner class NotificationViewHolder(private val binding: ItemDesignScheduleNotificationBinding) :
        RecyclerView.ViewHolder(binding.root) {


        fun bind(notification: ScheduleNotificationModel, position: Int) {
            // Bind data to UI components
            binding.titleTV.text = notification.title
            binding.shoertDesTV.text = notification.short_desc

            binding.appUrlTV.text = notification.playStoreLink

            binding.crossTitleTV.text = notification.crossAppTitle
            binding.recevingTitleTV.text = notification.recevingAppTitle
            binding.recevingDesTV.text = "This app will receive notification at ${notification.time}"

            binding.notificationStatus.isChecked = notification.status=="1"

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

            Glide.with(binding.crossIconIV.context)
                .load(notification.recevingAppIcon)
                .into(binding.recevingIconIV)

            binding.deleteBtn.setOnClickListener {
                deleteNotification(notification,position)
            }
            binding.notificationStatus.setOnClickListener {

//                if(binding.notificationStatus.isChecked){
//                    binding.notificationStatus.isChecked=false
//                }else{
//                    binding.notificationStatus.isChecked=true
//                }

                showStartServiceDialog(notification,position,binding.notificationStatus.isChecked)
            }
            binding.crossCL.setOnClickListener {
                openPlayStore(con,notification.playStoreLink)
            }
        }

        private fun showStartServiceDialog(
            notification: ScheduleNotificationModel,
            position: Int,
            checked: Boolean
        ) {
            val editText = EditText(con)
            editText.hint = "Enter code"

            val layout = LinearLayout(con)
            layout.orientation = LinearLayout.VERTICAL
            layout.setPadding(50, 40, 50, 10)
            layout.addView(editText)

            AlertDialog.Builder(con)
                .setTitle("Update status")
                .setMessage("Enter the secret code to Update status.")
                .setView(layout)
                .setPositiveButton("Update") { _, _ ->
                    val inputText = editText.text.toString().trim()

                    if (inputText == "adminSM") {
                        // Proceed with updating the notification instead of starting the service
                        updateNotification(notification, position,checked)
                    } else {
                        Toast.makeText(con, "Incorrect code!", Toast.LENGTH_SHORT).show()
                    }
                }
                .setNegativeButton("Cancel"){_,_ ->
                    binding.notificationStatus.isChecked=!checked
                }
                .show()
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
        private fun deleteNotification(notification: ScheduleNotificationModel, position: Int) {

            ProgressDialog.getInstance(con as Activity).showProgressDialog()

            val db = FirebaseFirestore.getInstance()

            db.collection("schedule_notification")
                .whereEqualTo("title", notification.title) // Adjust based on unique field
                .get()
                .addOnSuccessListener { querySnapshot ->
                    for (document in querySnapshot.documents) {
                        ProgressDialog.getInstance(con as Activity).dismissProgressDialog()

                        db.collection("schedule_notification").document(document.id)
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
        private fun updateNotification(notification: ScheduleNotificationModel, position: Int, checked: Boolean) {


            var statusValue="0"
            if(checked){
                statusValue="1"
            }

            ProgressDialog.getInstance(con as Activity).showProgressDialog()

            val db = FirebaseFirestore.getInstance()

            db.collection("schedule_notification")
                .whereEqualTo("title", notification.title) // Adjust based on unique field
                .get()
                .addOnSuccessListener { querySnapshot ->
                    for (document in querySnapshot.documents) {
                        ProgressDialog.getInstance(con as Activity).dismissProgressDialog()

                        db.collection("schedule_notification").document(document.id)
                            .update("status", statusValue)
                            .addOnSuccessListener {
                                // Update was successful
                                Toast.makeText(
                                    binding.root.context,
                                    "Status updated to 1",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                            .addOnFailureListener { e ->
                                // Handle failure
                                Toast.makeText(
                                    binding.root.context,
                                    "Failed to update status: $e",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }                    }
                }
                .addOnFailureListener { e ->
                    Toast.makeText(binding.root.context, "Error finding notification: $e", Toast.LENGTH_SHORT).show()
                }
        }



    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
        val binding = ItemDesignScheduleNotificationBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return NotificationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        holder.bind(notifications[position],position)
    }

    override fun getItemCount(): Int = notifications.size
}