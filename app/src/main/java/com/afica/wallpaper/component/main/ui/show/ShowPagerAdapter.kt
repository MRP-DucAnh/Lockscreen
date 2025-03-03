package com.afica.wallpaper.component.main.ui.show

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.afica.wallpaper.base.adapter.BaseAdapter
import com.afica.wallpaper.databinding.ItemShowWallpaperBinding
import com.afica.wallpaper.databinding.ItemWallpaperBinding
import com.bumptech.glide.Glide

class ShowPagerAdapter(
    private val context: Context
) : BaseAdapter<String, ItemShowWallpaperBinding>() {


    override fun provideViewBinding(parent: ViewGroup): ItemShowWallpaperBinding {
        return ItemShowWallpaperBinding.inflate(LayoutInflater.from(context),parent,false)
    }

    override fun binData(viewBinding: ItemShowWallpaperBinding, item: String) {
        super.binData(viewBinding, item)
        Glide.with(context).load(item).into(viewBinding.imgWallpaper)
        // Bắt sự kiện click
        viewBinding.root.setOnClickListener {
            onClick?.invoke(item)
        }
    }
}
