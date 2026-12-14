package com.example.jetpack2.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SearchScreen() {
    var city by remember { mutableStateOf("") }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MapBrown)
    ) {
        val width = maxWidth
        val height = maxHeight

        MapPin(width * 0.18f, height * 0.14f, 24.dp, 0.5f)
        MapPin(width * 0.62f, height * 0.17f, 26.dp, 0.7f)
        MapPin(width * 0.43f, height * 0.27f, 52.dp, 0.95f)
        MapPin(width * 0.82f, height * 0.30f, 28.dp, 0.7f)
        MapPin(width * 0.08f, height * 0.40f, 24.dp, 0.55f)
        MapPin(width * 0.68f, height * 0.43f, 22.dp, 0.5f)
        MapPin(width * 0.26f, height * 0.47f, 18.dp, 0.4f)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(14.dp))
            DotsGrid(color = Color(0xFFFFD9A8))
            Spacer(modifier = Modifier.height(44.dp))
            Text(
                text = "FIND THE RIGHT DOG FOR YOU",
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFFF6D7AE),
                fontSize = 12.sp,
                letterSpacing = 1.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
                .background(Color.White)
                .padding(horizontal = 24.dp, vertical = 26.dp)
        ) {
            Text(
                text = "Let's get this right",
                modifier = Modifier.fillMaxWidth(),
                color = DarkBrown,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(22.dp))
            OutlinedTextField(
                value = city,
                onValueChange = { city = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Enter City, State, or ZIP", fontSize = 14.sp) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.LocationOn,
                        contentDescription = null,
                        tint = PetOrange
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(28.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = TrackBeige,
                    unfocusedBorderColor = TrackBeige,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = DarkBrown,
                    unfocusedTextColor = DarkBrown,
                    focusedPlaceholderColor = MutedBrown,
                    unfocusedPlaceholderColor = MutedBrown,
                    cursorColor = PetOrange
                )
            )
            Spacer(modifier = Modifier.height(12.dp))
            DistanceRow()
            Spacer(modifier = Modifier.height(22.dp))
            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PetBrown)
            ) {
                Text(
                    text = "FIND PETS",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}

@Composable
private fun MapPin(x: Dp, y: Dp, size: Dp, alpha: Float) {
    Icon(
        imageVector = Icons.Rounded.LocationOn,
        contentDescription = null,
        tint = Color(0xFFFFC46B).copy(alpha = alpha),
        modifier = Modifier
            .offset(x = x, y = y)
            .size(size)
    )
}

@Composable
private fun DistanceRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, TrackBeige, RoundedCornerShape(28.dp))
            .padding(horizontal = 20.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = "Distance", color = MutedBrown, fontSize = 11.sp)
            Text(
                text = "100 miles",
                color = PetOrange,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
        StepButton("−")
        Spacer(modifier = Modifier.width(6.dp))
        StepButton("+")
        Spacer(modifier = Modifier.width(8.dp))
        Icon(
            imageVector = Icons.Rounded.ExpandMore,
            contentDescription = null,
            tint = PetOrange
        )
    }
}

@Composable
private fun StepButton(symbol: String) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .background(Color(0xFF5C5C5C), RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = symbol,
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
