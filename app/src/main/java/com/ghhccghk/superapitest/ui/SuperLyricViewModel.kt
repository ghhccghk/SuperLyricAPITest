package com.ghhccghk.superapitest.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.hchen.superlyricapi.ISuperLyric
import com.hchen.superlyricapi.SuperLyricData
import com.hchen.superlyricapi.SuperLyricTool
import kotlinx.coroutines.flow.MutableStateFlow

class SuperLyricViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val context = application

    private val _lyric = MutableStateFlow("暂无歌词")
    val lyric = _lyric

    private val _translation = MutableStateFlow("")
    val translation = _translation

    private val _extra = MutableStateFlow("")
    val extra = _extra

    private val _registered = MutableStateFlow(false)
    val registered = _registered

    private val _base64Icon = MutableStateFlow("")
    val base64Icon = _base64Icon

    private val iSuperLyric = object : ISuperLyric.Stub() {
        override fun onSuperLyric(data: SuperLyricData) {
            _lyric.value = data.lyric
            _translation.value = data.translation ?: ""
            _base64Icon.value = data.base64Icon
            _extra.value = "delay: " + data.delay  + "\npackageName: " + data.packageName + "\nmediaMetadata:" + data.mediaMetadata.toString() + "\nextra: " + data.extra.toString()
        }

        override fun onStop(data: SuperLyricData) {
            _base64Icon.value = data.base64Icon
            _extra.value = "delay: " + data.delay + "\npackageName: " + data.packageName + "\nmediaMetadata:" + data.mediaMetadata.toString() + "\nextra: " + data.extra.toString()
        }
    }

    fun register() {
        if (!_registered.value) {
            SuperLyricTool.registerSuperLyric(context, iSuperLyric)
            _registered.value = true
        }
    }

    fun unregister() {
        if (_registered.value) {
            SuperLyricTool.unregisterSuperLyric(context, iSuperLyric)
            _registered.value = false
        }
    }

    override fun onCleared() {
        // 自动清理
        unregister()
    }
}
