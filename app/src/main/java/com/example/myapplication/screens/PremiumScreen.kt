package com.example.myapplication.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.grid.items
import com.example.myapplication.R
import com.example.myapplication.uidata.MediaItem

@Composable
fun PremiumScreen(){

    val items = listOf(
        MediaItem(1, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(2, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(3, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(4, R.drawable.empty_new_background_modern_design_260nw_2483718727, true),
        MediaItem(5, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(6, R.drawable.empty_new_background_modern_design_260nw_2483718727, true),
        MediaItem(7, R.drawable.empty_new_background_modern_design_260nw_2483718727, true),
        MediaItem(8, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(9, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(10, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(11, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(12, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(13, R.drawable.empty_new_background_modern_design_260nw_2483718727, false),
        MediaItem(14, R.drawable.empty_new_background_modern_design_260nw_2483718727, false)
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(1),
        contentPadding = PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items) { item ->
            MediaItemCard(item = item) {
                //have to implement
            }
        }
    }
}