package com.afica.wallpaper.component.splash

import android.animation.ValueAnimator
import android.content.Intent
import androidx.core.animation.addListener
import com.afica.wallpaper.base.activity.BaseActivity
import com.afica.wallpaper.component.language.LanguageActivity
import com.afica.wallpaper.component.main.MainActivity
import com.afica.wallpaper.component.main.ui.home.HomeActivity
import com.afica.wallpaper.component.main.ui.onboard.OnboardActivity
import com.afica.wallpaper.databinding.ActivitySplashBinding
import com.afica.wallpaper.utils.SpManager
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
                goToMainScreen()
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

}
