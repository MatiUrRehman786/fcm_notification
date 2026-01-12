package com.sonitech.fcm.notification.model

class RequestBodyModel(
    val topic: String,
    val data: Data
)

data class Data(
    val story_id: String,
    val icon: String,
    val title: String,
    val short_desc: String,
    val long_desc_: String,
    val feature: String,
    val app_url: String
)