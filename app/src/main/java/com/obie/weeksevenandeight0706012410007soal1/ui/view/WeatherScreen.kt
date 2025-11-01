package com.obie.weeksevenandeight0706012410007soal1.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.obie.weeksevenandeight0706012410007soal1.R
import com.obie.weeksevenandeight0706012410007soal1.ui.uistate.WeatherDataStatusUIState
import com.obie.weeksevenandeight0706012410007soal1.ui.viewmodel.WeatherViewModel
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.time.Instant
import java.time.ZoneId


@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel
) {
    val dataStatus = viewModel.weatherDataStatus

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.weather___home_2),
            contentDescription = "Starry night background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 50.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                OutlinedTextField(
                    value = viewModel.text,
                    onValueChange = { viewModel.text = it },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search Icon", tint = Color.White) },
                    placeholder = { Text("Enter city name...", color = Color.Gray) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White.copy(alpha = 0.05f),
                        unfocusedContainerColor = Color.White.copy(alpha = 0.05f),
                        focusedBorderColor = Color.White.copy(0.3f),
                        unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.width(8.dp))


                Button(
                    onClick = { viewModel.searchCity()},
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White.copy(alpha = 0.1f),
                        contentColor = Color.White
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                    contentPadding = PaddingValues(14.dp)
                ) {
                    Icon(Icons.Filled.Search, contentDescription = "Search Button")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Search")
                }
            }

            when(dataStatus){
                is WeatherDataStatusUIState.Loading -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Loading...",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
                is WeatherDataStatusUIState.Start -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = Color.LightGray,
                            modifier = Modifier.size(70.dp)
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "Search for a city to get started",
                            color = Color.LightGray,
                            fontSize = 16.sp
                        )
                    }
                }
                is WeatherDataStatusUIState.Error -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = "Warning",
                            tint = Color.Red,
                            modifier = Modifier.size(70.dp)
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "Oops! Something went wrong.",
                            color = Color.White,
                            fontSize = 20.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "${dataStatus.errorMessage} Not Found",
                            color = Color.LightGray,
                            fontSize = 16.sp
                        )
                    }
                }
                is WeatherDataStatusUIState.Success -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(30.dp),
                        contentPadding = PaddingValues(horizontal = 24.dp)
                    ) {
                        item {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.LocationOn,
                                    contentDescription = "Location Pin",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = dataStatus.data.name,
                                    color = Color.White,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }

                        item {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                val currentDate = LocalDate.now()
                                val dateFormatter = DateTimeFormatter.ofPattern("MMMM d", Locale.ENGLISH)

                                val currentTime = LocalTime.now()
                                val timeFormatter = DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH)

                                Text(
                                    text = currentDate.format(dateFormatter),
                                    color = Color.White,
                                    fontSize = 32.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Updated as of ${currentTime.format(timeFormatter)}",
                                    color = Color.LightGray,
                                    fontSize = 14.sp
                                )
                            }
                        }

                        item {
                            Spacer(modifier = Modifier.height(80.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    AsyncImage(
                                        model = viewModel.getWeatherIconUrl(
                                            dataStatus.data.weather[0].icon
                                        ),
                                        contentDescription = dataStatus.data.weather[0].description,
                                        modifier = Modifier.size(100.dp),
                                    )
                                    Text(
                                        text = dataStatus.data.weather[0].main,
                                        color = Color.White,
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Row {
                                        Text(
                                            text = dataStatus.data.main.temp.toInt().toString(),
                                            color = Color.White,
                                            fontSize = 80.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "°C",
                                            color = Color.White,
                                            fontSize = 80.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }

                                Image(
                                    painter = if(dataStatus.data.weather[0].main == "Rain") painterResource(id = R.drawable.blue_and_black_bold_typography_quote_poster_2)
                                    else if(dataStatus.data.weather[0].main == "Clear") painterResource(id = R.drawable.blue_and_black_bold_typography_quote_poster_3)
                                    else if (dataStatus.data.weather[0].main == "Clouds") painterResource(id = R.drawable.blue_and_black_bold_typography_quote_poster)
                                    else painterResource(id = R.drawable.blue_and_black_bold_typography_quote_poster_2),
                                    contentDescription = "Panda",
                                    modifier = Modifier.size(150.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(80.dp))
                        }


                        item {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {

                                    WeatherDetailItem(
                                        iconPainter = painterResource(id = R.drawable.icon_humidity),
                                        title = "HUMIDITY",
                                        value = "${dataStatus.data.main.humidity}%"
                                    )
                                    WeatherDetailItem(
                                        iconPainter = painterResource(id = R.drawable.icon_wind),
                                        title = "WIND",
                                        value = "${dataStatus.data.wind.speed.toInt()} km/h"
                                    )
                                    WeatherDetailItem(
                                        iconPainter = painterResource(id = R.drawable.icon_feels_like),
                                        title = "FEELS LIKE",
                                        value = "${dataStatus.data.main.feels_like.toInt()}°"
                                    )
                                }


                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    WeatherDetailItem(
                                        iconPainter = painterResource(id = R.drawable.vector_2),
                                        title = "RAIN FALL",
                                        value = "${dataStatus.data.rain?.`1h` ?: 0.0} mm"
                                    )
                                    WeatherDetailItem(
                                        iconPainter = painterResource(id = R.drawable.devices),
                                        title = "PRESSURE",
                                        value = "${dataStatus.data.main.pressure} hPa"
                                    )
                                    WeatherDetailItem(
                                        iconPainter = painterResource(id = R.drawable.cloud),
                                        title = "CLOUDS",
                                        value = "${dataStatus.data.clouds.all}%"
                                    )
                                }
                            }
                        }

                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Image(
                                        painter = painterResource(R.drawable.vector),
                                        contentDescription = "Sunrise",
                                        modifier = Modifier
                                            .width(25.dp)
                                            .height(25.dp)
                                    )
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(text = "SUNRISE", color = Color.LightGray)
                                    Spacer(modifier = Modifier.height(5.dp))
                                    val sunriseTime = Instant.ofEpochSecond(dataStatus.data.sys.sunrise.toLong())
                                        .atZone(ZoneId.systemDefault())
                                        .toLocalTime()
                                    val sunriseFormatter = DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH)
                                    Text(text = sunriseTime.format(sunriseFormatter).uppercase(), color = Color.White, fontWeight = FontWeight.Bold)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Image(
                                        painter = painterResource(R.drawable.vector_21png),
                                        contentDescription = "Sunset",
                                        modifier = Modifier
                                            .width(25.dp)
                                            .height(25.dp)
                                    )
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(text = "SUNSET", color = Color.LightGray)
                                    Spacer(modifier = Modifier.height(5.dp))
                                    val sunsetTime = Instant.ofEpochSecond(dataStatus.data.sys.sunset.toLong())
                                        .atZone(ZoneId.systemDefault())
                                        .toLocalTime()
                                    val sunsetFormatter = DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH)
                                    Text(text = sunsetTime.format(sunsetFormatter).uppercase(), color = Color.White, fontWeight = FontWeight.Bold)
                                }
                            }
                            Spacer(modifier = Modifier.height(30.dp))
                        }
                    }
                }
            }
        }
    }
}



@Composable
@Preview(showBackground = true, showSystemUi = true)
private fun WeatherScreenPreview() {
    WeatherScreen(viewModel())
}