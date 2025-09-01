package com.example.petadoption.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.petadoption.R
import com.example.petadoption.ui.theme.DarkOrange
import com.example.petadoption.ui.theme.MoreSugarFontFamily

@Composable
fun TopHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Left section: logo + text
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.app_logo),
                contentDescription = "App Logo",
                modifier = Modifier
                    .size(70.dp)
                    .offset(x = -15.dp, y = 10.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Ado-pet",
                fontFamily = MoreSugarFontFamily,
                fontSize = 26.sp,
                fontWeight = FontWeight.Normal,
                color = DarkOrange,
                modifier = Modifier.offset(x = -20.dp, y = 10.dp)
            )
        }

        // Right section: profile image with border
        Box(
            modifier = Modifier
                .size(44.dp) // total size (image + border space)
                .offset(x = 0.dp, y = 10.dp), // move both image + ring together
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_profile),
                contentDescription = "Profile",
                modifier = Modifier
                    .size(40.dp) // actual profile picture size
                    .clip(CircleShape) // makes it circular
                    .border(2.dp, Color(0xFFbf592b), CircleShape) // border ring
            )
        }

    }
}
