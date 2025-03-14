package com.afica.wallpaper.component.main.ui.onboard

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class OnboardPagerAdapter(activity: AppCompatActivity) : FragmentStateAdapter(activity) {
    private val fragmentList = listOf(
        OnboardFragment.newInstance(0),
        OnboardFragment.newInstance(1),
        OnboardFragment.newInstance(2),
        OnboardFragment.newInstance(3)
    )


    override fun getItemCount(): Int = fragmentList.size

    override fun createFragment(position: Int): Fragment = fragmentList[position]
}
