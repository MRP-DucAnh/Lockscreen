package com.afica.wallpaper

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Application
import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleObserver
import androidx.lifecycle.OnLifecycleEvent
import androidx.lifecycle.ProcessLifecycleOwner
import com.afica.wallpaper.component.splash.SplashActivity
import com.afica.wallpaper.di.AppOpenAd
import com.afica.wallpaper.utils.LocaleHelper
import com.afica.wallpaper.utils.SpManager
import com.afica.wallpaper.utils.getDeviceLanguage
import com.google.firebase.FirebaseApp
import com.nth.adslib.AppOpenAdManager
import dagger.hilt.android.HiltAndroidApp
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@HiltAndroidApp
@Singleton
class App : Application(),Application.ActivityLifecycleCallbacks,
    LifecycleObserver {
    @Inject
    lateinit var spManager: SpManager

    @AppOpenAd
    @Inject
    lateinit var appOpenAdManager: AppOpenAdManager

    var isShowLoadingAd = false
    private var currentActivity: Activity? = null

    companion object {
        @SuppressLint("StaticFieldLeak")
        var context: Context? = null
        private var INSTACE: App? = null
        val instance get() = INSTACE
    }

    override fun onCreate() {
        super.onCreate()
        INSTACE = this
        context = applicationContext

        FirebaseApp.initializeApp(this)

        registerActivityLifecycleCallbacks(this)
        ProcessLifecycleOwner.get().lifecycle.addObserver(this)
    }


    override fun onConfigurationChanged(newConfig: Configuration) {
        val locale = getDeviceLanguage()
        val language = spManager.getLanguage()
        LocaleHelper.onAttach(this, language.languageCode)
        super.onConfigurationChanged(newConfig)
    }

    override fun attachBaseContext(base: Context?) {
        val context = LocaleHelper.onAttach(base, Locale.getDefault().language)
        super.attachBaseContext(context)
    }

    // xử lý resume ads
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    fun onStart() {
        currentActivity?.let {
            if (currentActivity !is SplashActivity && !isShowLoadingAd) {
                appOpenAdManager.showAdIfAvailable(it)
            }
        }
    }

    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {

    }

    override fun onActivityStarted(activity: Activity) {
        if (!appOpenAdManager.isShowingAd) {
            currentActivity = activity
        }
    }

    override fun onActivityResumed(activity: Activity) {
    }

    override fun onActivityPaused(activity: Activity) {
    }

    override fun onActivityStopped(activity: Activity) {
    }

    override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {
    }

    override fun onActivityDestroyed(activity: Activity) {
    }

}