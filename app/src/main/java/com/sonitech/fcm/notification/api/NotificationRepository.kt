package com.sonitech.fcm.notification.api

import android.util.Log
import com.sonitech.fcm.notification.model.RequestBodyModel
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import com.google.gson.Gson

class NotificationRepository {

    private val client = OkHttpClient()
    private val mediaType = "application/json".toMediaType()
    private val gson = Gson()

    fun sendNotification(
        requestBodyModel: RequestBodyModel,
        bearerToken: String,
        projectId: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {


        val jsonBody = gson.toJson(mapOf("message" to requestBodyModel))
        val requestBody = jsonBody.toRequestBody(mediaType)

        val request = Request.Builder()
            .url("https://fcm.googleapis.com/v1/projects/$projectId/messages:send")
            .post(requestBody)
            .addHeader("Content-Type", "application/json")
            .addHeader("Authorization", "Bearer $bearerToken")
            .build()

        client.newCall(request).execute().use { response ->
            if (response.isSuccessful) {
                onSuccess()
            } else {
                onFailure("Failed with code: ${response.message}")

            }
        }
    }
}
