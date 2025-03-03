package com.afica.wallpaper.component.main.ui.onboard

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.afica.wallpaper.R
import com.afica.wallpaper.databinding.FragmentOnboardBinding
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class OnboardFragment : Fragment() {
    lateinit var binding: FragmentOnboardBinding


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentOnboardBinding.inflate(inflater, container, false)
        val fragmentList = arrayListOf<Fragment>(
//            OnboardPage1Fragment(),
//            OnboardPage2Fragment(),
//            OnboardPage3Fragment()
        )

//        val adapter = OnboardingAdapter(
//            fragmentList,
//            requireActivity().supportFragmentManager,
//            lifecycle
//        )
//
//        val viewPager = binding.viewPager
//        viewPager.adapter = adapter
//        binding.viewPager.adapter = adapter
////        binding.viewPager.isUserInputEnabled = false // không cho trượt giữa các fragment
//
//// Kết nối ViewPager với Dot Indicator
//        binding.dotsIndicator.attachTo(binding.viewPager)
//
        return binding.root
    }


}