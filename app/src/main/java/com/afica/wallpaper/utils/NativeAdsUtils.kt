package com.afica.wallpaper.utils


import android.content.Context
import androidx.lifecycle.MutableLiveData
import com.afica.wallpaper.BuildConfig

import com.google.android.gms.ads.nativead.NativeAd
import com.nth.adslib.NativeAdmobManager

object NativeAdsUtils {

    val nativeLanguage1LiveData: MutableLiveData<NativeAd?> = MutableLiveData()
    val nativeLanguage2LiveData: MutableLiveData<NativeAd?> = MutableLiveData()
    val nativeOnBoarding1LiveData: MutableLiveData<NativeAd?> = MutableLiveData()
    val nativeOnBoarding2LiveData: MutableLiveData<NativeAd?> = MutableLiveData()
    val nativeOnBoardingFullScreenLiveData: MutableLiveData<NativeAd?> = MutableLiveData()
    val nativePermissionLiveData: MutableLiveData<NativeAd?> = MutableLiveData()
    val nativeCreateEventLiveData: MutableLiveData<NativeAd?> = MutableLiveData()
    val nativeEventDetailLiveData: MutableLiveData<NativeAd?> = MutableLiveData()
    val nativeFullScreenLiveData: MutableLiveData<NativeAd?> = MutableLiveData()
    val nativeFullScreen2fLiveData: MutableLiveData<NativeAd?> = MutableLiveData()


    fun loadNativeLanguage1(context: Context, isEnable: Boolean, isSecond: Boolean) {
        val idAds = if (isSecond) BuildConfig.native_language_1_1 else BuildConfig.native_language_1_2
//        val idAds = BuildConfig.native_language_1_1
        NativeAdmobManager.loadAdMobAds(context,
            isEnable,
            idAds,
            onLoadSuccess = {
                nativeLanguage1LiveData.postValue(it)
            },
            onLoadFail = {
                nativeLanguage1LiveData.postValue(null)
            })
    }

    fun loadNativeLanguage2(context: Context, isEnable: Boolean, isSecond: Boolean) {
        val idAds = if (isSecond) BuildConfig.native_language_2_1 else BuildConfig.native_language_2_2
//        val idAds =  BuildConfig.native_language_1_2
        NativeAdmobManager.loadAdMobAds(context,
            isEnable,
            idAds,
            onLoadSuccess = {
                nativeLanguage2LiveData.postValue(it)
            },
            onLoadFail = {
                nativeLanguage2LiveData.postValue(null)
            })
    }

    fun loadNativeOnboardFullscreen(context: Context, isEnable: Boolean, isSecond: Boolean) {
        val idAds =  BuildConfig.native_full_screen
        NativeAdmobManager.loadAdMobAds(context,
            isEnable,
            idAds,
            onLoadSuccess = {
                nativeOnBoardingFullScreenLiveData.postValue(it)
            },
            onLoadFail = {
                nativeOnBoardingFullScreenLiveData.postValue(null)
            })
    }

    fun loadNativeOnBoarding1(context: Context, isEnable: Boolean, isSecond: Boolean) {
        val idAds = if (isSecond) BuildConfig.native_onboarding1_1 else BuildConfig.native_onboarding_2_1
        NativeAdmobManager.loadAdMobAds(context,
            isEnable,
            idAds,
            onLoadSuccess = {
                nativeOnBoarding1LiveData.postValue(it)
            },
            onLoadFail = {
                nativeOnBoarding1LiveData.postValue(null)
            })
    }

    fun loadNativeOnBoarding2(context: Context, isEnable: Boolean, isSecond: Boolean) {
        val idAds = if (isSecond) BuildConfig.native_onboarding1_2 else BuildConfig.native_onboarding_2_2
        NativeAdmobManager.loadAdMobAds(context,
            isEnable,
            idAds,
            onLoadSuccess = {
                nativeOnBoarding2LiveData.postValue(it)
            },
            onLoadFail = {
                nativeOnBoarding2LiveData.postValue(null)
            })
    }

    private fun loadFullscreenOnboarding(context: Context, isEnable: Boolean, isSecond: Boolean) {
        val idAds = if (isSecond) BuildConfig.native_full_screen_2_1 else BuildConfig.native_full_screen
        NativeAdmobManager.loadFullscreenAds(context,
            isEnable,
            idAds,
            onLoadSuccess = {
                nativeFullScreenLiveData.postValue(it)
            },
            onLoadFail = {
                nativeFullScreenLiveData.postValue(null)
            })
    }

    fun loadFullscreen2fOnboarding(context: Context, isEnable: Boolean, isSecond: Boolean) {
        val idAds = if (isSecond) BuildConfig.native_full_screen_2f_2 else BuildConfig.native_full_screen_2f
        NativeAdmobManager.loadFullscreenAds(context,
            isEnable,
            idAds,
            onLoadSuccess = {
                nativeFullScreen2fLiveData.postValue(it)
            },
            onLoadFail = {
                loadFullscreenOnboarding(context, isEnable, isSecond)
                nativeFullScreen2fLiveData.postValue(null)
            })
    }

//
//    fun loadNativePermission(context: Context, isEnable: Boolean) {
//        NativeAdmobManager.loadAdMobAds(context,
//            isEnable,
//            BuildConfig.native_permission,
//            onLoadSuccess = {
//                nativePermissionLiveData.postValue(it)
//            },
//            onLoadFail = {
//                nativePermissionLiveData.postValue(null)
//            })
//    }
//
//    fun loadNativeCreateEvent(context: Context, isEnable: Boolean) {
//        NativeAdmobManager.loadAdMobAds(context,
//            isEnable,
//            BuildConfig.native_create_event,
//            onLoadSuccess = {
//                nativeCreateEventLiveData.postValue(it)
//            },
//            onLoadFail = {
//                nativeCreateEventLiveData.postValue(null)
//            })
//    }
//
//    fun loadNativeEventDetail(context: Context, isEnable: Boolean) {
//        NativeAdmobManager.loadAdMobAds(context,
//            isEnable,
//            BuildConfig.native_event_detail,
//            onLoadSuccess = {
//                nativeEventDetailLiveData.postValue(it)
//            },
//            onLoadFail = {
//                nativeEventDetailLiveData.postValue(null)
//            })
//    }
//
//    private fun loadFullscreenOnboarding(context: Context, isEnable: Boolean, isSecond: Boolean) {
//        val idAds = if (isSecond) BuildConfig.native_full_screen_21 else BuildConfig.native_full_screen
//        NativeAdmobManager.loadFullscreenAds(context,
//            isEnable,
//            idAds,
//            onLoadSuccess = {
//                nativeFullScreenLiveData.postValue(it)
//            },
//            onLoadFail = {
//                nativeFullScreenLiveData.postValue(null)
//            })
//    }
//
//    fun loadFullscreen2fOnboarding(context: Context, isEnable: Boolean, isSecond: Boolean) {
//        val idAds = if (isSecond) BuildConfig.native_full_screen_2f2 else BuildConfig.native_full_screen_2f
//        NativeAdmobManager.loadFullscreenAds(context,
//            isEnable,
//            idAds,
//            onLoadSuccess = {
//                nativeFullScreen2fLiveData.postValue(it)
//            },
//            onLoadFail = {
//                loadFullscreenOnboarding(context, isEnable, isSecond)
//                nativeFullScreen2fLiveData.postValue(null)
//            })
//    }

}