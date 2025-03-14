package com.afica.wallpaper.component.main.ui.onboard

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.activityViewModels
import com.afica.wallpaper.R
import com.afica.wallpaper.base.fragment.BaseFragment
import com.afica.wallpaper.databinding.FragmentOnboardBinding
import com.afica.wallpaper.utils.NativeAdsUtils
import com.facebook.share.widget.ShareDialog
import com.google.android.gms.ads.nativead.NativeAd
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class OnboardFragment : BaseFragment<FragmentOnboardBinding>() {

    private val viewModel: OnboardViewModel by activityViewModels() // <-- Dùng chung ViewModel với Activity
    private var nativeAd: NativeAd? = null


    companion object {
        fun newInstance(position: Int): OnboardFragment {
            val fragment = OnboardFragment()
            val args = Bundle()
            args.putInt("position", position)
            fragment.arguments = args
            return fragment
        }
    }

    override fun provideViewBinding(container: ViewGroup?): FragmentOnboardBinding {
        return FragmentOnboardBinding.inflate(layoutInflater)
    }

    override fun initObserver() {
        super.initObserver()
        // Quan sát giá trị của currentOnboardScreenLive để cập nhật ảnh
        viewModel.currentOnboardScreenLive.observe(viewLifecycleOwner) { position ->
            when (position) {
                0 -> {
                    viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_1)
                    showNativeFullScreenAd(false)
                }

                1 -> {
                    viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_2)
                    showNativeFullScreenAd(false)

                }

                2->{
                    showNativeFullScreenAd(true)
                }

                3 -> {
                    viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_3)
                    showNativeFullScreenAd(false)
                }

                else -> viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_1)
            }
        }



        // Quan sát LiveData của quảng cáo
        NativeAdsUtils.nativeOnBoardingFullScreenLiveData.observe(viewLifecycleOwner) {
            nativeAd = it
            showNativeFullScreenAd(it != null)
        }
    }


    private fun showNativeFullScreenAd(isShow: Boolean) {
        viewBinding.nativeAdView.isVisible = isShow
        nativeAd?.let { viewBinding.nativeAdView.setNativeAd(it) }
        viewBinding.topImg.isVisible = isShow
    }

}