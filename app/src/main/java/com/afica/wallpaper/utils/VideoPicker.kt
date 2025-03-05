package com.afica.wallpaper.utils

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.afica.wallpaper.data.database.AppMemmory

class VideoPicker {
    private var onVideoPickedCallback: ((String) -> Unit)? = null

    private var pickMedia: ActivityResultLauncher<PickVisualMediaRequest>? = null

    constructor(activity: ComponentActivity) {
        pickMedia = activity.registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            handleVideoPicked(uri)
        }
    }

    constructor(fragment: Fragment) {
        pickMedia = fragment.registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            handleVideoPicked(uri)
        }
    }

    fun pickVideo(onVideoPicked: (String) -> Unit) {
        onVideoPickedCallback = onVideoPicked
        pickMedia?.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.VideoOnly))
    }

    private fun handleVideoPicked(uri: Uri?) {
        if (uri != null) {
            val path = uri.toString()
            AppMemmory.currentVideoPath = path
            onVideoPickedCallback?.invoke(path)
        }
    }
}
