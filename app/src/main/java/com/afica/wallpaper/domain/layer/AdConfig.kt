package com.afica.wallpaper.domain.layer

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class AdConfig(
    @SerializedName("inter_splash") @Expose var enableInterSplash: Boolean = true,
    @SerializedName("native_language") @Expose var enableNativeLanguage: Boolean = true,
    @SerializedName("native_language_s2") @Expose var enableNativeLanguageS2: Boolean = true,
    @SerializedName("native_onboarding") @Expose var enableNativeOnBoarding: Boolean = true,
    @SerializedName("native_permission") @Expose var enableNativePermission: Boolean = true,
    @SerializedName("native_create_event") @Expose var enableNativeCreateEvent: Boolean = true,
    @SerializedName("native_event_detail") @Expose var enableNativeEventDetail: Boolean = true,
    @SerializedName("app_open") @Expose var enableAppOpen: Boolean = true,
    @SerializedName("inter_home") @Expose var enableInterHome: Boolean = true,
    @SerializedName("banner_splash") @Expose var enableBannerSplash: Boolean = true,
    @SerializedName("banner_splash_all_screen") @Expose var enableBannerSplashAllScreen: Boolean = true,
    @SerializedName("collapsible_home") @Expose var enableCollapsibleHome: Boolean = true,
//    @SerializedName("collapsible_year") @Expose var enableCollapsibleYear: Boolean = true,
//    @SerializedName("collapsible_week") @Expose var enableCollapsibleWeek: Boolean = true,
//    @SerializedName("collapsible_day") @Expose var enableCollapsibleDay: Boolean = true,
//    @SerializedName("collapsible_reminder") @Expose var enableCollapsibleReminder: Boolean = true,
    @SerializedName("collapsible_event") @Expose var enableCollapsibleEvent: Boolean = true,
    @SerializedName("native_full_screen") @Expose var enableNativeFullscreen: Boolean = true
)