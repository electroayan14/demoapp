package com.example.myapplication.enums

import com.example.myapplication.uidata.MediaItem

sealed class HomeUiState {
    object List : HomeUiState()
    data class Detail(val item: MediaItem) : HomeUiState()
}
