package com.example.myapplication.enums

import android.net.Uri

sealed class MediaDetailEffect {
    data class ShareImage(val uri: Uri) : MediaDetailEffect()
    object DownloadSuccess : MediaDetailEffect()
    data class Error(val message: String) : MediaDetailEffect()
}
