package com.sonitech.fcm.notification.model

data class ScheduleNotificationModel(
    val icon: String = "",
    val title: String = "",
    val topic: String = "",
    val json: String = "",
    val projectID: String = "",
    val playStoreLink: String = "",
    val feature: String = "",
    var short_desc: String = "",
    var long_desc_: String = "",
    var time: String = "",
    var crossAppIcon: String = "",
    var crossAppTitle: String = "",
    var recevingAppIcon: String = "",
    var recevingAppTitle: String = "",
    var status: String = "0"
) {
    constructor() : this("", "", "", "","","","","","","","","","","","")
}