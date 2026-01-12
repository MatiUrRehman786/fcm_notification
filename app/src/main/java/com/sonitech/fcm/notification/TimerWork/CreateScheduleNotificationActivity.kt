package com.sonitech.fcm.notification.TimerWork

import android.app.TimePickerDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import com.google.firebase.firestore.FirebaseFirestore
import com.sonitech.fcm.notification.R
import com.sonitech.fcm.notification.activity.ListOfAppsForCrossSelectionActivity
import com.sonitech.fcm.notification.databinding.ActivityCreateScheduleNotificationBinding
import com.sonitech.fcm.notification.dialog.ProgressDialog
import com.sonitech.fcm.notification.model.AppsModel
import com.sonitech.fcm.notification.model.NotificationModel
import com.sonitech.fcm.notification.model.ScheduleNotificationModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class CreateScheduleNotificationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCreateScheduleNotificationBinding
    val db = FirebaseFirestore.getInstance()

    companion object {
        var selectedAppModel: AppsModel? = null
        var selectedAppModelCross: AppsModel? = null
    }

    private var isCross: Boolean = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCreateScheduleNotificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setListener()

    }

    override fun onResume() {
        super.onResume()



            if(isCross){
                if (selectedAppModelCross != null) {
                    binding.crossAppUrlET.setText(selectedAppModelCross?.playStoreLink)
                }

            }else{

                if (selectedAppModel != null) {
                    binding.appUrlET.setText(selectedAppModel?.playStoreLink)

                }
            }


    }
    private fun showTimePicker(textView: EditText) {
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)

        val timePicker = TimePickerDialog(
            this,
            { _, selectedHour, selectedMinute ->
                // Convert to 12-hour format with AM/PM
                val formattedTime = formatTime(selectedHour, selectedMinute)
                textView.setText(formattedTime)
            },
            hour,
            minute,
            false // Set false to use 12-hour format
        )

        timePicker.show()
    }

    private fun formatTime(hour: Int, minute: Int): String {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, hour)
        calendar.set(Calendar.MINUTE, minute)

        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        return sdf.format(calendar.time)
    }
    private fun setListener() {


        binding.addTimeBtn.setOnClickListener {
            showTimePicker(binding.timeET)
        }


        binding.addNotificationBtn.setOnClickListener {

            if (isValid()) {
                ProgressDialog.getInstance(this@CreateScheduleNotificationActivity)
                    .showProgressDialog()
                val notification = ScheduleNotificationModel(
                    binding.iconET.text.toString().trim(),
                    binding.titleET.text.toString().trim(),
                    selectedAppModel!!.topic,
                    selectedAppModel!!.title,
                    selectedAppModel!!.projectID,
                    binding.crossAppUrlET.text.toString().trim(),
                    binding.featureET.text.toString().trim(),
                    binding.shortDescET.text.toString().trim(),
                    binding.longDescET.text.toString().trim(),
                    binding.timeET.text.toString().trim(),

                )

                notification.crossAppIcon = selectedAppModelCross!!.icon
                notification.crossAppTitle = selectedAppModelCross!!.title

                notification.recevingAppIcon = selectedAppModel!!.icon
                notification.recevingAppTitle = selectedAppModel!!.title
                notification.status = "0"

                insertNotificationData(notification)
            }
        }

        binding.addCrossAppBtn.setOnClickListener {

            isCross=true
            startActivity(
                Intent(
                    this@CreateScheduleNotificationActivity,
                    ListOfAppsForCrossSelectionActivity::class.java
                )
                    .putExtra("from", "schedule_cross")
            )
        }

        binding.addAppBtn.setOnClickListener {

            isCross=false
            startActivity(
                Intent(
                    this@CreateScheduleNotificationActivity,
                    ListOfAppsForCrossSelectionActivity::class.java
                )
                    .putExtra("from", "schedule_app_url")
            )
        }

    }

    fun insertNotificationData(notification: ScheduleNotificationModel) {
        val db = FirebaseFirestore.getInstance()
        db.collection("schedule_notification")
            .add(notification)
            .addOnSuccessListener { documentReference ->

                ProgressDialog.getInstance(this@CreateScheduleNotificationActivity)
                    .dismissProgressDialog()
                finish()
            }
            .addOnFailureListener { e ->
                ProgressDialog.getInstance(this@CreateScheduleNotificationActivity)
                    .dismissProgressDialog()
            }
    }

    private fun isValid(): Boolean {

        if (binding.iconET.text.toString().trim().isEmpty()) {

            binding.iconET.error = "Notification Icon Url Required"
            return false

        } else if (binding.titleET.text.toString().trim().isEmpty()) {

            binding.titleET.error = "Notification Title Required"
            return false

        } else if (binding.shortDescET.text.toString().trim().isEmpty()) {

            binding.shortDescET.error = "Notification Short Description Required"
            return false

        } else if (binding.longDescET.text.toString().trim().isEmpty()) {

            binding.longDescET.error = "Notification Long Description Required"
            return false

        } else if (binding.featureET.text.toString().trim().isEmpty()) {

            binding.featureET.error = "Notification Feature Url Required"
            return false

        } else if (binding.timeET.text.toString().trim().isEmpty()) {

            binding.timeET.error = "Notification Time Required"
            return false

        } else if (binding.appUrlET.text.toString().trim().isEmpty()) {

            binding.appUrlET.error = "Select Cross App First"
            return false

        } else if (selectedAppModelCross == null) {

            binding.appUrlET.error = "Select Cross App First"
            return false

        } else if (selectedAppModel == null) {

            binding.appUrlET.error = "Select Cross App that receive notification"
            return false

        }

        return true

    }

}