package com.afica.wallpaper

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context
import android.content.res.Configuration
import com.afica.wallpaper.utils.LocaleHelper
import com.afica.wallpaper.utils.SpManager
import com.afica.wallpaper.utils.getDeviceLanguage
import dagger.hilt.android.HiltAndroidApp
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@HiltAndroidApp
@Singleton
class App : Application() {
    @Inject
    lateinit var spManager: SpManager

    var isShowLoadingAd = false
    companion object {
        @SuppressLint("StaticFieldLeak")
        var context: Context? = null
        private var INSTACE: App? = null
        val instance get() = INSTACE
    }

    override fun onCreate() {
        super.onCreate()
        context = applicationContext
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
}