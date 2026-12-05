package com.madrasah.baitulhikmah.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import java.net.URLEncoder

object DeviceTools {
    fun loadAssetBitmap(context: Context, fileName: String): Bitmap? {
        return try {
            context.assets.open("media/$fileName").use { BitmapFactory.decodeStream(it) }
        } catch (_: Exception) {
            null
        }
    }

    fun copyToClipboard(context: Context, label: String, text: String, toastMsg: String) {
        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        cm.setPrimaryClip(ClipData.newPlainText(label, text))
        Toast.makeText(context, toastMsg, Toast.LENGTH_SHORT).show()
    }

    fun dialPhone(context: Context, phone: String) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+91$phone"))
        context.startActivity(intent)
    }

    fun openWhatsApp(context: Context, phone: String, message: String = "") {
        val url = if (message.isNotBlank()) {
            "https://wa.me/91$phone?text=" + URLEncoder.encode(message, "UTF-8")
        } else {
            "https://wa.me/91$phone"
        }
        openUrl(context, url)
    }

    fun openUrl(context: Context, url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(context, "Unable to open link", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Opens Phone Info / RadioInfo directly (Android 11+ & older devices) without showing any secret code.
     */
    fun open4g5gPhoneInfo(context: Context) {
        val candidates = listOf(
            Intent().setComponent(ComponentName("com.android.phone", "com.android.phone.settings.RadioInfo")),
            Intent().setComponent(ComponentName("com.android.settings", "com.android.settings.RadioInfo")),
            Intent(Settings.ACTION_NETWORK_OPERATOR_SETTINGS),
            Intent(Settings.ACTION_DATA_ROAMING_SETTINGS),
            Intent(Settings.ACTION_WIRELESS_SETTINGS)
        )
        for (intent in candidates) {
            try {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R &&
                    intent.action == Settings.ACTION_NETWORK_OPERATOR_SETTINGS
                ) {
                    context.startActivity(Intent.createChooser(intent, "Select Network Settings"))
                } else {
                    context.startActivity(intent)
                }
                return
            } catch (_: Exception) {
                // Try next fallback
            }
        }
        Toast.makeText(context, "Opening Mobile Network Settings", Toast.LENGTH_SHORT).show()
    }

    /**
     * Opens real Ookla Speedtest app if installed, otherwise opens https://www.speedtest.net
     */
    fun openRealOoklaSpeedtest(context: Context) {
        val launchIntent = context.packageManager.getLaunchIntentForPackage("org.zwanoo.android.speedtest")
        if (launchIntent != null) {
            context.startActivity(launchIntent)
        } else {
            openUrl(context, "https://www.speedtest.net")
        }
    }
}
