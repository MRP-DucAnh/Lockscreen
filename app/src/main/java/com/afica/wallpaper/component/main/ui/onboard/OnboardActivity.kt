package com.afica.wallpaper.component.main.ui.onboard

import android.content.Intent
import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.viewModels
import androidx.core.view.isVisible
import androidx.viewpager2.widget.ViewPager2
import com.afica.wallpaper.R
import com.afica.wallpaper.base.activity.BaseActivity

import com.afica.wallpaper.component.main.ui.home.HomeActivity
import com.afica.wallpaper.databinding.ActivityOnboardBinding
import com.afica.wallpaper.utils.NativeAdsUtils
import com.afica.wallpaper.utils.SpManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class OnboardActivity : BaseActivity<ActivityOnboardBinding>() {
    @Inject
    lateinit var spManager: SpManager

    private val viewModel: OnboardViewModel by viewModels()

    override fun provideViewBinding(): ActivityOnboardBinding {
        return ActivityOnboardBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Không làm gì cả để chặn nút back
            }
        })
    }


    override fun initViews() {
        super.initViews()
        val adapter = OnboardPagerAdapter(this)
        viewBinding.viewPager.adapter = adapter

        // Kết nối ViewPager2 với DotsIndicator
        viewBinding.dotsIndicator.attachTo(viewBinding.viewPager)

        viewBinding.nextBtn.setOnClickListener {
            val nextPosition = viewModel.currentOnboard + 1
            if (nextPosition < adapter.itemCount) {
                viewModel.setCurrent(nextPosition)
                viewBinding.viewPager.currentItem = nextPosition
            } else {
                spManager.saveOnBoarding()
                startActivity(Intent(this, HomeActivity::class.java))
            }
        }


        // Kết nối ViewPager2 với DotsIndicator
        viewBinding.dotsIndicator.attachTo(viewBinding.viewPager)

        // Lắng nghe sự thay đổi của ViewPager2
        setViewPagerListener()


    }


    override fun initObserver() {
        super.initObserver()
        viewModel.currentOnboardScreenLive.observe(this) { position ->
//            initMultiNativeAd(position) //gắn quảng cáo
            when (position) {
                0 -> {
                    setupViewOb(
                        getString(R.string.onboard_title_1),
                        getString(R.string.onboard_desc_1),
                        getString(R.string.onboard_btn_next)
                    )
                    initMultiNativeAd(0)
                    hideViewsForFullScreenAds(false)
                }

                1 -> {
                    setupViewOb(
                        getString(R.string.onboard_title_2),
                        getString(R.string.onboard_desc_2),
                        getString(R.string.onboard_btn_next)
                    )
                    initMultiNativeAd(1)
                    hideViewsForFullScreenAds(false)
                }

                2 -> {
                    hideViewsForFullScreenAds(true)
                }

                3 -> {
                    setupViewOb(
                        getString(R.string.onboard_title_3),
                        getString(R.string.onboard_desc_3),
                        getString(R.string.onboard_btn_start)
                    )
                    hideViewsForFullScreenAds(false)
                }
            }

        }

    }

    private fun hideViewsForFullScreenAds(show: Boolean) {
        viewBinding.activityViewFrame.isVisible = show
    }


    private fun setupViewOb(tv1: String, tv2: String, textBtn: String) {
        viewBinding.tv1.text = tv1
        viewBinding.tv2.text = tv2
        viewBinding.nextBtn.text = textBtn
    }

    private fun setViewPagerListener() {
        viewBinding.viewPager.registerOnPageChangeCallback(object :
            ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                viewModel.setCurrent(position)
            }
        })
    }

    //gắn quảng cáo cho onboard
    private fun initMultiNativeAd(position: Int) {
        when (position) {
            0 -> {
                initNativeOnboarding1()
            }

            1 -> {
                initNativeOnboarding2()
            }

            2 -> {

            }

        }
    }


    private fun initNativeOnboarding1() {
//        visibleNextButton(true)
        NativeAdsUtils.nativeOnBoarding1LiveData.observe(this) {
            if (it != null) {
                viewBinding.nativeAdView.setNativeAd(it)
                viewBinding.nativeAdView.isVisible = true
            } else {
                viewBinding.nativeAdView.isVisible = false
            }
        }
    }

    private fun initNativeOnboarding2() {
//        visibleNextButton(true)
        NativeAdsUtils.nativeOnBoarding1LiveData.observe(this) {
            if (it != null) {
                viewBinding.nativeAdView.setNativeAd(it)
                viewBinding.nativeAdView.isVisible = true
            } else {
                viewBinding.nativeAdView.isVisible = false
            }
        }
    }

    //xử lý load trước quảng cáo fullscreen ở màn ob3
    override fun initData() {
        super.initData()
        loadNativeAds()
    }

    private fun loadNativeAds() {
        NativeAdsUtils.loadNativeOnboardFullscreen(this, isEnable = true, isSecond = false)
    }

//    private fun visibleNextButton(isVisible:Boolean){
//        viewBinding.nextBtn.isVisible = isVisible
//        viewBinding.dotsIndicator.isVisible = isVisible
//    }


}