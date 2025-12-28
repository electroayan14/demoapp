package com.example.myapplication.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.myapplication.R
import com.example.myapplication.enums.HomeUiState
import com.example.myapplication.uidata.MediaItem

@Composable
fun HomeScreen() {

    var homeState by remember {
        mutableStateOf<HomeUiState>(HomeUiState.List)
    }

    val items = listOf(
        MediaItem(1, R.drawable.empty_new_background_modern_design_260nw_2483718727, true),
        MediaItem(2, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(3, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(4, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(5, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(6, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(7, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(8, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(9, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(10, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(11, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(12, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(13, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(14, R.drawable.empty_new_background_modern_design_260nw_2483718727, false)
    )


    when (val state = homeState) {
        HomeUiState.List -> {
            MediaListScreen(
                items = items,
                onItemClick = {
                    homeState = HomeUiState.Detail(it)
                }
            )
        }

        is HomeUiState.Detail -> {
            MediaDetailScreen(
                item = state.item,
            )
        }
    }
}