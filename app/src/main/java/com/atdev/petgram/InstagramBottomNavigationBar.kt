package com.atdev.petgram

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.vectorResource


data class BottomNavItem(val label: String, val icon: ImageVector)

@Composable
fun InstagramBottomNavigationBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    height: Dp = 56.dp,
    iconSize: Dp = 28.dp
) {
    val temp =Icon( imageVector = Icons.Filled.Home,
        contentDescription = "Home")
    val items = listOf(
        BottomNavItem("Home", Icons.Filled.Home),
        BottomNavItem("Reels", ImageVector.vectorResource(R.drawable.outline_smart_display_24)),
        BottomNavItem("Messages", Icons.Filled.Send),
        BottomNavItem("Search", Icons.Filled.Search),
        BottomNavItem("Profile", Icons.Filled.AccountCircle)
    )



    Surface(
        color = Color.Black, // Change to match your theme
        modifier = modifier
            .fillMaxWidth()
            .height(height)

    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxSize()
        ) {
            items.forEachIndexed { index, item ->
                IconButton(
                    onClick = { onTabSelected(index) },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label,
                        tint = if (selectedTab == index) Color.White else Color.Gray,
                        modifier = Modifier.size(iconSize)
                    )
                }
            }
        }
    }
}
