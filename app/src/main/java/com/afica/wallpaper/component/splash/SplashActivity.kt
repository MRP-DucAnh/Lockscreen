package com.afica.wallpaper.component.splash

import android.animation.ValueAnimator
import android.content.DialogInterface
import android.content.Intent
import android.util.Log
import androidx.core.animation.addListener
import androidx.core.view.isVisible
import com.afica.wallpaper.App
import com.afica.wallpaper.BuildConfig
import com.afica.wallpaper.R
import com.afica.wallpaper.base.activity.BaseActivity
import com.afica.wallpaper.component.language.LanguageActivity
import com.afica.wallpaper.component.main.MainActivity
import com.afica.wallpaper.component.main.ui.home.HomeActivity
import com.afica.wallpaper.component.main.ui.onboard.OnboardActivity
import com.afica.wallpaper.databinding.ActivitySplashBinding
import com.afica.wallpaper.di.AppOpenAd
import com.afica.wallpaper.di.SplashAd2fInter
import com.afica.wallpaper.di.SplashAdInter
import com.afica.wallpaper.utils.Constant
import com.afica.wallpaper.utils.FirebaseConfigManager
import com.afica.wallpaper.utils.Logger
import com.afica.wallpaper.utils.NativeAdsUtils
import com.afica.wallpaper.utils.SpManager
import com.afica.wallpaper.utils.Utils

import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.RequestConfiguration
import com.google.android.ump.ConsentDebugSettings
import com.google.android.ump.ConsentInformation
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform
import com.nth.adslib.AdmobInterAdManager
import com.nth.adslib.AppOpenAdManager
import com.nth.adslib.BannerAdmobManager
import dagger.hilt.android.AndroidEntryPoint
import java.util.Timer
import java.util.concurrent.atomic.AtomicBoolean
import javax.inject.Inject
import kotlin.concurrent.schedule

@AndroidEntryPoint
class SplashActivity : BaseActivity<ActivitySplashBinding>() {
    private var progressAnimator: ValueAnimator? = null

    private val delayTime = 30000L
    private var delayTimeToNextScreen = 4000L
//    @Inject
//    lateinit var remoteHelper: FirebaseConfigManager

    @Inject
    lateinit var spManager: SpManager

    var isGoToMain = false

    @SplashAdInter
    @Inject
    lateinit var splashInterAdManager: AdmobInterAdManager

    @SplashAd2fInter
    @Inject
    lateinit var splashHighInterAdManager: AdmobInterAdManager
    private var isMobileAdsInitializeCalled = AtomicBoolean(false)
    private lateinit var consentInformation: ConsentInformation
    private var isTimeOut = true

    override fun provideViewBinding(): ActivitySplashBinding =
        ActivitySplashBinding.inflate(layoutInflater)


    override fun onDestroy() {
        progressAnimator?.removeAllListeners()
        progressAnimator?.cancel()
        progressAnimator = null
        super.onDestroy()
    }

    override fun onResume() {
        super.onResume()
        if (progressAnimator?.isPaused == true) {
            progressAnimator?.resume()
        }
    }

    override fun onPause() {
        progressAnimator?.pause()
        super.onPause()
    }

    override fun initViews() {
        isGoToMain = false

        FirebaseConfigManager.instance().fetch(onFetchComplete = {
            checkConnection()
        })
    }

    private fun firstInit() {
        initUMP()
        runProgress()
    }

    private fun checkConnection() {
        if (Utils.isConnected(this)) {
            firstInit()
        } else {
            Utils.showAlertDialog(this,
                resources.getString(R.string.network_error), resources.getString(R.string.network_error_message),
                resources.getString(R.string.try_again), resources.getString(R.string.exit),
                false,
                { dialog, _ ->
                    dialog.dismiss()
                    checkConnection()
                }) { dialog: DialogInterface, _: Int ->
                dialog.dismiss()
                finish()
            }
        }
    }

