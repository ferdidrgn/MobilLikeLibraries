package com.example.test

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.test.ui.theme.AnimatedColorTextTheme
import androidx.compose.ui.platform.LocalDensity

class ReorderableLazyColumnActivity : ComponentActivity() {
    //Sürükle Bırak yöntemi ile itemların yerini değiştirme
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnimatedColorTextTheme {
                val items = remember { (1..20).map { "Item $it" }.toMutableStateList() }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    val density = LocalDensity.current
                    ReorderableLazyColumn(
                        items = items,
                        key = { it },
                        itemPxHeight = with(density) { 80.dp.toPx().toInt() }
                    ) { item, isDragging ->
                        ReorderableItem(item, isDragging)
                    }
                }
            }
        }
    }
}

@Composable
fun ReorderableItem(item: String, isDragging: Boolean) {
    val bgColor = if (isDragging) Color(0xFFBB86FC) else Color(0xFF6200EE)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .background(bgColor, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = item,
            color = Color.White,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
