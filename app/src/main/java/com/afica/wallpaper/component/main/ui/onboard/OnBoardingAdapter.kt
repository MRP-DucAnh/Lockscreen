package com.afica.wallpaper.component.main.ui.onboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.afica.wallpaper.base.adapter.BaseAdapter
import com.afica.wallpaper.component.main.adapter.BaseAdapterPosition
import com.afica.wallpaper.databinding.FragmentOnboardBinding
import com.afica.wallpaper.databinding.ItemOnboardingBinding
import com.google.android.gms.ads.nativead.NativeAd



class OnBoardingAdapter : BaseAdapterPosition<OnBoarding, ItemOnboardingBinding>() {

    private var nativeAd: NativeAd? = null
    fun setNativeAd(nativeAd: NativeAd?) {
        this.nativeAd = nativeAd
    }

    override fun provideViewBinding(parent: ViewGroup): ItemOnboardingBinding {
        return ItemOnboardingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    }

    override fun binData(viewBinding: ItemOnboardingBinding, item: OnBoarding, position: Int) {
        viewBinding.apply {
            if (dataSet.size > 3 && position == 2) {
                nativeAdView.isVisible = true
                nativeAd?.let { nativeAdView.setNativeAd(it) }
            } else {
                nativeAdView.isVisible = false
                topImg.setImageResource(item.backgroundId)
            }
        }
    }



}