package com.atdev.petgram

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.atdev.petgram.ui.theme.PetgramTheme
data class PostData(
    val username: String,
    val timeAgo: String,
    val imageRes: Int,
    val caption: String,
    val description: String,
    val likes: Int


)

val posts = listOf(
    PostData(
        username = "aniket",
        timeAgo = "15m",
        imageRes = R.drawable.ic_launcher_background,
        caption = "Exploring Compose UI!",
        description = "Checkout my latest UI built with Jetpack Compose.",
        likes = 129
    ),
    PostData(
        username = "rhea",
        timeAgo = "30m",
        imageRes = R.drawable.ic_launcher_background,
        caption = "Beautiful morning",
        description = "Woke up to an amazing sunrise today.",
        likes = 242
    ),
    PostData(
        username = "ashish",
        timeAgo = "1h",
        imageRes = R.drawable.ic_launcher_background,
        caption = "Started Android journey",
        description = "Excited to learn Android development in Kotlin.",
        likes = 415
    ),
    PostData(
        username = "sneha",
        timeAgo = "2h",
        imageRes = R.drawable.ic_launcher_background,
        caption = "Weekend getaway",
        description = "Escaping the city for some peace and nature.",
        likes = 388
    ),
    PostData(
        username = "gaurav",
        timeAgo = "3h",
        imageRes = R.drawable.ic_launcher_background,
        caption = "New release!",
        description = "My new app is live, check it out on Play Store.",
        likes = 532
    )
)
@Composable
fun HomeScreenContent(){
    InstagramPostScreen()
}




@Preview(showSystemUi =true)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InstagramPostScreen() {

        Column(
            modifier = Modifier
                .background(Color.White)
                .fillMaxSize()
        ) {
            TopAppBar(
                title = { Text("Instagram", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { /* Menu action */ }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Menu")
                    }
                }
            )
            StoryHighlightsBar()
            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn {
                items(posts.size) { index ->
                    var post = posts[index]
                    InstagramPostCard(
                        username = post.username,
                        timeAgo = post.timeAgo,
                        imageRes = post.imageRes,
                        caption = post.caption,
                        description = post.description,
                        likes = post.likes
                    )
                }
            }

    }
}

@Composable
fun StoryHighlightsBar() {
    val stories = listOf(
        "_aditya_ka...",
        "patare.har...",
        "_its_sam...",
        "ezsnippet",
        "oxy.satvikj...",
        "er.jadhav_..."
    )
    LazyRow(
        modifier = Modifier
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .fillMaxWidth()
    ) {
        items(stories.size) { index ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(Color.LightGray)
                        .border(2.dp, Color.Magenta, CircleShape)
                )
                Text(
                    stories[index],
                    fontSize = 11.sp,
                    modifier = Modifier.width(60.dp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
        }
    }
}

@Composable
fun InstagramPostCard(
    username: String,
    timeAgo: String,
    imageRes: Int,
    caption: String,
    description: String,
    likes: Int
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Color.Gray)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(username, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    Text(timeAgo, color = Color.Gray, fontSize = 12.sp)
                }
            }
            Box {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = "Post",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(320.dp),
                    contentScale = ContentScale.Crop
                )
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(90.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Black.copy(alpha = 0.9f))
                            )
                        )
                ) {
                    Text(
                        text = caption,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(8.dp)
                            .background(Color(0xAA171B1D), shape = RoundedCornerShape(5.dp))
                            .padding(horizontal = 4.dp, vertical = 4.dp)
                    )
                }
            }
            Text(
                "$likes likes", fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                fontSize = 14.sp
            )
            Text(
                buildAnnotatedString {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(username) }
                    append(" ")
                    append(description)
                },
                fontSize = 14.sp,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

//@Preview(showSystemUi = true)
//@Composable
//fun InstagramPostScreenPreview() {
//    PetgramTheme {
//        InstagramPostScreen()
//    }
//}