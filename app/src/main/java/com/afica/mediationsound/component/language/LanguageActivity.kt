package com.afica.mediationsound.component.language

import android.text.Editable
import android.text.TextWatcher
import androidx.activity.viewModels
import com.afica.mediationsound.R
import com.afica.mediationsound.base.activity.BaseActivity
import com.afica.mediationsound.component.main.MainActivity
import com.afica.mediationsound.databinding.ActivityLanguageBinding
import com.afica.mediationsound.domain.layer.LanguageModel
import com.afica.mediationsound.utils.SpManager
import com.afica.mediationsound.utils.setAppLanguage
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class LanguageActivity : BaseActivity<ActivityLanguageBinding>() {
    private var selectLanguageModel: LanguageModel? = null
    private val viewModel: LanguageViewModel by viewModels()
    private val languageAdapter = LanguageAdapter()

    @Inject
    lateinit var spManager: SpManager

    override fun provideViewBinding(): ActivityLanguageBinding {
        return ActivityLanguageBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        viewBinding.rclLanguage.adapter = languageAdapter
        languageAdapter.onClick = {
            languageAdapter.selectLanguage(it.languageCode)
            languageAdapter.selectedLanguage()?.let { languageModel ->
                selectLanguageModel = languageModel
            }
        }

        viewBinding.toolBar.btnLeft.setOnClickListener {
            finish()
        }
        viewBinding.toolBar.tvTitle.text = resources.getString(R.string.language)
        viewBinding.toolBar.btnRight.setImageResource(R.drawable.ic_done)
        viewBinding.toolBar.btnRight.setOnClickListener {
            selectLanguageModel?.let {
                spManager.saveLanguage(it)
                setAppLanguage(it.languageCode)
                MainActivity.startNewTask(this@LanguageActivity)
            }
        }

        viewBinding.edSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                viewModel.search(viewBinding.edSearch.text.toString())
            }

            override fun afterTextChanged(p0: Editable?) {

            }

        })
    }

    override fun initObserver() {
        viewModel.listLanguageLive.observe(this) {
            languageAdapter.setData(ArrayList(it))
            languageAdapter.selectLanguage(spManager.getLanguage().languageCode)
            if (viewModel.listLanguage == null) {
                viewModel.listLanguage = it
            }
        }
    }

    override fun initData() {
        viewModel.loadListLanguage()
    }
}