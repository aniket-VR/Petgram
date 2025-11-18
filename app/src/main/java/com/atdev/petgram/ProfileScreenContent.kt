package com.atdev.petgram



import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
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

import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview


@Preview(showBackground = true, backgroundColor = 0xFF09090E)
@Composable
fun ProfileScreenContent() {
    InstagramProfileScreen(
        profilePhoto = painterResource(R.drawable.ic_launcher_background) // Replace with your drawable
    )
}


@Composable
fun InstagramProfileScreen(
    username: String = "aniket.vr",
    name: String = "Aniket V R",
    posts: Int = 2,
    followers: Int = 220,
    friends: Int = 205,
    profilePhoto: Painter,
    isPrivate: Boolean = true,
    note: String? = "Weekend plans?",
    completeProfilePercent: String = "3 OF 4 COMPLETE"
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF09090E))
    ) {
        // Top bar
        Row(
            Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(R.drawable.ic_launcher_background), // Your lock drawable
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(3.dp))
                Text(username, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                Icon(Icons.Default.ArrowDropDown, tint = Color.White, contentDescription = null)
            }
            // Notifications

            IconButton(onClick = {}) {


                Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
            }
        }

        // Profile picture and stats
        Row(
            Modifier
                .fillMaxWidth()
                .padding(top = 6.dp, start = 16.dp, end = 16.dp)
        ) {
            Box {
                Image(
                    painter = profilePhoto,
                    contentDescription = "Profile Photo",
                    modifier = Modifier
                        .size(90.dp)
                        .clip(CircleShape)
                        .border(2.dp, Color.Black, CircleShape)
                )

            }
            Spacer(Modifier.width(14.dp))
            Column {
                Text(name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(Modifier.height(8.dp))
                Row(Modifier
                    .fillMaxWidth(),verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f),horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(posts.toString(), color = Color.White, fontWeight = FontWeight.Bold)
                        Text("posts", color = Color(0xFFA6A6A6), fontSize = 12.sp)
                    }

                    Column(modifier = Modifier.weight(1f),horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(followers.toString(), color = Color.White, fontWeight = FontWeight.Bold)
                        Text("followers", color = Color(0xFFA6A6A6), fontSize = 12.sp)
                    }

                    Column(modifier = Modifier.weight(1f),horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(friends.toString(), color = Color.White, fontWeight = FontWeight.Bold)
                        Text("friends", color = Color(0xFFA6A6A6), fontSize = 12.sp)
                    }
                }
            }
        }

        // Username and edit/share buttons
        Spacer(Modifier.height(14.dp))
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
                .height(IntrinsicSize.Min),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF29292D))
            ) {
                Text("Edit profile", color = Color.White)
            }
            Spacer(Modifier.width(8.dp))
            Button(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF29292D))
            ) {
                Text("Share profile", color = Color.White)
            }
            Spacer(Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .sizeIn(minHeight = ButtonDefaults.MinHeight) // MinHeight to match vertical height
                    .align(Alignment.CenterVertically)
            ) {
                IconButton(
                    onClick = {},

                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White)
                }
            }
        }



        // Tabs (posts/grid, reposts, tagged)  — mimic with Row and icons
        Spacer(Modifier.height(8.dp))
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            IconButton(onClick = {}) { Icon(ImageVector.vectorResource(R.drawable.outline_grid_on_24), null, tint = Color.White) }
            IconButton(onClick = {}) { Icon(ImageVector.vectorResource(R.drawable.outline_repeat_24), null, tint = Color.White) }
            IconButton(onClick = {}) { Icon(ImageVector.vectorResource(R.drawable.outline_account_box_24), null, tint = Color.White) }
        }
        Divider(color = Color(0xFF29292D), thickness = 1.dp)

        // Posts grid (replace with your real data)
        Row(
            Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(Modifier.weight(1f).aspectRatio(1f).background(Color.DarkGray))
            Spacer(Modifier.width(8.dp))
            Box(Modifier.weight(1f).aspectRatio(1f).background(Color.Gray))
        }

        // Complete profile

    }
}
