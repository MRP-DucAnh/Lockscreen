package com.afica.wallpaper.utils

import android.content.Context
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.afica.wallpaper.data.database.AppMemmory
import java.io.IOException

class VideoPicker(private val context: Context) {
    private var onVideoPickedCallback: ((String) -> Unit)? = null
    private var pickMedia: ActivityResultLauncher<PickVisualMediaRequest>? = null

    constructor(activity: ComponentActivity) : this(activity as Context) {
        pickMedia = activity.registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            handleVideoPicked(uri)
        }
    }

    constructor(fragment: Fragment) : this(fragment.requireContext()) {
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
            saveVideoPath(path)  // Gọi hàm lưu video path
            onVideoPickedCallback?.invoke(path)
        }
    }

    private fun saveVideoPath(videoPath: String) {
        try {
            context.openFileOutput("URL", Context.MODE_PRIVATE).use {
                it.write(videoPath.toByteArray())
            }
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }
}

