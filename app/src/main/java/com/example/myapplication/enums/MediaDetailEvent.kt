package com.example.myapplication.enums

sealed class MediaDetailEvent {
    object Download : MediaDetailEvent()
    object Share : MediaDetailEvent()
}
