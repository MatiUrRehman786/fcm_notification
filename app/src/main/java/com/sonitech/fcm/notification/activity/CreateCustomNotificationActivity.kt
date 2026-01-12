package com.sonitech.fcm.notification.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import com.sonitech.fcm.notification.databinding.ActivityCreateCustomNotificationBinding
import com.sonitech.fcm.notification.dialog.ProgressDialog
import com.sonitech.fcm.notification.model.CustomNotificationModel

class CreateCustomNotificationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCreateCustomNotificationBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding= ActivityCreateCustomNotificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setListener()

    }

    private fun setListener() {

        binding.addNotificationBtn.setOnClickListener {

            if(isValid()){
                ProgressDialog.getInstance(this@CreateCustomNotificationActivity).showProgressDialog()
                val notification= CustomNotificationModel(
                    System.currentTimeMillis().toString(),
                    binding.iconET.text.toString().trim(),
                    binding.titleET.text.toString().trim(),
                    binding.shortDescET.text.toString().trim(),
                    binding.longDescET.text.toString().trim(),
                    binding.featureET.text.toString().trim(),
                    binding.urlET.text.toString().trim(),
                )


                insertNotificationData(notification)
            }
        }


    }

    fun insertNotificationData(notification: CustomNotificationModel) {
        val db = FirebaseFirestore.getInstance()
        db.collection("custom_notifications")
            .add(notification)
            .addOnSuccessListener { documentReference ->

                ProgressDialog.getInstance(this@CreateCustomNotificationActivity).dismissProgressDialog()
                finish()
            }
            .addOnFailureListener { e ->
                ProgressDialog.getInstance(this@CreateCustomNotificationActivity).dismissProgressDialog()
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

        }else if (binding.urlET.text.toString().trim().isEmpty()) {

            binding.urlET.error = "Required Cross App / Cross Link"
            return false

        }

        return true

    }

}