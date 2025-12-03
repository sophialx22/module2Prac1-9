package com.example.pr15
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.runtime.*
import androidx.compose.ui.text.font.FontWeight


@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(text = "FirstComposeProject") },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color(0xFF6200EE),
                            titleContentColor = Color.White
                        )
                    )
                },
                content = { paddingValues ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                            .background(Color.White),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Top
                    ) {


                        // Задание 6
                        WaterTracker()
                        Spacer(modifier = Modifier.height(16.dp))


                    }
                }
            )
        }
    }
}

// Задание 1
@Composable
fun Hello(name: String?) {
    Text(
        text = name ?: "Имя не задано",
        fontSize = 24.sp
    )
}

// Задание 2
@Composable
fun RoundHello() {
    Box(
        modifier = Modifier
            .size(200.dp)
            .clip(CircleShape)
            .background(Color.Yellow),
        contentAlignment = Alignment.Center
    ) {
        Hello(name = "София")
    }
}

// Задание 3
val sampleText = "Jetpack Compose — это современный набор инструментов для создания пользовательского интерфейса (UI) на Android, разработанный Google"

@Composable
fun TextVariant1() {
    Text(
        text = sampleText,
        color = Color.Green,
        fontSize = 16.sp,
        fontStyle = FontStyle.Italic,
        textAlign = TextAlign.Center,
        modifier = Modifier.padding(8.dp)
    )
}

@Composable
fun TextVariant2() {
    Text(
        text = sampleText,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.padding(8.dp)
    )
}

@Composable
fun TextVariant3() {
    Text(
        text = sampleText,
        fontSize = 24.sp,
        color = Color.Black,
        textAlign = TextAlign.Start,
        textDecoration = TextDecoration.Underline,
        modifier = Modifier
            .background(Color.Green)
            .padding(top = 48.dp, start = 8.dp, end = 8.dp)
    )
}

// Задание 4
@Composable
fun CustomButton() {
    Button(
        onClick = { },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.LightGray,
            contentColor = Color.Black
        )
    ) {
        Text(text = "Нажми меня")
    }
}

// Задание 5
@Composable
fun GrayContainerWithInitials() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(Color.Gray),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .padding(vertical = 16.dp)
                .aspectRatio(1f)
                .clip(CircleShape)
                .background(Color(0xFFFF8A65)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "AB",
                fontSize = 24.sp,
                color = Color.Black
            )
        }
    }
}

// Задание 6
@Composable
fun CircleTopRightSingle() {
    Box(
        modifier = Modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Black)
    ) {
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Circle",
            modifier = Modifier
                .size(48.dp) // исходный размер круга
                .align(Alignment.TopEnd) // правый верхний угол
        )
    }
}

@Composable
fun CircleCenterStretchSingle() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(Color.Blue),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Circle",
            modifier = Modifier
                .fillMaxSize(),
            colorFilter = ColorFilter.tint(Color(0xFF800080)),
            contentScale = ContentScale.FillBounds
        )
    }
}

// Задание 7
@Composable
fun ColumnA() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = "Имя: Евгений")
            Text(text = "Отчество: Андреевич")
            Text(text = "Фамилия: Лукашин")
            Text(text = "Мобильный телефон: +7 495 495 95 95")
            Text(text = "Адрес: г. Москва, 3-я улица Строителей, д. 25, кв. 12")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Image(
            painter = painterResource(id = R.drawable.image1),
            contentDescription = "Image 1",
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            contentScale = ContentScale.FillWidth
        )
        Image(
            painter = painterResource(id = R.drawable.image2),
            contentDescription = "Image 2",
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp),
            contentScale = ContentScale.FillWidth
        )
        Image(
            painter = painterResource(id = R.drawable.image3),
            contentDescription = "Image 3",
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            contentScale = ContentScale.FillWidth
        )
    }
}

@Composable
fun ContactRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Gray)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = "Имя: Евгений")
            Text(text = "Отчество: Андреевич")
            Text(text = "Фамилия: Лукашин")
            Text(text = "Мобильный телефон: +7 495 495 95 95")
            Text(text = "Адрес: г. Москва, 3-я улица Строителей, д. 25, кв. 12")
        }

        Image(
            painter = painterResource(id = R.drawable.star),
            contentDescription = "Favorite",
            modifier = Modifier.size(24.dp)
        )
    }
}

// Задание 8
val primaryColor = Color(0xFF6200EE)
val secondaryColor = Color(0xFF03DAC5)
val buttonTextColor = Color.White

@Composable
fun WaterTracker() {
    var waterCount by remember { mutableStateOf(0) }
    var consecutiveDays by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = { waterCount += 250 },
                colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
            ) {
                Text(
                    text = "+250 мл",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = buttonTextColor
                )
            }

            Button(
                onClick = {
                    if (waterCount >= 1500) {
                        consecutiveDays += 1
                    } else {
                        consecutiveDays = 0
                    }
                    waterCount = 0
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
            ) {
                Text(
                    text = "Завершить день",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "Дней подряд ≥1500 мл: $consecutiveDays",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
    }
}

