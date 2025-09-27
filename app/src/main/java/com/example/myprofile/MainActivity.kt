package com.example.myprofile

import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.palette.graphics.Palette
import com.example.myprofile.ui.theme.MyProfileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

                val bitmap = BitmapFactory.decodeResource(resources, R.drawable.rachel1)
                val palette = Palette.from(bitmap).generate()
                val vibrantColor = Color(palette.getVibrantColor(0xFF000000.toInt()))
                val mutedColor = Color(palette.getMutedColor(0xFF888888.toInt()))

   }
}

@Composable
fun Greeting(name: String, vibrantColor: Color, mutedColor: Color) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(vibrantColor)
            .padding(16.dp)
    ) {
        Text(
            text = "Hello $name!",
            color = mutedColor
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyProfileTheme {
        Greeting(
            name = "Android",
            vibrantColor = Color.Cyan,
            mutedColor = Color.Gray
        )
    }
}
