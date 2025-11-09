package com.example.midtermassigment

import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class CartActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF8F8F8)) {
                    MyCartScreen()
                }
            }
        }
    }
}

@Composable
fun MyCartScreen() {
    val context = LocalContext.current
    val activity = context as? ComponentActivity  // უსაფრთხო cast
    val oilBitmap = try { context.assets.open("oilicon.png").use { BitmapFactory.decodeStream(it) } } catch (e: Exception) { null }

    val pricePerItem = activity?.intent?.getIntExtra("PRODUCT_PRICE", 120) ?: 120
    var quantity by remember { mutableStateOf(1) }
    val total = pricePerItem * quantity

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF8F8F8))) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .padding(start = 20.dp, top = 30.dp)
                    .size(50.dp)
                    .background(Color.White, CircleShape)
                    .border(1.5.dp, Color(0xFFE0E0E0), CircleShape)
                    .clickable { activity?.finish() }
                    .align(Alignment.TopStart),
                contentAlignment = Alignment.Center
            ) {
                Text("<", color = Color.LightGray, fontSize = 32.sp)
            }

            Text(
                "My Cart",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 170.dp, top = 38.dp).align(Alignment.TopStart)
            )
        }

        Spacer(Modifier.height(60.dp))

        CartItemRow(
            image = oilBitmap,
            title = "Oil",
            desc = "This product is very important and most seller",
            price = "$pricePerItem$",
            qty = quantity,
            onQtyChange = { newQty -> if (newQty >= 1) quantity = newQty },
            onDelete = { quantity = 0 }
        )

        Spacer(Modifier.weight(1f))

        Column(
            modifier = Modifier.fillMaxWidth()
                .background(Color.White, RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
                .padding(horizontal = 24.dp, vertical = 28.dp)
        ) {
            Text("Subtotal ($quantity items)", color = Color(0xFF666666), fontSize = 16.sp)
            Spacer(Modifier.height(6.dp))
            Divider(color = Color(0xFFF0F0F0))
            Spacer(Modifier.height(14.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Total", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("$total $", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFF9900))
            }

            Spacer(Modifier.height(26.dp))

            Button(
                onClick = {
                    val intent = Intent(context, PaymentSuccessActivity::class.java)
                    context.startActivity(intent)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9900)),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth().height(60.dp)
            ) {
                Text("Place Order", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun CartItemRow(
    image: android.graphics.Bitmap?,
    title: String,
    desc: String,
    price: String,
    qty: Int,
    onQtyChange: (Int) -> Unit,
    onDelete: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(Color.White),
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 5.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Box(
                modifier = Modifier
                    .width(140.dp)
                    .height(170.dp)
                    .background(Color.White, RoundedCornerShape(10.dp))
            ) {
                if (image != null) {
                    Image(
                        bitmap = image.asImageBitmap(),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Spacer(modifier = Modifier.width(5.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(desc, fontSize = 15.sp, color = Color(0xFF666666), maxLines = 2)
                Text(price, fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFFFF9900))

                Spacer(modifier = Modifier.height(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { if (qty > 1) onQtyChange(qty - 1) }, modifier = Modifier.size(40.dp)) {
                        Box(modifier = Modifier.fillMaxSize().background(Color(0xFFE5E5E5), CircleShape), contentAlignment = Alignment.Center) {
                            Text("-", fontSize = 26.sp, color = Color(0xFF444444), fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))
                    Text(" $qty ", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(10.dp))

                    IconButton(onClick = { onQtyChange(qty + 1) }, modifier = Modifier.size(40.dp)) {
                        Box(modifier = Modifier.fillMaxSize().background(Color(0xFFE5E5E5), CircleShape), contentAlignment = Alignment.Center) {
                            Text("+", fontSize = 24.sp, color = Color(0xFF444444), fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.width(25.dp))

                    IconButton(onClick = onDelete) {
                        Icon(Icons.Outlined.Delete, contentDescription = "Delete", tint = Color(0xFFFF4444), modifier = Modifier.size(34.dp))
                    }
                }
            }
        }
    }
}
