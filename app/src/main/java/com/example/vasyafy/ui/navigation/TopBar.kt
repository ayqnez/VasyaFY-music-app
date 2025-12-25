package com.example.vasyafy.ui.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.vasyafy.R
import com.example.vasyafy.ui.theme.AppBackground

@Composable
fun TopBar(
    onSearchClick: () -> Unit = {},
    onMenuClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(86.dp)
            .background(
                color = AppBackground
            )
    ) {
//        IconButton(
//            onClick = onSearchClick,
//            modifier = Modifier.align(Alignment.CenterStart)
//        ) {
//            Icon(
//                imageVector = Icons.Filled.Search,
//                contentDescription = "Search",
//                tint = Color.White
//            )
//        }
        Image(
            painter = painterResource(id = R.drawable.logo2),
            contentDescription = "Spotify Logo",
            modifier = Modifier
                .align(Alignment.Center)
        )
//        IconButton(
//            onClick = onMenuClick,
//            modifier = Modifier.align(Alignment.CenterEnd)
//        ) {
//            Icon(
//                imageVector = Icons.Filled.MoreVert,
//                contentDescription = "Menu",
//                tint = Color.White
//            )
//        }
    }
}
