package com.afica.wallpaper.component.main.ui.settings

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.afica.wallpaper.R
import com.afica.wallpaper.base.activity.BaseActivity
import com.afica.wallpaper.component.language.LanguageActivity
import com.afica.wallpaper.databinding.ActivitySettingsBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SettingsActivity : BaseActivity<ActivitySettingsBinding>(){

    private val viewModel: SettingsViewModel by viewModels()
    private lateinit var settingsAdapter: SettingsAdapter


    override fun provideViewBinding(): ActivitySettingsBinding {
        return ActivitySettingsBinding.inflate(layoutInflater)
    }


    override fun initViews() {
        super.initViews()
        setUpToolBarView()

        settingsAdapter = SettingsAdapter(this)

        viewBinding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@SettingsActivity)
            adapter = settingsAdapter
        }

        //xử lý nhấn vào từng nút
        settingsAdapter.onClick = {
            it ->
            when (it.id){
               1 ->{
                    startActivity(Intent(this@SettingsActivity, LanguageActivity::class.java))
               }
                2->{

                }
                3->{

                }
                4->{

                }
                5->{

                }
            }

        }

    }

    private fun setUpToolBarView(){
        viewBinding.apply {
            toolBar.tvTitle.text = getString(R.string.onboard_title_2)
            //change text color ?
            toolBar.btnRight.visibility = View.GONE
            toolBar.tvTitle.setTextColor(resources.getColor(R.color.text_color, theme))
            toolBar.btnRight.setImageTintList(ColorStateList.valueOf(resources.getColor(R.color.white, theme)))
        }

        //set Onclick
        viewBinding.apply {
            toolBar.btnLeft.setOnClickListener{
                onBackPressedDispatcher.onBackPressed()
            }
            toolBar.btnRight.setOnClickListener {
//                startActivity(Intent(this@SettingsActivity, SettingsActivity::class.java))
            }
        }
    }

    override fun initObserver() {
        super.initObserver()
        viewModel.settingsItems.observe(this) { items ->
            settingsAdapter.setData(ArrayList(items))
        }
    }


}