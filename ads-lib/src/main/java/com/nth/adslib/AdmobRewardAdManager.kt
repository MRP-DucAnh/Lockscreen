package com.nth.adslib

import android.app.Activity
import android.content.Context
import com.facebook.appevents.AppEventsLogger
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdValue
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.OnPaidEventListener
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback
import java.math.BigDecimal
import java.util.Currency

class AdmobRewardAdManager (
    private val id: String,
    private val context: Context,
    private val isReloadWhenClose: Boolean = false) {

    private var mRewardedAd: RewardedAd? = null
    private var rewardAdSuccess = false

    fun loadAds(loaded: ((rewardedAd: RewardedAd) -> Unit)? = null,
                loadFail: (() -> Unit)? = null) {
        val adRequest = AdRequest.Builder().build()
        RewardedAd.load(
            context,
            id,
            adRequest,
            object : RewardedAdLoadCallback() {
                override fun onAdFailedToLoad(p0: LoadAdError) {
                    super.onAdFailedToLoad(p0)
                    mRewardedAd = null
                    loadFail?.invoke()
                }

                override fun onAdLoaded(p0: RewardedAd) {
                    super.onAdLoaded(p0)
                    mRewardedAd = p0
                    loaded?.invoke(p0)
                    mRewardedAd?.onPaidEventListener = OnPaidEventListener { adValue: AdValue ->
                        AppEventsLogger.newLogger(context).logPurchase(
                            BigDecimal.valueOf((adValue.valueMicros / 1000000.0f).toDouble()),
                            Currency.getInstance("USD")
                        )
                    }
                }

            })
    }

    private fun enoughTimeShowAds() = true
       /* (System.currentTimeMillis() - mLastTimeShowAds >= mFirebaseConfigManager.adMobRewardMinus.minuteToMillisecond())*/

    fun registerListener(adListener: AdListener?) {
        mRewardedAd?.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                super.onAdDismissedFullScreenContent()
                if (rewardAdSuccess) {
                    adListener?.onAdDismiss()
                    if (isReloadWhenClose) {
                        loadAds()
                    }
                }
            }

            override fun onAdShowedFullScreenContent() {
                super.onAdShowedFullScreenContent()
                mRewardedAd = null
            }
        }
    }

    fun showAds(activity: Activity) {
        rewardAdSuccess = false
        mRewardedAd?.show(activity) {
            rewardAdSuccess = true
        }
        mRewardedAd = null
    }

    fun isAvailableAds(): Boolean {
        return mRewardedAd != null && enoughTimeShowAds()
    }

}