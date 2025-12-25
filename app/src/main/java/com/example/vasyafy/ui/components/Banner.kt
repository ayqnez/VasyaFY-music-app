package com.example.vasyafy.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vasyafy.R

@Composable
fun AlbumBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(110.dp)
                .clip(RoundedCornerShape(30.dp))
                .background(Color(0xFF1DB954))
        )
        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(top = 20.dp, start = 20.dp, end = 60.dp)
        ) {
            Text(
                text = "New Playlist",
                color = Color.White,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Happier Than Ever",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 22.sp,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Billie Eilish",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 14.sp
            )
        }
        Image(
            painter = painterResource(id = R.drawable.test),
            contentDescription = "Artist",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(148.dp)
        )
    }
}

