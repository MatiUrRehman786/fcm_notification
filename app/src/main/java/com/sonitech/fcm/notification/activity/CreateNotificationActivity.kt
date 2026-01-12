package com.sonitech.fcm.notification.activity

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.firebase.firestore.FirebaseFirestore
import com.sonitech.fcm.notification.R
import com.sonitech.fcm.notification.databinding.ActivityCreateNotificationBinding
import com.sonitech.fcm.notification.dialog.ProgressDialog
import com.sonitech.fcm.notification.model.AppsModel
import com.sonitech.fcm.notification.model.NotificationModel

class CreateNotificationActivity : AppCompatActivity() {

    private lateinit var binding:ActivityCreateNotificationBinding
    val db = FirebaseFirestore.getInstance()

    companion object{
        var selectedAppModel:AppsModel?=null
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding=ActivityCreateNotificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setListener()

    }

    override fun onResume() {
        super.onResume()

        if(selectedAppModel!=null){
            binding.appUrlET.setText(selectedAppModel?.playStoreLink)
        }

    }

    private fun setListener() {

        binding.addNotificationBtn.setOnClickListener {

            if(isValid()){
                ProgressDialog.getInstance(this@CreateNotificationActivity).showProgressDialog()
                val notification=NotificationModel(
                    System.currentTimeMillis().toString(),
                    binding.iconET.text.toString().trim(),
                    binding.titleET.text.toString().trim(),
                    binding.shortDescET.text.toString().trim(),
                    binding.longDescET.text.toString().trim(),
                    binding.featureET.text.toString().trim(),
                    binding.appUrlET.text.toString().trim(),
                )

                notification.crossAppIcon= CreateNotificationActivity.selectedAppModel!!.icon
                notification.crossAppTitle= CreateNotificationActivity.selectedAppModel!!.title

                insertNotificationData(notification)
            }
        }

        binding.addAppBtn.setOnClickListener {

            startActivity(Intent(this@CreateNotificationActivity,ListOfAppsForCrossSelectionActivity::class.java)
                .putExtra("from","create"))
        }

    }

    fun insertNotificationData(notification: NotificationModel) {
        val db = FirebaseFirestore.getInstance()
        db.collection("app_notifications")
            .add(notification)
            .addOnSuccessListener { documentReference ->

                ProgressDialog.getInstance(this@CreateNotificationActivity).dismissProgressDialog()
                finish()
            }
            .addOnFailureListener { e ->
                ProgressDialog.getInstance(this@CreateNotificationActivity).dismissProgressDialog()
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

        }else if (selectedAppModel==null) {

            binding.appUrlET.error = "Select Cross App First"
            return false

        }

        return true

    }

}