package com.afica.wallpaper.component.main.ui.onboard

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.afica.wallpaper.base.viewmodel.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class OnboardViewModel@Inject constructor(
    @ApplicationContext private val context: Context) :BaseViewModel() {
    private val _currentOnboardScreenLive = MutableLiveData(0)
    val currentOnboardScreenLive: LiveData<Int> = _currentOnboardScreenLive
    val currentOnboard: Int get() = _currentOnboardScreenLive.value ?: 0
    fun setCurrent(position: Int) {
        _currentOnboardScreenLive.value = position
    }
}