package com.nth.adslib

import android.app.Activity
import android.content.Context
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.OnPaidEventListener
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import java.math.BigDecimal
import java.util.Currency
import com.facebook.appevents.AppEventsLogger

class AdmobInterAdManager(
    private val id: String,
    private val context: Context,
    private val isReloadWhenClose: Boolean = false
) {
    private var mInterstitialAd: InterstitialAd? = null

    var adListener: AdListener? = null

    fun loadAds(loaded: ((interstitialAd: InterstitialAd) -> Unit)? = null,
                loadFail: (() -> Unit)? = null) {
        InterstitialAd.load(
            context,
            id,
            getAdRequest(),
            object : InterstitialAdLoadCallback() {
                override fun onAdFailedToLoad(adError: LoadAdError) {
                    mInterstitialAd = null
                    loadFail?.invoke()
                }

                override fun onAdLoaded(interstitialAd: InterstitialAd) {
                    mInterstitialAd = interstitialAd
                    addListenerToInterAd()
                    loaded?.invoke(interstitialAd)
                    mInterstitialAd?.onPaidEventListener = OnPaidEventListener { adValue: AdValue ->
                        AppEventsLogger.newLogger(context).logPurchase(
                            BigDecimal.valueOf((adValue.valueMicros / 1000000.0f).toDouble()),
                            Currency.getInstance("USD")
                        )
                    }
                }
            })
    }

    fun registerListener(adListener: AdListener?) {
        this.adListener = adListener
    }

    fun showAds(activity: Activity) {
        mInterstitialAd?.show(activity)
    }

    private fun enoughTimeShowAds() = true
    /*(System.currentTimeMillis() - mLastTimeShowAds >= mFirebaseConfigManager.adMobInterMinus.minuteToMillisecond())*/

    fun isAvailableAds(): Boolean {
        return mInterstitialAd != null
    }

    private fun getAdRequest() = AdRequest.Builder().build()

    private fun addListenerToInterAd() {
        mInterstitialAd?.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdFailedToShowFullScreenContent(p0: AdError) {
                super.onAdFailedToShowFullScreenContent(p0)
                adListener?.onAdDismiss()
                if (isReloadWhenClose) {
                    loadAds()
                }
            }

            override fun onAdDismissedFullScreenContent() {
                super.onAdDismissedFullScreenContent()
                adListener?.onAdDismiss()
                if (isReloadWhenClose) {
                    loadAds()
                }
            }
        }
    }


}