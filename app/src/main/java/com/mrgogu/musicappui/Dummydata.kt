package com.mrgogu.musicappui

import androidx.annotation.DrawableRes

data class Lib(
    @DrawableRes val icon: Int, val name: String
)
val libraries = listOf<Lib>(
    Lib(R.drawable.baseline_playlist_play_24," My Playlist"),
    Lib(R.drawable.baseline_album_24," Album"),
    Lib(R.drawable.baseline_mic_external_on_24," Artist"),
    Lib(R.drawable.baseline_audiotrack_24," Songs"),
    Lib(R.drawable.outline_calendar_view_day_24," Genre")
)