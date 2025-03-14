package com.nth.adslib

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.isVisible
import com.google.android.gms.ads.nativead.NativeAd
import com.nth.adslib.databinding.LoadingNativeSmallViewBinding

class LoadingNativeAdSmallView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : ConstraintLayout(context, attrs) {

    private val viewBinding =
        LoadingNativeSmallViewBinding.inflate(LayoutInflater.from(context), this, true)

    init {
        viewBinding.shimmerLayout.startShimmer()
    }

    fun setNativeAd(nativeAd: NativeAd) {
        viewBinding.shimmerLayout.startShimmer()
        viewBinding.shimmerLayout.isVisible = false
        viewBinding.shimmerLayout.hideShimmer()
        viewBinding.nativeTemplate.setNativeAd(nativeAd)
        viewBinding.nativeTemplate.isVisible = true
    }


}