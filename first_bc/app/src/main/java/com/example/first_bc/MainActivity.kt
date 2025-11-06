package com.example.first_bc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.ui.text.style.TextAlign

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RectangleApp()
        }
    }
}

@Composable
fun RectangleApp() {
    val rectangles = rememberSaveable { mutableStateListOf<Int>() }
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val baseSize = if (isLandscape) maxWidth else maxHeight
        val columnsCount = if (isLandscape) 4 else 3
        val boxHeight = baseSize * 0.15f
        val buttonHeight = baseSize * 0.09f
        val mainPadding = baseSize * 0.02f
        val smallPadding = baseSize * 0.003f
        val borderWidth = baseSize * 0.0025f
        val buttonBottomPadding = baseSize * 0.06f

        Column(modifier = Modifier.fillMaxSize()) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(columnsCount),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Color.White)
                    .statusBarsPadding()
                    .navigationBarsPadding(),
                verticalArrangement = Arrangement.spacedBy(smallPadding),
                horizontalArrangement = Arrangement.spacedBy(smallPadding),
                contentPadding = PaddingValues(
                    start = mainPadding,
                    top = mainPadding,
                    end = mainPadding,
                    bottom = buttonHeight + buttonBottomPadding + 16.dp
                )
            ) {
                items(rectangles) { number ->
                    val color = if (number % 2 == 0) Color.Blue else Color.Red
                    Box(
                        modifier = Modifier
                            .height(boxHeight)
                            .fillMaxWidth()
                            .background(color)
                            .border(borderWidth, Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = (number - 1).toString(),
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Button(
                onClick = { rectangles.add(rectangles.size + 1) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = mainPadding,
                        top = mainPadding,
                        end = mainPadding,
                        bottom = buttonBottomPadding
                    )
                    .height(buttonHeight)
                    .navigationBarsPadding(),
            ) {
                Text(
                    text = "+",
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
