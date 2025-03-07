package com.afica.wallpaper.component.main.ui.showlivewallpaper

import android.app.WallpaperManager
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.afica.wallpaper.R
import com.afica.wallpaper.base.activity.BaseActivity
import com.afica.wallpaper.component.main.ui.showwallpaper.SetAsBottomDialogFragment
import com.afica.wallpaper.data.database.AppMemmory
import com.afica.wallpaper.databinding.ActivityShowLiveWallpaperBinding
import com.afica.wallpaper.utils.wallpaperhelper.VideoLiveWallpaperService
import com.bumptech.glide.Glide
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import kotlinx.coroutines.launch

class ShowLiveWallpaperActivity : BaseActivity<ActivityShowLiveWallpaperBinding>() {

    private var player: ExoPlayer? = null

    // Launcher để gọi setToWallPaper
    private val wallpaperLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { _ -> }

    override fun provideViewBinding(): ActivityShowLiveWallpaperBinding {
        return ActivityShowLiveWallpaperBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        super.initViews()
        setUpToolBarView()
        var videoPath = AppMemmory.currentVideoPath

        if (!videoPath.isNullOrEmpty()) {
            initializePlayer(videoPath)
        }
        // handle set on click set as btn
        viewBinding.btnSetAs.setOnClickListener{
                if (!AppMemmory.currentVideoPath.isNullOrEmpty()) {
                    VideoLiveWallpaperService.setToWallPaper(this, wallpaperLauncher)
                } else {
                    Toast.makeText(this, "Video path is empty", Toast.LENGTH_SHORT).show()
                }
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
            toolBar.tvTitle.typeface = Typeface.createFromAsset(assets, "fonts/belanosima.ttf")

        }

        viewBinding.toolBar.btnLeft.setOnClickListener {
            finish()
        }

        viewBinding.toolBar.btnRight.setOnClickListener {
            // xử lý share video
            shareVideo()
        }
    }

    private fun shareVideo() {
        // Lấy đường dẫn video hiện tại từ AppMemmory
        val videoPath = AppMemmory.currentVideoPath
        // Kiểm tra xem đường dẫn có hợp lệ không
        if (!videoPath.isNullOrEmpty()) {
            // Chuyển đổi đường dẫn thành URI
            val videoUri = Uri.parse(videoPath)
            // Tạo Intent để chia sẻ video
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "video/*" // Định dạng MIME của nội dung là video
                putExtra(Intent.EXTRA_STREAM, videoUri)// Đính kèm video vào Intent
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) // Cấp quyền đọc file cho ứng dụng khác
            }
            // Hiển thị danh sách ứng dụng có thể xử lý Intent chia sẻ
            startActivity(Intent.createChooser(shareIntent, "Share video via"))
        } else {
            // Hiển thị thông báo nếu không có video để chia sẻ
            Toast.makeText(this, "No video to share", Toast.LENGTH_SHORT).show()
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