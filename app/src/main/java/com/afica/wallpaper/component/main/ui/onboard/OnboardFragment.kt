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
    fun setNativeAd(nativeAd: NativeAd?) {
        this.nativeAd = nativeAd
    }
    // Lấy vị trí từ arguments, mặc định là 0 nếu không có giá trị
    private val position: Int
        get() = arguments?.getInt("position", 0) ?: 0

    companion object {
        fun newInstance(position: Int): OnboardFragment {
            val fragment = OnboardFragment()
            val args = Bundle().apply {
                putInt("position", position)
            }
            fragment.arguments = args
            return fragment
        }
    }

    override fun provideViewBinding(container: ViewGroup?): FragmentOnboardBinding {
        return FragmentOnboardBinding.inflate(layoutInflater)
    }

//    override fun initViews() {
//        super.initViews()
//        // Cập nhật UI dựa vào vị trí
//        when (position) {
//            0 -> viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_1)
//            1 -> viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_2)
//            2 -> {showNativeFullScreenAd(true)
//            viewBinding.activityViewFrame.isVisible = false
//            }// Hiển thị quảng cáo ở vị trí 2}
//            3 -> viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_3)
//            else -> viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_1)
//        }
//    }

    private fun showNativeFullScreenAd(isShow: Boolean) {
        viewBinding.nativeAdView.isVisible = isShow
        nativeAd?.let { viewBinding.nativeAdView.setNativeAd(it) }
        viewBinding.topImg.isVisible = !isShow
    }


//    private fun showNativeFullScreenAd(isShow: Boolean) {
//        viewBinding.nativeAdView.isVisible = isShow
//        if (isShow){
//            NativeAdsUtils.nativeFullScreen2fLiveData.observe(viewLifecycleOwner) {
//                nativeAd = it
//                nativeAd?.let { viewBinding.nativeAdView.setNativeAd(it) }
//            }
//        }
//        viewBinding.topImg.isVisible = !isShow
//    }

}