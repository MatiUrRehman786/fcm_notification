package com.sonitech.fcm.notification.model

data class AppsModel(
    val icon: String = "",
    val title: String = "",
    val topic: String = "",
    val json: String = "",
    val projectID: String = "",
    val playStoreLink: String = ""
) {
    constructor() : this("", "", "", "","","")
}
