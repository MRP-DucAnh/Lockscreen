package com.afica.wallpaper.component.main.ui.preview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.afica.wallpaper.R
import com.afica.wallpaper.base.activity.BaseActivity
import com.afica.wallpaper.databinding.ActivityPreviewWallpaperBinding
import com.afica.wallpaper.databinding.ActivityShowWallpaperBinding

class PreviewWallpaperActivity : BaseActivity<ActivityPreviewWallpaperBinding>() {
    override fun provideViewBinding(): ActivityPreviewWallpaperBinding {
        return ActivityPreviewWallpaperBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        super.initViews()
    }

}