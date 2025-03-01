package com.afica.mediationsound.component.splash

import android.animation.ValueAnimator
import android.content.Intent
import androidx.core.animation.addListener
import com.afica.mediationsound.base.activity.BaseActivity
import com.afica.mediationsound.component.main.MainActivity
import com.afica.mediationsound.databinding.ActivitySplashBinding
import com.afica.mediationsound.utils.SpManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class SplashActivity : BaseActivity<ActivitySplashBinding>() {
    private var progressAnimator: ValueAnimator? = null

    private val delayTime = 5000L

    @Inject
    lateinit var spManager: SpManager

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
        runProgress()
    }

    private fun runProgress() {
        progressAnimator = ValueAnimator.ofInt(0, 100).apply {
            duration = delayTime
            addUpdateListener {
//                binding.progressBar.progress = it.animatedValue as Int
            }
            addListener(onEnd = {
//                showInterAd(firebaseConfigManager.enableInterSplash, admobInterAdManager, firebaseConfigManager, action = {
////                    gotoMainScreen()
//                }, adClose = {
//                    gotoMainScreen()
//                })
                gotoMainScreen()
            })
        }
        progressAnimator?.start()
    }

    private fun gotoMainScreen() {
//        if (spManager.getShowOnBoarding()) {
//            startActivity(Intent(this, OnBoardingActivity::class.java))
//            spManager.saveOnBoarding()
//        } else {
            startActivity(Intent(this, MainActivity::class.java))
//        }
        finish()
    }
}