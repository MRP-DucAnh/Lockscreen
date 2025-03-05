package com.afica.wallpaper.component.main.ui.showlivewallpaper

import android.app.WallpaperManager
import android.content.Intent
import android.content.res.ColorStateList
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.afica.wallpaper.R
import com.afica.wallpaper.base.activity.BaseActivity
import com.afica.wallpaper.component.main.ui.showwallpaper.SetAsBottomDialogFragment
import com.afica.wallpaper.data.database.AppMemmory
import com.afica.wallpaper.databinding.ActivityShowLiveWallpaperBinding
import com.bumptech.glide.Glide
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import kotlinx.coroutines.launch

class ShowLiveWallpaperActivity : BaseActivity<ActivityShowLiveWallpaperBinding>() {

    private var player: ExoPlayer? = null


    override fun provideViewBinding(): ActivityShowLiveWallpaperBinding {
        return ActivityShowLiveWallpaperBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        super.initViews()
        setUpToolBarView()
        var videoPath = AppMemmory.currentVideoPath //content://media/picker/0/com.android.providers.media.photopicker/media/1000016224

        if (!videoPath.isNullOrEmpty()) {
            initializePlayer(videoPath)
        }
        // handle set on click set as btn
        viewBinding.btnSetAs.setOnClickListener{
            openSystemLiveWallpaperPreview(AppMemmory.currentVideoPath)
        }

        viewBinding.wallpaperframe.setOnClickListener {

        }

        viewBinding.videoWallpaper.apply {
            // xu ly chay video dua vao currentVideoPath
        }
    }

    private fun setUpToolBarView(){
        viewBinding.apply {
            toolBar.tvTitle.text = getString(R.string.app_name)
            toolBar.btnRight.visibility = View.VISIBLE
            toolBar.btnLeft.visibility = View.VISIBLE
            toolBar.btnRight.setImageResource(R.drawable.show_share_icon)
            toolBar.tvTitle.setTextColor(resources.getColor(R.color.purple, theme))
            toolBar.btnRight.setImageTintList(ColorStateList.valueOf(resources.getColor(R.color.white, theme)))
        }

        viewBinding.toolBar.btnLeft.setOnClickListener {
            finish()
        }
    }

    private fun initializePlayer(videoPath: String) {
        val videoUri = Uri.parse(videoPath)
        player = ExoPlayer.Builder(this).build().apply {
            setMediaItem(MediaItem.fromUri(videoUri))
            repeatMode = ExoPlayer.REPEAT_MODE_ALL  // Lặp video vô hạn
            volume = 0f  // Tắt âm thanh
            prepare()
            playWhenReady = true  // Tự động phát video
        }

        viewBinding.videoWallpaper.player = player
    }

    /**
     * Mở hệ thống preview Live Wallpaper với video đã chọn
     */
    private fun openSystemLiveWallpaperPreview(videoUri: String) {
        try {
            val intent = Intent(Intent.ACTION_SET_WALLPAPER)
            startActivity(Intent.createChooser(intent, "Chọn ứng dụng để đặt hình nền"))
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Không thể mở Live Wallpaper Preview!", Toast.LENGTH_SHORT).show()
        }
    }


    /**
     * Lấy đường dẫn thực của video từ URI content://
     */
    private fun getRealPathFromUri(uri: Uri): String? {
        var filePath: String? = null
        val projection = arrayOf(MediaStore.Video.Media.DATA)

        contentResolver.query(uri, projection, null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val columnIndex = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DATA)
                filePath = cursor.getString(columnIndex)
            }
        }
        return filePath
    }





    override fun onStop() {
        super.onStop()
        player?.pause()
    }

    override fun onDestroy() {
        super.onDestroy()
        player?.release()
        player = null
    }

}