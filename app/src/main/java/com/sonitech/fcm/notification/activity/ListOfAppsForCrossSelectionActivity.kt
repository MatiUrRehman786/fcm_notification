package com.sonitech.fcm.notification.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.sonitech.fcm.notification.TimerWork.CreateScheduleNotificationActivity
import com.sonitech.fcm.notification.util.AppConstants
import com.sonitech.fcm.notification.adapter.AppsAdapter
import com.sonitech.fcm.notification.adapter.AppsSelectionAdapter
import com.sonitech.fcm.notification.databinding.ActivityListOfAppsForCrossSelectionBinding

class ListOfAppsForCrossSelectionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityListOfAppsForCrossSelectionBinding

    private var type=""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityListOfAppsForCrossSelectionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        type=intent.getStringExtra("from")!!



        binding.recyclerViewNotifications.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewNotifications.adapter = AppsSelectionAdapter(true,
            AppConstants.appList) { appsModel ->

            if(type=="edit"){
                EditNotificationActivity.selectedAppModel=appsModel
            }else if(type=="create"){
                CreateNotificationActivity.selectedAppModel=appsModel
            }else if(type=="schedule_cross"){
                CreateScheduleNotificationActivity.selectedAppModelCross=appsModel
            }else{
                CreateScheduleNotificationActivity.selectedAppModel=appsModel
            }
            finish()


        }

    }
}