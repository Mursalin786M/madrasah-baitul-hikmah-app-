package com.madrasah.baitulhikmah.util

import android.content.Context
import com.google.firebase.FirebaseApp
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.remoteConfigSettings
import com.madrasah.baitulhikmah.BuildConfig

data class RemoteState(
    val liveNotice: String = "",
    val latestVersionCode: Long = BuildConfig.VERSION_CODE.toLong(),
    val apkUrl: String = "",
    val enableFeed: Boolean = true,
    val enableAdmission: Boolean = true,
    val isFirebaseConnected: Boolean = false
)

object RemoteConfigHelper {
    fun fetchConfig(context: Context, onResult: (RemoteState) -> Unit) {
        try {
            if (FirebaseApp.getApps(context).isEmpty()) {
                val app = FirebaseApp.initializeApp(context)
                if (app == null) {
                    onResult(RemoteState(isFirebaseConnected = false))
                    return
                }
            }
            val rc = FirebaseRemoteConfig.getInstance()
            val configSettings = remoteConfigSettings {
                minimumFetchIntervalInSeconds = 3600
            }
            rc.setConfigSettingsAsync(configSettings)
            rc.setDefaultsAsync(
                mapOf(
                    "live_notice" to "",
                    "latest_version_code" to BuildConfig.VERSION_CODE.toLong(),
                    "apk_url" to "",
                    "enable_feed" to true,
                    "enable_admission" to true
                )
            )
            rc.fetchAndActivate().addOnCompleteListener {
                onResult(
                    RemoteState(
                        liveNotice = rc.getString("live_notice"),
                        latestVersionCode = rc.getLong("latest_version_code"),
                        apkUrl = rc.getString("apk_url"),
                        enableFeed = rc.getBoolean("enable_feed"),
                        enableAdmission = rc.getBoolean("enable_admission"),
                        isFirebaseConnected = true
                    )
                )
            }
        } catch (_: Exception) {
            onResult(RemoteState(isFirebaseConnected = false))
        }
    }
}
