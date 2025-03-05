package com.afica.wallpaper.utils.wallpaperhelper

import android.service.wallpaper.WallpaperService
import android.view.SurfaceHolder
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem

class VideoLiveWallpaperService : WallpaperService() {

    override fun onCreateEngine(): Engine {
        return VideoWallpaperEngine()
    }

    inner class VideoWallpaperEngine : Engine() {
        private var player: ExoPlayer? = null

        override fun onSurfaceCreated(holder: SurfaceHolder?) {
            super.onSurfaceCreated(holder)
            val videoUri = "file://" + com.afica.wallpaper.data.database.AppMemmory.currentVideoPath

            player = ExoPlayer.Builder(applicationContext).build().apply {
                setMediaItem(MediaItem.fromUri(videoUri))
                repeatMode = ExoPlayer.REPEAT_MODE_ALL  // Lặp video liên tục
                volume = 0f  // Tắt âm thanh
                prepare()
                playWhenReady = true
            }
        }

        override fun onSurfaceDestroyed(holder: SurfaceHolder?) {
            super.onSurfaceDestroyed(holder)
            player?.release()
            player = null
        }
    }
}