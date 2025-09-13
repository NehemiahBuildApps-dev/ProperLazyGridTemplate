package com.project.properlazygrid

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.project.properlazygrid.ui.theme.ProperLazyGridTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            ProperLazyGridTheme {
                val state = rememberLazyGridState(
//                    initialFirstVisibleItemIndex = 99
                )
                LazyVerticalGrid(
                    columns = GridCells.Fixed(5),
                    state = state,
//                    columns = GridCells.Adaptive(100.dp),
                    content = {
                       items(100) {i ->
                           Box(
                               modifier = Modifier
                                   .padding(8.dp)
                                   .aspectRatio(1f)
                                   .clip(RoundedCornerShape(5.dp))
                                   .background(Color.Green),
                               contentAlignment = Alignment.Center
                           ) {
                               Text(text = "Item $i")
                           }
                       }
                    }
                )
            }
        }
    }
}
