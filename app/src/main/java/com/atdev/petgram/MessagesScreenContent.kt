package com.atdev.petgram

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MessagesScreenContent() {
    Column(
        modifier = Modifier
            .background(Color(0xFF181931))
            .fillMaxSize()
            .padding(top = 20.dp)
    ) {
        // Header
        Text(
            "aniket.vr",
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        // Search Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .height(40.dp)
                .background(Color(0xFF222339), shape = CircleShape)
        ) {
            Text(
                "Ask Meta AI or search",
                color = Color(0xFFAAAAAA),
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 20.dp)
            )
        }
        // Messages List (Mocked)
        Text(
            "Messages",
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 16.dp, top=8.dp)
        )
        LazyColumn {
            items(5) { i ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp, horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color.Gray)
                    )
                    Column(Modifier.padding(start = 10.dp)) {
                        Text("User $i", fontWeight = FontWeight.Bold, color = Color.White)
                        Text("${2 + i} new messages · ${i*3 + 1}h", color = Color(0xFFAAAAAA), fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

