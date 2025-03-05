package com.afica.wallpaper.component.main.ui.showwallpaper

import android.app.WallpaperManager
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.core.content.FileProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.lifecycleScope
import com.afica.wallpaper.R
import com.afica.wallpaper.base.activity.BaseActivity
import com.afica.wallpaper.component.main.ui.settings.SettingsActivity
import com.afica.wallpaper.data.database.AppMemmory
import com.afica.wallpaper.databinding.ActivityShowBinding
import com.afica.wallpaper.databinding.ActivityShowWallpaperBinding
import com.afica.wallpaper.utils.shareimg.ImageUtils
import com.afica.wallpaper.utils.wallpaperhelper.WallpaperHelper
import com.bumptech.glide.Glide
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.InputStream

@AndroidEntryPoint
class ShowWallpaperActivity : BaseActivity<ActivityShowWallpaperBinding>()  {

    lateinit var dialog:SetAsBottomDialogFragment
    private val viewModel: WallpaperViewModel by viewModels()

            override fun provideViewBinding(): ActivityShowWallpaperBinding {
        return ActivityShowWallpaperBinding.inflate(layoutInflater)
    }



    override fun initViews() {
        super.initViews()
        setUpToolBarView()
        val imagePath = AppMemmory.currentImagePath
        if (!imagePath.isNullOrEmpty()) {
            Glide.with(this)
                .load(imagePath)
                .into(viewBinding.imgWallpaper)
        }

        // handle set on click set as btn
        viewBinding.btnSetAs.setOnClickListener{
            dialog = SetAsBottomDialogFragment()
            dialog.show(supportFragmentManager, "tag")
        }

        // Lắng nghe sự kiện từ ViewModel
        lifecycleScope.launch {
            viewModel.setWallpaperEvent.collect { type ->
                applyWallpaper(type)
            }
        }

        viewBinding.wallpaperframe.setOnClickListener {
            openSystemWallpaperPreview(AppMemmory.currentImagePath)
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

        //set Onclick
        viewBinding.apply {
            toolBar.btnRight.setOnClickListener {
                val currentWallpaperUrl = AppMemmory.currentImagePath  //"/storage/emulated/0/Android/data/com.afica.mediationsound/files/images/CROP_1741142366769.jpg"
                if (!currentWallpaperUrl.isNullOrEmpty()) {
                    CoroutineScope(Dispatchers.Main).launch {
                        val bitmap =
                            ImageUtils.downloadBitmap(this@ShowWallpaperActivity, currentWallpaperUrl)
                        if (bitmap != null) {
                            ImageUtils.shareImage(this@ShowWallpaperActivity, bitmap)
                        } else {
                            Toast.makeText(
                                this@ShowWallpaperActivity, "Failed to download image", Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }

            toolBar.btnLeft.setOnClickListener {
                finish()
            }
        }
    }

    private suspend fun loadBitmap(imagePath: String): Bitmap? {
        return withContext(Dispatchers.IO) {
            ImageUtils.downloadBitmap(this@ShowWallpaperActivity, imagePath)
        }
    }

    private fun applyWallpaper(type: Int) {
        val imagePath = AppMemmory.currentImagePath
        if (!imagePath.isNullOrEmpty()) {
            lifecycleScope.launch {
                val bitmap = loadBitmap(imagePath)
                if (bitmap != null) {
                    WallpaperHelper.applyWallpaper(this@ShowWallpaperActivity, bitmap, type)
                } else {
                    Toast.makeText(this@ShowWallpaperActivity, "Failed to load image", Toast.LENGTH_SHORT).show()
                }
            }
        } else {
            Toast.makeText(this, "No image selected", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openSystemWallpaperPreview(imagePath: String) {

        val file = File(imagePath)
        val uri = FileProvider.getUriForFile(this, "$packageName.provider", file)

        val intent = Intent(WallpaperManager.ACTION_CROP_AND_SET_WALLPAPER).apply {
            setDataAndType(uri, "image/*")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) // Cấp quyền đọc file
        }

        try {
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Wallpaper preview is not supported on this device.", Toast.LENGTH_SHORT).show()
        }
    }




}


