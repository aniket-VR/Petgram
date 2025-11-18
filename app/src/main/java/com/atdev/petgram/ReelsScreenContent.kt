package com.atdev.petgram
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButton

import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.*


//@Composable
//fun ReelsScreenContent () {
//    // Vertical Reels-like view
//    Column(modifier = Modifier
//        .background(Color.Black)
//        .fillMaxSize()) {
//        // Top Bar (Reels/Friends)
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(top = 14.dp, bottom = 2.dp, start = 16.dp, end = 16.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text(
//                "Reels",
//                color = Color.White,
//                fontWeight = FontWeight.Bold,
//                modifier = Modifier.padding(end = 12.dp)
//            )
//            Text(
//                "Friends",
//                color = Color.Gray,
//                modifier = Modifier
//                    .background(Color(0x55000000), shape = CircleShape)
//                    .padding(horizontal = 8.dp, vertical = 2.dp)
//            )
//        }
//        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
//            Text(
//                "Your Reel Feed Here",
//                color = Color.White,
//                modifier = Modifier.align(Alignment.Center)
//            )
//        }
//    }
//}

@Composable
fun ReelsScreenContent(){
    var isFollowing by remember { mutableStateOf(false) }
    var progress by remember { mutableStateOf(0.4f) }

    ReelVideoOverlay(
        likeCount = 1234,
        commentCount = 56,
        sendCount = 23,
        ownerName = "aniket.vr",
        likedBy = listOf("user1", "user2", "user3"),
        isFollowing = isFollowing,
        onLikeClick = { /* Handle like */ },
        onCommentClick = { /* Handle comment */ },
        onSendClick = { /* Handle send/share */ },
        onFollowClick = { isFollowing = !isFollowing },
        onMoreClick = { /* Handle more options */ },
        onSongClick = { /* Handle song click */ },
        progress = progress,
        songName = "Song Name",
        artistName = "Artist Name"
    )
}
@Composable
fun ReelVideoOverlay(
    likeCount: Int,
    commentCount: Int,
    sendCount: Int,
    ownerName: String,
    likedBy: List<String>,
    isFollowing: Boolean,
    onLikeClick: () -> Unit,
    onCommentClick: () -> Unit,
    onSendClick: () -> Unit,
    onFollowClick: () -> Unit,
    onMoreClick: () -> Unit,
    onSongClick: () -> Unit,
    progress: Float, // 0f to 1f
    songName: String,
    artistName: String
) {
    Box(
        modifier = Modifier
            .fillMaxSize()

    ) {
        // Video content (replace with your video player)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            // Your video player goes here
            Text(
                "Video Player",
                color = Color.White,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // Right side: Like, Comment, Send, Follow, More
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                
        ) {
            // Like
            IconButton(onClick = onLikeClick) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Like",
                    tint = Color.White
                )
            }
            Text(
                likeCount.toString(),
                color = Color.White,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Comment
            IconButton(onClick = onCommentClick) {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Comment",
                    tint = Color.White
                )
            }
            Text(
                commentCount.toString(),
                color = Color.White,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Send
            IconButton(onClick = onSendClick) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Send",
                    tint = Color.White
                )
            }
            Text(
                sendCount.toString(),
                color = Color.White,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Follow
            IconButton(onClick = onFollowClick) {
                Icon(
                    imageVector = if (isFollowing) Icons.Default.Check else Icons.Default.Add,
                    contentDescription = if (isFollowing) "Following" else "Follow",
                    tint = Color.White
                )
            }
            Text(
                if (isFollowing) "Following" else "Follow",
                color = Color.White,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // More (three dots)
            IconButton(onClick = onMoreClick) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "More",
                    tint = Color.White
                )
            }
        }

        // Bottom left: Owner info, progress, song
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 16.dp, bottom = 16.dp)
        ) {
            // Owner info
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Color.Gray)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    ownerName,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Liked by ${likedBy.joinToString(", ")}",
                color = Color.White,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(8.dp))
            // Progress bar
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp),
                color = Color.White,
                trackColor = Color.Gray
            )

            Spacer(modifier = Modifier.height(8.dp))
            // Song info
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = "Song",
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    "$songName • $artistName",
                    color = Color.White,
                    fontSize = 12.sp,
                    modifier = Modifier.clickable(onClick = onSongClick)
                )
            }
        }
    }
}
