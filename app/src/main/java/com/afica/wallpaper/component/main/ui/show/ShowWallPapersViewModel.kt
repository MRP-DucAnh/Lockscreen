package com.afica.wallpaper.component.main.ui.show

import android.content.Context
import android.content.res.AssetManager
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.afica.wallpaper.base.viewmodel.BaseViewModel

class ShowWallPapersViewModel :BaseViewModel() {
    private val _wallpapers = MutableLiveData<List<String>>()
    val wallpapers: LiveData<List<String>> get() = _wallpapers

    fun loadImagesFromAssets(context: Context) {
        showLoading(true)

        val assetManager: AssetManager = context.assets
        val imageList = try {
            assetManager.list("imgs")?.map { "file:///android_asset/imgs/$it" } ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }

        _wallpapers.postValue(imageList)
        showLoading(false)
    }

}