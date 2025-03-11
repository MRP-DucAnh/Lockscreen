package com.afica.wallpaper.component.main.ui.home

import android.app.Activity
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.afica.wallpaper.R
import com.afica.wallpaper.base.activity.BaseActivity
import com.afica.wallpaper.component.main.MainActivity
import com.afica.wallpaper.component.main.ui.settings.SettingsActivity
import com.afica.wallpaper.component.main.ui.showlivewallpaper.ShowLiveWallpaperActivity
import com.afica.wallpaper.component.main.ui.showwallpaper.ShowWallpaperActivity
import com.afica.wallpaper.data.database.AppMemmory
import com.afica.wallpaper.databinding.ActivityHomeBinding
import com.afica.wallpaper.utils.FileManager
import com.afica.wallpaper.utils.ImagePicker
import com.afica.wallpaper.utils.VideoPicker
import com.fondesa.kpermissions.extension.permissionsBuilder
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeActivity : BaseActivity<ActivityHomeBinding>(){

    companion object {
        fun startNewTask(activity : Activity) {
            val intent = Intent(activity, HomeActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            activity.startActivity(intent)
        }
    }

    override fun provideViewBinding(): ActivityHomeBinding {
        return ActivityHomeBinding.inflate(layoutInflater)
    }

    private lateinit var imagePicker: ImagePicker
    private lateinit var videoPicker: VideoPicker


    override fun initViews() {
        super.initViews()
        //xin quyền
        requestPermission()

        //xử lý xóa hết các ảnh đã chọn trước đấy
        FileManager.deleteAllImages(this)
        // Khởi tạo ImagePicker
        imagePicker = ImagePicker(this)
        videoPicker = VideoPicker(this)

        viewBinding.apply {
            importBtn.setOnClickListener{

                imagePicker.pickImage { imagePath ->
                     AppMemmory.currentImagePath = imagePath
                    startActivity(Intent(this@HomeActivity, ShowWallpaperActivity::class.java))
                }
            }

            importLiveBtn.setOnClickListener{
                videoPicker.pickVideo { videoPath ->
                    AppMemmory.currentVideoPath = videoPath
                    startActivity(Intent(this@HomeActivity, ShowLiveWallpaperActivity::class.java))
                }

            }

        }

        setUpToolBarView()
    }
    private fun requestPermission(){
        permissionsBuilder(
            android.Manifest.permission.READ_EXTERNAL_STORAGE,

        )
    }


    private fun setUpToolBarView(){
        viewBinding.apply {
            toolBar.tvTitle.text = getString(R.string.app_name)
            toolBar.btnRight.visibility = View.VISIBLE
            toolBar.btnLeft.visibility = View.GONE
            toolBar.btnRight.setImageResource(R.drawable.icon_settings)
            toolBar.tvTitle.setTextColor(resources.getColor(R.color.purple, theme))
            toolBar.btnRight.setImageTintList(ColorStateList.valueOf(resources.getColor(R.color.white, theme)))
            toolBar.tvTitle.typeface = Typeface.createFromAsset(assets, "fonts/belanosima.ttf")
            toolBar.tvTitle.textSize = 28f
        }

        //set Onclick
        viewBinding.apply {
            toolBar.btnRight.setOnClickListener {
               startActivity(Intent(this@HomeActivity, SettingsActivity::class.java))
            }
        }
    }

}