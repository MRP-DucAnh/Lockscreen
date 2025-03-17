package com.afica.wallpaper.di

import android.content.Context
import android.content.SharedPreferences
import com.afica.wallpaper.BuildConfig
import androidx.preference.PreferenceManager
import androidx.room.Room
import com.afica.wallpaper.utils.FirebaseConfigManager
import com.afica.wallpaper.utils.SpManager
import com.nth.adslib.AdmobInterAdManager
import com.nth.adslib.AppOpenAdManager

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object AppModule {
    @Provides
    @Singleton
    fun provideSharedPreferences(@ApplicationContext appContext: Context): SharedPreferences {
        return PreferenceManager.getDefaultSharedPreferences(appContext)
    }

    @Provides
    @Singleton
    fun provideSpManager(@ApplicationContext context: Context): SpManager {
        return SpManager.getInstance(context)
    }


    @SplashAdInter
    @Provides
    fun provideSplashAdInterManager(@ApplicationContext context: Context): AdmobInterAdManager {
        return AdmobInterAdManager(BuildConfig.inter_splash, context = context, false)
    }

    @SplashAd2fInter
    @Provides
    fun provideSplashAd2fInterManager(@ApplicationContext context: Context): AdmobInterAdManager {
        return AdmobInterAdManager(BuildConfig.inter_splash_2f, context = context, false)
    }

    @AppOpenAd
    @Provides
    fun provideAppOpenAdManager(): AppOpenAdManager {
        return AppOpenAdManager(BuildConfig.appopen_resume)
    }

    @HomeAdInter
    @Provides
    fun provideHomeAdInterManager(@ApplicationContext context: Context): AdmobInterAdManager {
        return AdmobInterAdManager(BuildConfig.inter_home, context = context, true)
    }

    @Provides
    @Singleton
    fun provideFirebaseConfigManager(): FirebaseConfigManager {
        return FirebaseConfigManager()
    }


//    @Provides
//    @Singleton
//    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
//        return Room.databaseBuilder(
//            context,
//            AppDatabase::class.java,
//            AppDatabase.DATABASE_NAME
//        ).build()
//    }

}