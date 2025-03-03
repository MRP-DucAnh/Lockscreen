package com.afica.wallpaper.component.main.ui.show

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.viewpager2.widget.ViewPager2
import com.afica.wallpaper.R
import com.afica.wallpaper.base.activity.BaseActivity
import com.afica.wallpaper.data.database.AppMemmory
import com.afica.wallpaper.databinding.ActivityMainBinding
import com.afica.wallpaper.databinding.ActivityShowBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ShowActivity : BaseActivity<ActivityShowBinding>() {


    private val viewModel: ShowWallPapersViewModel by viewModels()
    private lateinit var viewPager: ViewPager2

    private lateinit var showPagerAdapter: ShowPagerAdapter

    override fun provideViewBinding(): ActivityShowBinding {
        return ActivityShowBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        super.initViews()

        viewBinding.viewPager.apply {
            // Hiển thị các item bên cạnh
            clipToPadding = false
            clipChildren = false
            offscreenPageLimit = 3 // Giữ các item xung quanh trong bộ nhớ

            // Tạo khoảng cách giữa các item
            setPageTransformer(OffsetPageTransformer(8)) // Điều chỉnh khoảng cách
        }

        viewBinding.toolBar.apply {
            tvTitle.visibility = View.GONE
            btnRight.setImageResource(R.drawable.show_share_icon)
        }
    }

    // Class tạo hiệu ứng hiển thị item tiếp theo
    private class OffsetPageTransformer(private val offset: Int) : ViewPager2.PageTransformer {
        override fun transformPage(page: View, position: Float) {
            val offsetPx = offset * position
            page.translationX = -offsetPx
            page.scaleY = 1 - 0.15f * kotlin.math.abs(position) // Hiệu ứng thu nhỏ
//            page.scaleY =  1f * kotlin.math.abs(position)
        }
    }

//    override fun initObserver() {
//        super.initObserver()
//
//        // Tải danh sách ảnh từ ViewModel
//        viewModel.loadImagesFromAssets(this)
//
//        // Quan sát dữ liệu từ ViewModel
//        viewModel.wallpapers.observe(this) { images ->
//            showPagerAdapter = ShowPagerAdapter(this)
//            showPagerAdapter.setData(ArrayList(images))
//
//            viewBinding.viewPager.apply {
//                adapter = showPagerAdapter
//
//                // Đặt vị trí của ViewPager2 theo ảnh đã chọn từ trước
//                setCurrentItem(AppMemmory.currentWallpapersPos, false)
//            }
//        }
//    }


    override fun initObserver() {
        super.initObserver()

        viewModel.loadImagesFromAssets(this)

        viewModel.wallpapers.observe(this) { images ->
            showPagerAdapter = ShowPagerAdapter(this).apply {
                setData(ArrayList(images))
            }

            viewBinding.viewPager.adapter = showPagerAdapter
            viewBinding.viewPager.setCurrentItem(AppMemmory.currentWallpapersPos, false)
        }
    }




}