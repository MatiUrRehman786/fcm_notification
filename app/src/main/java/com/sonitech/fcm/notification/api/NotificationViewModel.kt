package com.sonitech.fcm.notification.api


import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sonitech.fcm.notification.model.RequestBodyModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NotificationViewModel : ViewModel() {

    private val repository = NotificationRepository()

    private val _notificationResult = MutableLiveData<String>()
    val notificationResult: LiveData<String> get() = _notificationResult

    // Function to trigger the API call with the Bearer token
    fun sendNotification(requestBodyModel: RequestBodyModel, bearerToken: String,projectId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.sendNotification(
                requestBodyModel,
                bearerToken,
                projectId,
                onSuccess = {
                    _notificationResult.postValue("Notification sent successfully!")
                    Log.d("check fcm FirestoreService22", "Notification sent successfully!")

                }
            ) { error ->
                _notificationResult.postValue(error)
                Log.d("check fcm FirestoreService22", "Notification fail successfully! ${error}")

            }
        }
    }
}
