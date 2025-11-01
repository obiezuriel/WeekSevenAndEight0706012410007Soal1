package com.obie.weeksevenandeight0706012410007soal1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.obie.weeksevenandeight0706012410007soal1.ui.theme.WeekSevenAndEight0706012410007Soal1Theme
import com.obie.weeksevenandeight0706012410007soal1.ui.view.WeatherScreen
import com.obie.weeksevenandeight0706012410007soal1.ui.viewmodel.WeatherViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeekSevenAndEight0706012410007Soal1Theme {
                WeatherScreen(viewModel())
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WeekSevenAndEight0706012410007Soal1Theme {
        Greeting("Android")
    }
}