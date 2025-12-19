package com.studentalumni

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.HorizontalPagerIndicator
import com.google.accompanist.pager.rememberPagerState
import com.studentalumni.data.UserProfile
import com.studentalumni.presentation.RewardsCardGrid
import com.studentalumni.presentation.ServiceCardGrid
import com.studentalumni.ui.theme.StudentAlumniTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentAlumniTheme {
                PhonePeHomeScreen()
            }
        }
    }
}

data class ServiceItem(val title: String, val iconUrl: String)

val services = listOf(
    ServiceItem("Recharge", "https://img.icons8.com/fluency/48/000000/phone.png"),
    ServiceItem("Electricity", "https://img.icons8.com/fluency/48/000000/gas.png"),
    ServiceItem("DTH", "https://img.icons8.com/fluency/48/000000/tv.png")
)

val user = UserProfile(
        name = "Ravi Sharma",
        phone = "+91 98765 43210",
        profileImageUrl = "https://via.placeholder.com/150.png?text=User"
    )


@Composable
fun ServicesGrid() {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 0.dp, max = 1000.dp)
            .wrapContentHeight()
            .padding(8.dp),
        userScrollEnabled = false,
        contentPadding = PaddingValues(8.dp)
    ) {
        itemsIndexed(services) { _, item ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(8.dp)
            ) {
                Image(
                    painter = rememberAsyncImagePainter(item.iconUrl),
                    contentDescription = item.title,
                    modifier = Modifier.size(48.dp)
                )

                Text(
                    modifier = Modifier.padding(top = 12.dp),
                    text = item.title,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }

    }
}

@Composable
fun PhonePeHomeScreen() {
    Scaffold(
        bottomBar = { BottomNavigationBar() },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top header
            item {
                ProfileSection(user)
            }

            item {
                Spacer(Modifier.height(16.dp))
            }

            item {
                ServicesGrid()
            }

            item {
                ServiceCardGrid()
            }

            item {
                BannerCarousel()
            }

            item {
                RewardsCardGrid()
            }
        }
    }
}

@Composable
fun BottomNavBar() {
    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Home") },
            selected = true,
            onClick = {}
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Search, contentDescription = null) },
            label = { Text("Search") },
            selected = false,
            onClick = {}
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Email, contentDescription = null) },
            label = { Text("Chat") },
            selected = false,
            onClick = {}
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.AccountCircle, contentDescription = null) },
            label = { Text("Profile") },
            selected = false,
            onClick = {}
        )

    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(
        containerColor = Color.White
    ) {
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
            label = { Text("Search") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.AddCircle, contentDescription = "Scan") },
            label = { Text("Scan") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Notifications, contentDescription = "Alerts") },
            label = { Text("Alerts") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Menu, contentDescription = "More") },
            label = { Text("More") }
        )
    }
}

@Composable
fun BannerCarousel() {
    val banners = listOf(
        "https://via.placeholder.com/400x150.png?text=Banner+1",
        "https://via.placeholder.com/400x150.png?text=Banner+2",
        "https://via.placeholder.com/400x150.png?text=Banner+3"
    )

    val pagerState = rememberPagerState()
    LaunchedEffect(Unit) {
        while (true) {
            delay(3000)
            val next = (pagerState.currentPage + 1) % banners.size
            pagerState.animateScrollToPage(next)
        }
    }

    Column {
        HorizontalPager(
            count = banners.size,
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
        ) { page ->
            Card(
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxSize()
            ) {
                Image(
                    painter = rememberAsyncImagePainter(banners[page]),
                    contentDescription = "Banner $page",
                    contentScale = ContentScale.Crop
                )
            }
        }

        HorizontalPagerIndicator(
            pagerState = pagerState,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 8.dp)
        )
    }
}

@Composable
fun ProfileSection(user: UserProfile) {
    Row(
        modifier = Modifier
            .background(color = colorResource(id = R.color.purple_500))
            .fillMaxWidth()
            .height(150.dp)
            .padding(16.dp)
    ) {
        Image(
            painter = rememberAsyncImagePainter(user.profileImageUrl),
            contentDescription = "Profile Image",
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.LightGray),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.weight(1f))

        Icon(
            imageVector = Icons.Default.Info,
            tint = Color.White,
            contentDescription = "Settings",
            modifier = Modifier
                .size(24.dp)
                .clickable {
                    // Handle settings click here
                }
        )
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewPhonePeUI() {
    PhonePeHomeScreen()
}