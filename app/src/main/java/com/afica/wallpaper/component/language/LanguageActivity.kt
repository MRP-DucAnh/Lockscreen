package com.afica.wallpaper.component.language

import android.content.Intent
import android.graphics.Typeface
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.activity.viewModels
import androidx.core.view.isVisible
import com.afica.wallpaper.R
import com.afica.wallpaper.base.activity.BaseActivity
import com.afica.wallpaper.component.main.MainActivity
import com.afica.wallpaper.component.main.ui.home.HomeActivity
import com.afica.wallpaper.component.main.ui.onboard.OnboardActivity
import com.afica.wallpaper.databinding.ActivityLanguageBinding
import com.afica.wallpaper.domain.layer.LanguageModel
import com.afica.wallpaper.utils.LocaleHelper
import com.afica.wallpaper.utils.NativeAdsUtils
import com.afica.wallpaper.utils.SpManager
import com.afica.wallpaper.utils.setAppLanguage
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class LanguageActivity : BaseActivity<ActivityLanguageBinding>() {
    private var selectLanguageModel: LanguageModel? = null
    private val viewModel: LanguageViewModel by viewModels()
    private val languageAdapter = LanguageAdapter()

    @Inject
    lateinit var spManager: SpManager

    override fun provideViewBinding(): ActivityLanguageBinding {
        return ActivityLanguageBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        loadOnBoardingNativeAd()
        viewBinding.rclLanguage.adapter = languageAdapter
        languageAdapter.onClick = {
            languageAdapter.selectLanguage(it.languageCode)
            languageAdapter.selectedLanguage()?.let { languageModel ->
                selectLanguageModel = languageModel
            }
            initNativeAd2()
        }

        viewBinding.toolBar.btnLeft.setOnClickListener {
            finish()
        }
        viewBinding.toolBar.btnRight.visibility = View.VISIBLE
        viewBinding.toolBar.tvTitle.text = resources.getString(R.string.language)
        viewBinding.toolBar.tvTitle.setTextColor(resources.getColor(R.color.text_color, theme))
//        viewBinding.toolBar.tvTitle.typeface = Typeface.createFromAsset(assets,"fonts/bevietnampro.ttf")

//        viewBinding.toolBar.btnRight.setImageResource(R.drawable.ic_done)
        if(!spManager.hasChosenLanguage()){
            viewBinding.toolBar.btnLeft.isVisible =false
        }

        viewBinding.doneBtn.setOnClickListener {
            if (languageAdapter.dataSet.find { it.selected } != null) {
            selectLanguageModel?.let { language ->
                spManager.saveLanguage(language)
                LocaleHelper.setLocale(
                    this@LanguageActivity,
                    language = selectLanguageModel?.languageCode ?: "en"
                )
            }

            if (!spManager.hasChosenLanguage()) {
                startActivity(Intent(this, OnboardActivity::class.java))
            } else {
                HomeActivity.startNewTask(this@LanguageActivity)
            }
            }else{
                showToast(resources.getString(R.string.select_language_error))
            }

        }
    }

    override fun initObserver() {
        viewModel.listLanguageLive.observe(this) { languages ->
            languageAdapter.setData(ArrayList(languages))

            if (spManager.hasChosenLanguage()) {
                // Nếu đã chọn ngôn ngữ trước đó, giữ nguyên logic cũ
                val currentLanguage = spManager.getLanguage()
                languageAdapter.selectLanguage(currentLanguage.languageCode)
                selectLanguageModel = currentLanguage
            } else {
                // Nếu lần đầu tiên vào app, không chọn ngôn ngữ nào
                selectLanguageModel = null
            }

            if (viewModel.listLanguage == null) {
                viewModel.listLanguage = languages
            }
        }


        initNativeAd()
    }

    override fun initData() {
        viewModel.loadListLanguage()

    }

    private fun initNativeAd() {
        NativeAdsUtils.nativeLanguage1LiveData.observe(this) {
            if (it != null) {
                viewBinding.nativeAdView1.setNativeAd(it)
                viewBinding.nativeAdView1.isVisible = true
            } else {
                viewBinding.nativeAdView1.isVisible = false
            }
        }
    }

    private fun initNativeAd2() {
        NativeAdsUtils.nativeLanguage2LiveData.observe(this) {
            if (it != null) {
                viewBinding.nativeAdView1.setNativeAd(it)
                viewBinding.nativeAdView1.isVisible = true
            } else {
                viewBinding.nativeAdView1.isVisible = false
            }
        }
    }

    private fun loadOnBoardingNativeAd() {
        val isSecond = spManager.hasChosenLanguage()
        NativeAdsUtils.loadFullscreen2fOnboarding(this, firebaseConfigManager.adConfig.enableNativeFullscreen, isSecond)
        NativeAdsUtils.loadNativeOnBoarding1(this, firebaseConfigManager.adConfig.enableNativeOnBoarding, isSecond)
        NativeAdsUtils.loadNativeOnBoarding2(this, firebaseConfigManager.adConfig.enableNativeOnBoarding, isSecond)
    }


}