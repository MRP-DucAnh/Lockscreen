package com.afica.wallpaper.component.main.ui.wallpapers

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import com.afica.wallpaper.base.adapter.BaseAdapter
import com.afica.wallpaper.data.database.AppMemmory
import com.afica.wallpaper.databinding.ItemWallpaperBinding
import com.bumptech.glide.Glide

class WallpapersAdapter(
    private val context: Context
) : BaseAdapter<String, ItemWallpaperBinding>() {

    override fun provideViewBinding(parent: ViewGroup): ItemWallpaperBinding {
        return ItemWallpaperBinding.inflate(LayoutInflater.from(context), parent, false)
    }

    override fun binData(viewBinding: ItemWallpaperBinding, item: String) {
        Glide.with(context).load(item).into(viewBinding.imgWallpaper)
        // Bắt sự kiện click
        viewBinding.root.setOnClickListener {
            onClick?.invoke(item)
        }
    }


}