    private fun initUMP() {
        val debugSettings = ConsentDebugSettings.Builder(this@SplashActivity)
            .setDebugGeography(ConsentDebugSettings.DebugGeography.DEBUG_GEOGRAPHY_EEA)
            .addTestDeviceHashedId("AAB7902D21744D18B762DCE32DC3F0A9").build()
        val params = ConsentRequestParameters.Builder()
            .setTagForUnderAgeOfConsent(false).build()
//            .setConsentDebugSettings(debugSettings)
        consentInformation = UserMessagingPlatform.getConsentInformation(this@SplashActivity)
//        consentInformation.reset()
        consentInformation.requestConsentInfoUpdate(this@SplashActivity, params, {
            progressAnimator?.pause()
            UserMessagingPlatform.loadAndShowConsentFormIfRequired(
                this@SplashActivity
            ) { loadAndShowError ->
                Log.w(
                    "UMP", String.format(
                        "%s: %s", loadAndShowError?.errorCode, loadAndShowError?.message
                    )
                )

                val isPrivacyOptionsRequired = consentInformation.privacyOptionsRequirementStatus ==
                        ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED
                Logger.e("isPrivacyOptionsRequired $isPrivacyOptionsRequired")
                spManager.putBoolean(
                    Constant.KEY_SP_IS_SHOW_UMP_SETTING,
                    isPrivacyOptionsRequired
                )
                if (consentInformation.canRequestAds()) {
                    initializeMobileAdsSdk()
                }
                progressAnimator?.resume()

            }

        }, { requestConsentError ->
            progressAnimator?.resume()
            Log.w(
                "UMP", String.format(
                    "%s: %s", requestConsentError.errorCode, requestConsentError.message
                )
            )
        })

        if (consentInformation.canRequestAds()) {
            initializeMobileAdsSdk()
        }
    }

    private fun runProgress() {
        progressAnimator = ValueAnimator.ofInt(0, 100).apply {
            duration = delayTime
            addUpdateListener {
//                binding.progressBar.progress = it.animatedValue as Int
            }
            addListener(onEnd = {
                if (isTimeOut) {
                    val isEnable = firebaseConfigManager.adConfig.enableInterSplash
                    if (splashHighInterAdManager.isAvailableAds()) {
                        showInterAds(splashHighInterAdManager, isEnable)
                    } else {
                        showInterAds(splashInterAdManager, isEnable)
                    }
                }
            })
        }
        progressAnimator?.start()
    }

    private fun goToMainScreen() {
        when {
            !spManager.hasChosenLanguage() -> {
                startActivity(Intent(this, LanguageActivity::class.java))
            }
            spManager.getShowOnBoarding() -> {
                startActivity(Intent(this, OnboardActivity::class.java))
            }
            else -> {
                startActivity(Intent(this, HomeActivity::class.java))
            }
        }
        finish()
    }

    //ads
    private fun initializeMobileAdsSdk() {
        if (isMobileAdsInitializeCalled.getAndSet(true)) {
            return
        }
        MobileAds.initialize(this)
        val configuration = RequestConfiguration.Builder().build()
        MobileAds.setRequestConfiguration(configuration)
        initBannerAd()
        loadSplashHighInter()
        loadLanguageNativeAd()

        loadAppOpenAd()
    }

    private fun loadSplashHighInter() {
        splashHighInterAdManager.loadAds(loaded = {
            isTimeOut = false
            Timer().schedule(delayTimeToNextScreen) {
                runOnUiThread {
                    if (!isGoToMain) {
                        showInterAds(splashHighInterAdManager, firebaseConfigManager.adConfig.enableInterSplash)
                    }
                }
            }
        }, loadFail = {
            loadSplashInter()
        })
    }

    private fun showInterAds(interManager: AdmobInterAdManager, isEnable: Boolean) {
        showInterAd(interManager, isEnable, action = {
            goToMainScreen()
        }, showInter = {
            goToMainScreen()
        })
    }

    private fun loadSplashInter() {
        splashInterAdManager.loadAds(loaded = {
            isTimeOut = false
            val isEnable = firebaseConfigManager.adConfig.enableInterSplash
            Timer().schedule(delayTimeToNextScreen) {
                runOnUiThread {
                    if (!isGoToMain) {
                        showInterAds(splashInterAdManager, isEnable)
                    }
                }
            }
        }, loadFail = {
            isTimeOut = false
            Timer().schedule(delayTimeToNextScreen) {
                if (!isGoToMain) {
                    goToMainScreen()
                }
            }
        })
    }

    //native_language_1_1
    private fun loadLanguageNativeAd() {
        val isSecond = spManager.hasChosenLanguage()
        NativeAdsUtils.loadNativeLanguage1(this, firebaseConfigManager.adConfig.enableNativeLanguage, isSecond)
        NativeAdsUtils.loadNativeLanguage2(this, firebaseConfigManager.adConfig.enableNativeLanguageS2, isSecond)
    }

    //load on ads open resume
    private fun loadAppOpenAd() {
        App.instance?.appOpenAdManager?.loadAd(this, firebaseConfigManager.adConfig.enableAppOpen)
    }

    //load banner ads (banner_splash)
    private fun initBannerAd() {
        val bannerView = viewBinding.adView.getBannerView()
        BannerAdmobManager.loadAdMobAds(this,
            bannerView,
            firebaseConfigManager.adConfig.enableBannerSplash,
            BuildConfig.banner_splash, false,
            onLoadSuccess = {
                viewBinding.adView.isVisible = true
                viewBinding.adView.setShowAd()
            },
            onLoadFail = {
                viewBinding.adView.isVisible = false
            })
    }




}
