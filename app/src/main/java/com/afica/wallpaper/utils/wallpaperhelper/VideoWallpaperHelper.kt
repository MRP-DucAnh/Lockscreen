package com.afica.wallpaper.utils.wallpaperhelper

import android.app.WallpaperManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.widget.Toast
import com.afica.wallpaper.component.main.ui.showlivewallpaper.preview.LiveWallpaperPreviewActivity
import com.afica.wallpaper.utils.wallpaperhelper.VideoLiveWallpaperService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

object VideoWallpaperHelper {

    fun applyVideoWallpaper(context: Context, videoPath: String, flags: Int) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                // Tạo Intent để thiết lập video làm live wallpaper
                val intent = Intent(context, VideoLiveWallpaperService::class.java).apply {
                    putExtra("videoPath", videoPath) // Truyền đường dẫn video vào intent
                }

                // Kiểm tra hệ điều hành, chỉ hỗ trợ từ Android 7.0 (API 24) trở lên
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    context.startService(intent)
                } else {
                    // API 23 trở xuống, không hỗ trợ đặt video làm wallpaper
                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Video wallpaper is not supported on this version", Toast.LENGTH_SHORT).show()
                    }
                    return@launch
                }

                // Hiển thị thông báo thành công
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Live Video Wallpaper applied successfully!", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Failed to apply video wallpaper", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }


}
