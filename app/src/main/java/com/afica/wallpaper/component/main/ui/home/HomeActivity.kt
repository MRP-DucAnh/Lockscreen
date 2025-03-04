package com.afica.wallpaper.component.main.ui.home

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.afica.wallpaper.R
import com.afica.wallpaper.base.activity.BaseActivity
import com.afica.wallpaper.component.main.MainActivity
import com.afica.wallpaper.component.main.ui.settings.SettingsActivity
import com.afica.wallpaper.databinding.ActivityHomeBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeActivity : BaseActivity<ActivityHomeBinding>(){
    override fun provideViewBinding(): ActivityHomeBinding {
        return ActivityHomeBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        super.initViews()
        viewBinding.apply {
            importBtn.setOnClickListener{
                startActivity(Intent(this@HomeActivity, MainActivity::class.java))

            }

            importLiveBtn.setOnClickListener{
                startActivity(Intent(this@HomeActivity, MainActivity::class.java))

            }

        }

        setUpToolBarView()
    }

    private fun setUpToolBarView(){
        viewBinding.apply {
            toolBar.tvTitle.text = getString(R.string.app_name)
            toolBar.btnRight.visibility = View.VISIBLE
            toolBar.btnLeft.visibility = View.GONE
            toolBar.btnRight.setImageResource(R.drawable.icon_settings)
            toolBar.tvTitle.setTextColor(resources.getColor(R.color.purple, theme))
            toolBar.btnRight.setImageTintList(ColorStateList.valueOf(resources.getColor(R.color.white, theme)))
        }

        //set Onclick
        viewBinding.apply {
            toolBar.btnRight.setOnClickListener {
               startActivity(Intent(this@HomeActivity, SettingsActivity::class.java))
            }
        }
    }

}