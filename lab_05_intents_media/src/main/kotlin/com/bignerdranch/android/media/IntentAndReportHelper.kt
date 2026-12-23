package com.bignerdranch.android.media

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.MediaStore

/**
 * Модуль 5 (BNR гл. 15–16): Неявные интенты, проверка PackageManager и работа с FileProvider URI.
 */
object IntentAndReportHelper {

    fun createSendReportChooser(subject: String, reportBody: String, chooserTitle: String): Intent {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, reportBody)
        }
        return Intent.createChooser(sendIntent, chooserTitle)
    }

    fun canHandleIntent(packageManager: PackageManager, intent: Intent): Boolean {
        return packageManager.resolveActivity(intent, PackageManager.MATCH_DEFAULT_ONLY) != null
    }

    fun launchCameraWithUriPermission(
        context: Context,
        photoUri: Uri,
        onReadyToStart: (Intent) -> Unit
    ) {
        val packageManager = context.packageManager
        val captureIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE).apply {
            putExtra(MediaStore.EXTRA_OUTPUT, photoUri)
        }
        val cameraActivities = packageManager.queryIntentActivities(
            captureIntent,
            PackageManager.MATCH_DEFAULT_ONLY
        )
        for (activityInfo in cameraActivities) {
            context.grantUriPermission(
                activityInfo.activityInfo.packageName,
                photoUri,
                Intent.FLAG_GRANT_WRITE_URI_PERMISSION
            )
        }
        onReadyToStart(captureIntent)
    }

    fun revokeCameraUriPermission(context: Context, photoUri: Uri) {
        context.revokeUriPermission(photoUri, Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
    }
}
