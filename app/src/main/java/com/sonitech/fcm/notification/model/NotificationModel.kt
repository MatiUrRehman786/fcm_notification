package com.sonitech.fcm.notification.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class NotificationModel(
    var notificationID: String = "",
    var icon: String = "",
    var title: String = "",
    var shortDesc: String = "",
    var longDesc: String = "",
    var feature: String = "",
    var appUrl: String = "",
    var crossAppIcon: String = "",
    var crossAppTitle: String = ""
): Parcelable {
    constructor() : this("","", "", "", "", "", "", "", "")
}
