package com.afica.wallpaper.utils.wallpaperhelper

import android.app.WallpaperManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.provider.OpenableColumns
import android.service.wallpaper.WallpaperService
import android.view.SurfaceHolder
import android.widget.Toast
import android.widget.VideoView
import androidx.activity.result.ActivityResultLauncher
import androidx.annotation.RequiresApi
import androidx.core.net.toUri
import com.afica.wallpaper.component.main.ui.showlivewallpaper.preview.LiveWallpaperPreviewActivity
import com.afica.wallpaper.data.database.AppMemmory
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.Player
import com.google.android.exoplayer2.source.MediaSource
import com.google.android.exoplayer2.source.ProgressiveMediaSource
import com.google.android.exoplayer2.upstream.DefaultDataSource
import java.io.IOException

//cho custom preview
class VideoWallpaperService : WallpaperService() {
    override fun onCreateEngine(): Engine {
        return VideoWallpaperEngine()
    }

    inner class VideoWallpaperEngine : Engine() {
        private var exoPlayer: ExoPlayer? = null
        private var surfaceHolder: SurfaceHolder? = null

        // Lấy đường dẫn video từ AppMemmory
        private val videoUri = Uri.parse(AppMemmory.currentVideoPath)
        private val videoPath = getRealPathFromURI(applicationContext, videoUri)

        override fun onSurfaceCreated(holder: SurfaceHolder) {
            super.onSurfaceCreated(holder)
            surfaceHolder = holder

            // Tạo ExoPlayer
            exoPlayer = ExoPlayer.Builder(applicationContext).build().apply {
                // Set video path
                val mediaItem = MediaItem.fromUri(Uri.parse(videoPath))
                setMediaItem(mediaItem)
                prepare()
                playWhenReady = true
            }

            // Set surface của ExoPlayer
            exoPlayer?.setVideoSurfaceHolder(holder)
        }

        override fun onSurfaceDestroyed(holder: SurfaceHolder) {
            super.onSurfaceDestroyed(holder)
            exoPlayer?.release()
        }
    }

    // Hàm lấy đường dẫn thực tế từ URI content://
    private fun getRealPathFromURI(context: Context, contentUri: Uri): String {
        val cursor = context.contentResolver.query(contentUri, null, null, null, null)
        cursor?.use {
            val index = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (it.moveToFirst()) {
                val fileName = it.getString(index)
                return context.filesDir.path + "/" + fileName
            }
        }
        return ""
    }
}



