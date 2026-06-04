package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PhoneMarketplaceApp()
        }
    }
}

data class Phone(
    val name: String,
    val price: String,
    val image: String
)

@Composable
fun PhoneMarketplaceApp() {

    val phoneList = listOf(
        Phone(
            "iPhone 15 Pro",
            "Rp 18.999.000",
            "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9"
        ),
        Phone(
            "IPhone XR",
            "Rp 3.000.000",
            "https://images.unsplash.com/photo-1598327105666-5b89351aff97"
        ),
        Phone(
            "Xiaomi 14T ",
            "Rp 9.999.000",
            "https://images.unsplash.com/photo-1580910051074-3eb694886505"
        ),
        Phone(
            "OPPO Reno 11",
            "Rp 5.499.000",
            "https://images.unsplash.com/photo-1605236453806-6ff36851218e"
        )
    )

    MaterialTheme {

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFF5F5F5)
        ) {

            Column {

                Text(
                    text = "Phone Marketplace",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp)
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    items(phoneList) { phone ->
                        PhoneCard(phone)
                    }
                }
            }
        }
    }
}

@Composable
fun PhoneCard(phone: Phone) {

    val context = LocalContext.current

    Card(
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.background(Color.White)
        ) {

            Image(
                painter = rememberAsyncImagePainter(model = phone.image),
                contentDescription = phone.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .clip(
                        RoundedCornerShape(
                            topStart = 18.dp,
                            topEnd = 18.dp
                        )
                    ),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(12.dp)
            ) {

                Text(
                    text = phone.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = phone.price,
                    color = Color(0xFF1565C0),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        Toast.makeText(
                            context,
                            "${phone.name} ditambahkan ke keranjang",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(text = "Beli")
                }
            }
        }
    }
}