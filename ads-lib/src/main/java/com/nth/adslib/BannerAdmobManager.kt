package com.nth.adslib

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.widget.FrameLayout
import com.facebook.appevents.AppEventsLogger
import com.google.ads.mediation.admob.AdMobAdapter
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.OnPaidEventListener
import java.math.BigDecimal
import java.util.Currency
import java.util.UUID

object BannerAdmobManager {

    fun loadAdMobAds(
        context: Context,
        bannerView: FrameLayout,
        isEnableAd: Boolean,
        bannerId: String,
        isCollapsible: Boolean,
        onLoadSuccess: (() -> Unit)? = null,
        onLoadFail: (() -> Unit)? = null
    ) {
        if (!isEnableAd) {
            onLoadFail?.invoke()
            return
        }
        val adView = AdView(context)
        adView.adUnitId = bannerId
        adView.setAdSize(AdSize(AdSize.FULL_WIDTH, 55))
        adView.adListener = object : AdListener() {
            override fun onAdLoaded() {
                super.onAdLoaded()
                onLoadSuccess?.invoke()
                Log.e("Banner", "Loaded")
                adView.onPaidEventListener = OnPaidEventListener { adValue: AdValue ->
                    AppEventsLogger.newLogger(context).logPurchase(
                        BigDecimal.valueOf((adValue.valueMicros / 1000000.0f).toDouble()),
                        Currency.getInstance("USD")
                    )
                }
            }

            override fun onAdFailedToLoad(p0: LoadAdError) {
                super.onAdFailedToLoad(p0)
                Log.e("Banner", "Load fail ${p0.responseInfo}")
                onLoadFail?.invoke()
            }
        }

        val extras = Bundle()
        if (isCollapsible) {
            extras.putString("collapsible", "bottom")
            extras.putString("collapsible_request_id", UUID.randomUUID().toString())
        }

        val request = AdRequest.Builder()
            .addNetworkExtrasBundle(AdMobAdapter::class.java, extras)
            .build()
        adView.loadAd(request)
        bannerView.addView(adView)
    }
}