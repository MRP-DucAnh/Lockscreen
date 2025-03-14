package com.nth.adslib

import android.content.Context
import android.util.Log
import com.facebook.appevents.AppEventsLogger
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MediaAspectRatio
import com.google.android.gms.ads.VideoOptions
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdOptions
import java.math.BigDecimal
import java.util.Currency


object NativeAdmobManager {
    private const val TAG = "NativeAdmobManager"

    fun loadAdMobAds(
        context: Context,
        isEnableAd: Boolean,
        nativeId: String,
        onLoadSuccess: ((NativeAd) -> Unit)? = null,
        onLoadFail: (() -> Unit)? = null
    ) {
        if (!isEnableAd) {
            onLoadFail?.invoke()
            return
        }

        val adLoader = AdLoader.Builder(context, nativeId)
            .forNativeAd {
                onLoadSuccess?.invoke(it)
                it.setOnPaidEventListener { adValue: AdValue ->
                    AppEventsLogger.newLogger(context).logPurchase(
                        BigDecimal.valueOf((adValue.valueMicros / 1000000.0f).toDouble()),
                        Currency.getInstance("USD")
                    )
                }
            }
            .withAdListener(object : AdListener() {

                override fun onAdFailedToLoad(p0: LoadAdError) {
                    super.onAdFailedToLoad(p0)
                    Log.e(TAG, p0.message)
                    onLoadFail?.invoke()
                }
            })
            .build()
        val request = AdRequest.Builder().build()
        adLoader.loadAd(request)
    }

    fun loadFullscreenAds(
        context: Context,
        isEnableAd: Boolean,
        nativeId: String,
        onLoadSuccess: ((NativeAd) -> Unit)? = null,
        onLoadFail: (() -> Unit)? = null
    ) {
        if (!isEnableAd) {
            onLoadFail?.invoke()
            return
        }
        val videoOptions =
            VideoOptions.Builder().setStartMuted(false).setCustomControlsRequested(true).build()
        val adOptions: NativeAdOptions =
            NativeAdOptions.Builder()
                .setMediaAspectRatio(MediaAspectRatio.ANY)
                .setVideoOptions(videoOptions)
                .build()
        val adLoader = AdLoader.Builder(context, nativeId)
            .withNativeAdOptions(adOptions)
            .forNativeAd {
                onLoadSuccess?.invoke(it)
                it.setOnPaidEventListener { adValue: AdValue ->
                    AppEventsLogger.newLogger(context).logPurchase(
                        BigDecimal.valueOf((adValue.valueMicros / 1000000.0f).toDouble()),
                        Currency.getInstance("USD")
                    )
                }
            }
            .withAdListener(object : AdListener() {

                override fun onAdFailedToLoad(p0: LoadAdError) {
                    super.onAdFailedToLoad(p0)
                    Log.e(TAG, p0.message)
                    onLoadFail?.invoke()
                }
            })
            .build()
        val request = AdRequest.Builder().build()
        adLoader.loadAd(request)
    }

    fun loadMultiNativeAd(
        context: Context,
        isEnableAd: Boolean,
        nativeId: String,
        onLoadSuccess1: ((NativeAd) -> Unit)? = null,
        onLoadSuccess2: ((NativeAd) -> Unit)? = null,
        onLoadSuccess3: ((NativeAd) -> Unit)? = null,
        onLoadFail: (() -> Unit)? = null
    ) {
        if (!isEnableAd) {
            onLoadFail?.invoke()
            return
        }
        var loadingCount = 0
        val adLoader = AdLoader.Builder(context, nativeId)
            .forNativeAd {
                loadingCount+=1
                when (loadingCount) {
                    1 -> {
                        onLoadSuccess1?.invoke(it)
                    }
                    2 -> {
                        onLoadSuccess2?.invoke(it)
                    }
                    else -> {
                        onLoadSuccess3?.invoke(it)
                    }
                }
                it.setOnPaidEventListener { adValue: AdValue ->
                    AppEventsLogger.newLogger(context).logPurchase(
                        BigDecimal.valueOf((adValue.valueMicros / 1000000.0f).toDouble()),
                        Currency.getInstance("USD")
                    )
                }
            }
            .withAdListener(object : AdListener() {

                override fun onAdFailedToLoad(p0: LoadAdError) {
                    super.onAdFailedToLoad(p0)
                    Log.e(TAG, p0.message)
                    onLoadFail?.invoke()
                }
            })
            .build()
        val request = AdRequest.Builder().build()
        adLoader.loadAds(request,3)
    }

    fun loadAdMobAds(
        context: Context,
        isEnableAd: Boolean,
        nativeId: String,
        nativeAd: NativeAd?,
        isRefreshContent: Boolean,
        onLoadSuccess: ((nativeAd: NativeAd, refreshContent: Boolean) -> Unit)? = null,
        onLoadFail: (() -> Unit)? = null
    ) {

        if (!isEnableAd) {
            onLoadFail?.invoke()
            return
        }
        if (nativeAd != null && isRefreshContent) {
            onLoadSuccess?.invoke(nativeAd, true)
            Log.e(TAG, "show native preloaded")
        }

        val adLoader = AdLoader.Builder(context, nativeId).forNativeAd {
            if (nativeAd == null) {
                onLoadSuccess?.invoke(it, true)
                Log.e(TAG, "first load")
            } else {
                onLoadSuccess?.invoke(it, false)
                Log.e(TAG, "preload")
            }
        }.withAdListener(object : AdListener() {

            override fun onAdFailedToLoad(p0: LoadAdError) {
                super.onAdFailedToLoad(p0)
                Log.e(TAG, "load fail")
                onLoadFail?.invoke()
            }
        }).build()
        val request = AdRequest.Builder().build()
        adLoader.loadAd(request)
    }

}