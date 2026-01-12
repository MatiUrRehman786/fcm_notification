package com.sonitech.fcm.notification.activity

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.sonitech.fcm.notification.util.AccessToken
import com.sonitech.fcm.notification.util.AppConstants
import com.sonitech.fcm.notification.adapter.AppsAdapter
import com.sonitech.fcm.notification.api.NotificationViewModel
import com.sonitech.fcm.notification.databinding.ActivityListOfAppsBinding
import com.sonitech.fcm.notification.dialog.ProgressDialog
import com.sonitech.fcm.notification.model.Data
import com.sonitech.fcm.notification.model.NotificationModel
import com.sonitech.fcm.notification.model.RequestBodyModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class ListOfAppsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListOfAppsBinding

    private var token = ""

    private val viewModel: NotificationViewModel by viewModels()

    private var notification: NotificationModel? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityListOfAppsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        notification = intent.getParcelableExtra("notification")

        initViewModel()

        val list = AppConstants.appList.toMutableList()
        list.removeAll { it.title == notification?.crossAppTitle }

        binding.recyclerViewNotifications.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewNotifications.adapter = AppsAdapter(false,
            list) { appsModel ->


            ProgressDialog.getInstance(this@ListOfAppsActivity).showProgressDialog()

            val accessT = AccessToken()
            lifecycleScope.launch(Dispatchers.IO) {

                token = accessT.getAccessToken(appsModel.json)

                Log.d("check fcm token", "token is:"+token)

                withContext(Dispatchers.Main) {
                    if (token.isNotEmpty()) {

                        val data = Data(
                            story_id = "story_12345",
                            icon = notification!!.icon,
                            title = notification!!.title,
                            short_desc = notification!!.shortDesc,
                            long_desc_ = notification!!.longDesc,
                            feature = notification!!.feature,
                            app_url = notification!!.appUrl
                        )

                        val requestBodyModel = RequestBodyModel(
                            topic = appsModel.topic,
                            data = data
                        )

                        Log.d("check fcm id", "id is:"+appsModel.projectID)
                        viewModel.sendNotification(requestBodyModel,token,appsModel.projectID)


                    } else {

                        ProgressDialog.getInstance(this@ListOfAppsActivity).dismissProgressDialog()
                        Toast.makeText(
                            this@ListOfAppsActivity,
                            "Faild to Create Token....",
                            Toast.LENGTH_SHORT
                        ).show()

                    }
                }
            }
        }
    }

    private fun initViewModel() {
        viewModel.notificationResult.observe(this, Observer { result ->

            try {

                ProgressDialog.getInstance(this@ListOfAppsActivity).dismissProgressDialog()

                Toast.makeText(
                    this@ListOfAppsActivity,
                    result.toString(),
                    Toast.LENGTH_SHORT
                ).show()

                finish()

            }catch (_:Exception){}

        })

    }
}


