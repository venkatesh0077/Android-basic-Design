package com.studentalumni.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun BottomSheet(
    selectedItem: Int,
    onItemSelected: (Int) -> Unit,
    onQrClicked: () -> Unit
) {
    val items = listOf("Home", "Search", "", "Alerts", "History")
    val icons = listOf(
        Icons.Default.Home,
        Icons.Default.Search,
        null,
        Icons.Default.Notifications,
        Icons.Default.Email
    )

    Box {
        BottomAppBar(
            tonalElevation = 6.dp,
            containerColor = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
        ) {
            items.forEachIndexed { index, label ->
                if (index == 2) {
                    Spacer(modifier = Modifier.weight(1f)) // Middle space for QR button
                } else {
                    val icon = icons[index]!!
                    val isSelected = selectedItem == index
                    val iconTint = if (isSelected) Color.Black else Color.Gray

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onItemSelected(index) }
                            .padding(top = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = iconTint
                        )
                        Text(
                            text = label,
                            color = iconTint,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}