package com.mrgogu.musicappui


import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable

import androidx.compose.foundation.lazy.grid.GridCells

import com.mrgogu.musicappui.ui.theme.BrowserItem

@Composable
fun BrowseScreen(){
    val categories = listOf("Hits","Pop","Workout","Love","Nature","Drive", "BassBoosted")

    LazyVerticalGrid(columns = GridCells.Fixed(2))
    {
        items(categories)
        {
            cat ->
            BrowserItem(cat = cat, drawable = R.drawable.baseline_lunch_dining_24)
        }
    }
}