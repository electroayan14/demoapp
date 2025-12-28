package com.example.myapplication.viewmodels

import android.app.Application
import android.graphics.BitmapFactory
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.enums.MediaDetailEffect
import com.example.myapplication.enums.MediaDetailEvent
import com.example.myapplication.utlis.HelperUtils.saveImageToCache
import com.example.myapplication.utlis.HelperUtils.saveImageToDownloads
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class MediaDetailViewModel(
    private val application: Application
) : AndroidViewModel(application) {

    private val _effect = MutableSharedFlow<MediaDetailEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: MediaDetailEvent, imageRes: Int) {
        when (event) {
            MediaDetailEvent.Download -> downloadImage(imageRes)
            MediaDetailEvent.Share -> shareImage(imageRes)
        }
    }

    private fun shareImage(imageRes: Int) {
        try {
            val bitmap = BitmapFactory.decodeResource(
                application.resources,
                imageRes
            )

            val uri = saveImageToCache(
                application,
                bitmap,
                "shared_image"
            )

            viewModelScope.launch {
                _effect.emit(MediaDetailEffect.ShareImage(uri))
            }
        } catch (e: Exception) {
            sendError(e)
        }
    }

    private fun downloadImage(imageRes: Int) {
        try {
            val bitmap = BitmapFactory.decodeResource(
                application.resources,
                imageRes
            )

            saveImageToDownloads(application, bitmap)

            viewModelScope.launch {
                _effect.emit(MediaDetailEffect.DownloadSuccess)
            }
        } catch (e: Exception) {
            sendError(e)
        }
    }

    private fun sendError(e: Exception) {
        viewModelScope.launch {
            _effect.emit(
                MediaDetailEffect.Error(
                    e.message ?: "Something went wrong"
                )
            )
        }
    }
}
