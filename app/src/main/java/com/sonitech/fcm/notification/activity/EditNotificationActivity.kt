package com.sonitech.fcm.notification.activity

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import com.google.firebase.firestore.FirebaseFirestore
import com.sonitech.fcm.notification.R
import com.sonitech.fcm.notification.databinding.ActivityCreateNotificationBinding
import com.sonitech.fcm.notification.dialog.ProgressDialog
import com.sonitech.fcm.notification.model.AppsModel
import com.sonitech.fcm.notification.model.NotificationModel
import com.sonitech.fcm.notification.util.AppConstants

class EditNotificationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCreateNotificationBinding
    val db = FirebaseFirestore.getInstance()
    private var notificationIntentData: NotificationModel? = null
    companion object{
        var selectedAppModel: AppsModel?=null
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding=ActivityCreateNotificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        notificationIntentData = intent.getParcelableExtra("notification")

        Log.d("TAG", "onCreate:Edit "+notificationIntentData?.title)

        setViews()
        setListener()

    }
    override fun onResume() {
        super.onResume()

        if(selectedAppModel !=null){
            binding.appUrlET.setText(selectedAppModel?.playStoreLink)
        }

    }
    private fun setViews() {

        binding.addNotificationBtn.text="Update"
        binding.titleTV.text="Update Notification"


        binding.iconET.setText(notificationIntentData?.icon)
        binding.titleET.setText(notificationIntentData?.title)
        binding.shortDescET.setText(notificationIntentData?.shortDesc)
        binding.longDescET.setText(notificationIntentData?.longDesc)
        binding.featureET.setText(notificationIntentData?.feature)
        binding.appUrlET.setText(notificationIntentData?.appUrl)

        for(data in AppConstants.appList){
            if(data.playStoreLink==notificationIntentData!!.appUrl){
                selectedAppModel=data
                return
            }
        }

    }

    private fun setListener() {

        binding.addNotificationBtn.setOnClickListener {

            if(isValid()){
                ProgressDialog.getInstance(this@EditNotificationActivity).showProgressDialog()
                val notification=NotificationModel(
                    notificationIntentData!!.notificationID,
                    binding.iconET.text.toString().trim(),
                    binding.titleET.text.toString().trim(),
                    binding.shortDescET.text.toString().trim(),
                    binding.longDescET.text.toString().trim(),
                    binding.featureET.text.toString().trim(),
                    binding.appUrlET.text.toString().trim(),
                )

                notification.crossAppIcon= selectedAppModel!!.icon
                notification.crossAppTitle= selectedAppModel!!.title

                saveNotification(notification)
            }
        }

        binding.addAppBtn.setOnClickListener {

            startActivity(Intent(this@EditNotificationActivity,ListOfAppsForCrossSelectionActivity::class.java)
                .putExtra("from","edit"))
        }

    }

    private fun isValid(): Boolean {

        if (binding.iconET.text.toString().trim().isEmpty()) {

            binding.iconET.error = "Notification Icon Url Required"
            return false

        }else if (binding.titleET.text.toString().trim().isEmpty()) {

            binding.titleET.error = "Notification Title Required"
            return false

        }else if (binding.shortDescET.text.toString().trim().isEmpty()) {

            binding.shortDescET.error = "Notification Short Description Required"
            return false

        }else if (binding.longDescET.text.toString().trim().isEmpty()) {

            binding.longDescET.error = "Notification Long Description Required"
            return false

        }else if (binding.featureET.text.toString().trim().isEmpty()) {

            binding.featureET.error = "Notification Feature Url Required"
            return false

        }else if (binding.appUrlET.text.toString().trim().isEmpty()) {

            binding.appUrlET.error = "Select Cross App First"
            return false

        }else if (selectedAppModel == null) {

            binding.appUrlET.error = "Select Cross App First"
            return false

        }

        return true

    }

    private fun saveNotification(notificationItem: NotificationModel) {


        db.collection("app_notifications")
            .whereEqualTo("notificationID", notificationItem.notificationID)
            .get()
            .addOnSuccessListener { querySnapshot ->
                if (!querySnapshot.isEmpty) {
                    val document = querySnapshot.documents.first()

                    db.collection("app_notifications").document(document.id)
                        .update(
                            mapOf(
                                "title" to notificationItem.title,
                                "shortDesc" to notificationItem.shortDesc,
                                "longDesc" to notificationItem.longDesc,
                                "icon" to notificationItem.icon,
                                "feature" to notificationItem.feature,
                                "appUrl" to notificationItem.appUrl,
                                "crossAppIcon" to notificationItem.crossAppIcon,
                                "crossAppTitle" to notificationItem.crossAppTitle
                            )
                        )
                        .addOnSuccessListener {
                            Toast.makeText(this, "Notification updated successfully", Toast.LENGTH_SHORT).show()
                            finish()
                        }
                        .addOnFailureListener { e ->
                            Toast.makeText(this, "Failed to update: $e", Toast.LENGTH_SHORT).show()
                        }
                } else {
                    Toast.makeText(this, "Notification not found", Toast.LENGTH_SHORT).show()
                }
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error finding notification: $e", Toast.LENGTH_SHORT).show()
            }
    }

}