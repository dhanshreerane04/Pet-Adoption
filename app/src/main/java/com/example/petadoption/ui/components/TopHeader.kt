package com.example.petadoption.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.petadoption.R
import com.example.petadoption.ui.theme.DarkOrange
import com.example.petadoption.ui.theme.MoreSugarFontFamily
import androidx.compose.foundation.layout.offset

@Composable
fun TopHeader() {
    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.app_logo),
            contentDescription = "App Logo",
            modifier = Modifier.size(70.dp).offset(x = -15.dp, y = 10.dp)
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
}
