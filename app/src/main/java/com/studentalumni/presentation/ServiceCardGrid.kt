package com.studentalumni.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.studentalumni.R
import com.studentalumni.data.Service

@Composable
fun ServiceCardGrid() {
    val services = listOf(
        Service("Recharge", "Electricity, loan EMI", R.drawable.ic_launcher_foreground),
        Service("Travel & stays", "Flight, train & bus", R.drawable.ic_launcher_foreground),
        Service("Commute", "FASTag, metro & NCMC", R.drawable.ic_launcher_foreground),
        Service("Loans", "Personal, bike, gold & free credit score", R.drawable.ic_launcher_foreground),
        Service("Insurance", "Motor, health, life, travel & more", R.drawable.ic_launcher_foreground)
    )

    LazyVerticalGrid(
        modifier = Modifier
            .heightIn(min = 0.dp, max = 1000.dp),
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        userScrollEnabled = false
    ) {
        itemsIndexed(services) { _, service ->
            ServiceCard(service)
        }
    }
}

@Composable
fun ServiceCard(service: Service) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.3f),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.align(Alignment.TopStart)
            ) {
                Text(service.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(service.subtitle, color = Color.Gray, fontSize = 13.sp)
            }

            Image(
                painter = painterResource(id = service.iconRes),
                contentDescription = null,
                modifier = Modifier
                    .padding(top = 60.dp)
                    .align(Alignment.BottomEnd)
                    .size(60.dp)
            )
        }
    }
}