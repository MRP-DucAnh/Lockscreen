package com.afica.wallpaper.component.main.ui.onboard

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import com.afica.wallpaper.R
import com.afica.wallpaper.base.fragment.BaseFragment
import com.afica.wallpaper.databinding.FragmentOnboardBinding
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class OnboardFragment : BaseFragment<FragmentOnboardBinding>()  {

    private val viewModel: OnboardViewModel by activityViewModels() // <-- Dùng chung ViewModel với Activity

    companion object {
        fun newInstance(position: Int): OnboardFragment {
            val fragment = OnboardFragment()
            val args = Bundle()
            args.putInt("position", position)
            fragment.arguments = args
            return fragment
        }
    }

    override fun provideViewBinding(container: ViewGroup?): FragmentOnboardBinding {
        return FragmentOnboardBinding.inflate(layoutInflater)
    }

    override fun initObserver() {
        super.initObserver()
        // Quan sát giá trị của currentOnboardScreenLive để cập nhật ảnh
        viewModel.currentOnboardScreenLive.observe(viewLifecycleOwner) { position ->
            when (position) {
                0 -> viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_1)
                1 -> viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_2)
                2 -> viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_3)
                else -> viewBinding.topImg.setImageResource(R.drawable.onboard_top_img_1)
            }
        }
    }

}