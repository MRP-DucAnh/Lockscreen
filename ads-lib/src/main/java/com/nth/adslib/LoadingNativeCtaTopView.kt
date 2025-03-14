package com.nth.adslib

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.RelativeLayout
import androidx.core.view.isVisible
import com.google.android.gms.ads.nativead.NativeAd
import com.nth.adslib.databinding.LoadingNativeCtaTopViewBinding

class LoadingNativeCtaTopView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : RelativeLayout(context, attrs) {

    private val viewBinding = LoadingNativeCtaTopViewBinding.inflate(LayoutInflater.from(context) , this , true)
    init {
        viewBinding.shimmerLayout.startShimmer()
    }

    fun setNativeAd(nativeAd: NativeAd) {
        viewBinding.nativeTemplate.setNativeAd(nativeAd)
        viewBinding.shimmerLayout.stopShimmer()
        viewBinding.nativeTemplate.isVisible = true
        viewBinding.shimmerLayout.isVisible = false
    }


}