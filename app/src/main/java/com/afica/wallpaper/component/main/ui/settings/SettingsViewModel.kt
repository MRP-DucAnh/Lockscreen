package com.afica.wallpaper.component.main.ui.settings

import android.content.Context
import android.provider.Settings.Global.getString
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.afica.wallpaper.R
import com.afica.wallpaper.base.viewmodel.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject


@HiltViewModel
class SettingsViewModel @Inject constructor(
    @ApplicationContext private val context: Context
) : BaseViewModel() {


    private val _settingsItems = MutableLiveData<List<SettingsItem>>()
    val settingsItems: LiveData<List<SettingsItem>> get() = _settingsItems

    init {
        loadSettings()
    }

    private fun loadSettings() {
        val items = listOf(
            SettingsItem(1,context.getString(R.string.setting_language),R.drawable.settings_icon_language ),
            SettingsItem(2,context.getString(R.string.setting_ratingus), R.drawable.settings_icon_ratingus ),
            SettingsItem(3,context.getString(R.string.setting_shareapp), R.drawable.settings_icon_share ),
            SettingsItem(4,context.getString(R.string.setting_privacy), R.drawable.settings_icon_privacy ),
            SettingsItem(5,context.getString(R.string.setting_terms), R.drawable.settings_icon_term )
        )
        _settingsItems.value = items
    }
}