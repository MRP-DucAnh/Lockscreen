package com.afica.wallpaper.component.main.ui.wallpapers

import android.content.Intent
import android.graphics.Rect
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.afica.wallpaper.R
import com.afica.wallpaper.base.fragment.BaseFragment
import com.afica.wallpaper.component.main.ui.show.ShowActivity
import com.afica.wallpaper.component.main.viewmodel.WallpapersViewModel
import com.afica.wallpaper.data.database.AppMemmory
import com.afica.wallpaper.databinding.FragmentWallpapersBinding

class WallpapersFragment : BaseFragment<FragmentWallpapersBinding>() {

    private lateinit var adapter: WallpapersAdapter
    private val viewModel: WallpapersViewModel by viewModels()

    override fun provideViewBinding(container: ViewGroup?): FragmentWallpapersBinding {
        return FragmentWallpapersBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        super.initViews()
        adapter = WallpapersAdapter(requireContext())
        viewBinding.rclWallpapers.layoutManager = GridLayoutManager(requireContext(), 3)
        viewBinding.rclWallpapers.adapter = adapter

        viewBinding.rclWallpapers.addItemDecoration(object : RecyclerView.ItemDecoration() {
            override fun getItemOffsets(
                outRect: Rect,
                view: View,
                parent: RecyclerView,
                state: RecyclerView.State
            ) {
                val spacing = 10 // Khoảng cách giữa các item
                outRect.left = spacing
                outRect.right = spacing
                outRect.bottom = spacing
            }
        })

        adapter.onClick =  { image ->
            AppMemmory.currentWallpapersPos = adapter.getItemPosition(image)
            val intent = Intent(requireContext(), ShowActivity::class.java)
            startActivity(intent)
        }
    }

    override fun initData() {
        super.initData()
        // Thêm các thao tác load dữ liệu tại đây
        viewModel.loadImagesFromAssets(requireContext())
    }

    override fun initObserver() {
        super.initObserver()
        // Thêm các thao tác lắng nghe dữ liệu tại đây
        viewModel.wallpapers.observe(viewLifecycleOwner) { images ->
            adapter.setData(ArrayList(images))
        }
    }


//    companion object {
//
//        fun newInstance(): WallpapersFragment {
//            return WallpapersFragment().apply {
//            }
//        }
//    }


}
