package com.nth.adslib

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatRatingBar
import androidx.core.view.isVisible
import com.google.android.gms.ads.nativead.MediaView
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView


abstract class BaseNativeAdView(context: Context, attrs: AttributeSet?) : FrameLayout(context, attrs) {

    open fun setNativeAd(nativeAd: NativeAd) {

        val icon = nativeAd.icon
        val starRating = nativeAd.starRating
        val title = nativeAd.headline
        val callAction = nativeAd.callToAction
        val price = nativeAd.price
        val subTitle = nativeAd.body
        val advertiser = nativeAd.advertiser

        if (icon != null) {
            getIconView().setImageDrawable(icon.drawable)
            getIconView().visibility = View.VISIBLE
            getIconView().setOnClickListener { getCallActionButtonView().performClick() }
        } else {
            getIconView().visibility = View.GONE
        }

        if (advertiser != null) {
            getAdvertiser()?.text = advertiser
            getAdvertiser()?.isVisible = true
        } else {
            getAdvertiser()?.isVisible = false
        }

        if (starRating != null && starRating > 0f) {
            getRatingView()?.rating = starRating.toFloat()
            getRatingView()?.isVisible = true
        } else {
            getRatingView()?.isVisible = false
        }

        getViewContainerRate_Price()?.isVisible = (!((starRating == null || starRating <= 0f) && price == null))

        if (subTitle != null) {
            getSubTitleView()?.text = subTitle
            getSubTitleView()?.visibility = View.VISIBLE
        } else {
            getSubTitleView()?.visibility = View.GONE
        }

        if (title != null) {
            getTitleView().text = title
            getTitleView().isSelected = true
            getTitleView().visibility = View.VISIBLE
        } else {
            getTitleView().visibility = View.GONE
        }

        if (callAction != null) {
            getCallActionButtonView().text = callAction
            getCallActionButtonView().visibility = View.VISIBLE
        } else {
            getCallActionButtonView().visibility = View.GONE
        }


        if (price != null) {
            getPriceView()?.text = price
            getPriceView()?.visibility = View.VISIBLE
        } else {
            getPriceView()?.visibility = View.GONE
        }

        if (getMediaView() != null) {
            getAdView().mediaView = getMediaView()
        }

        getAdView().callToActionView = getCallActionButtonView()
        getAdView().headlineView = getTitleView()
        getAdView().bodyView = getSubTitleView()
        getAdView().setNativeAd(nativeAd)
    }


    abstract fun getTitleView(): TextView
    abstract fun getSubTitleView(): TextView?
    open fun getRatingView(): AppCompatRatingBar?=null
    abstract fun getIconView(): ImageView
    abstract fun getPriceView(): TextView?
    abstract fun getCallActionButtonView(): TextView
    open fun getViewContainerRate_Price(): View ?= null

    abstract fun getAdView(): NativeAdView

    open fun getMediaView(): MediaView? = null
    open fun getAdvertiser(): TextView? = null

}