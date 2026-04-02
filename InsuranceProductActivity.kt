package com.app.insuranceapplication.screens

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import coil.compose.rememberAsyncImagePainter
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.InsuranceProduct
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding100
import com.app.insuranceapplication.screens.ui.theme.Padding25
import com.app.insuranceapplication.screens.ui.theme.Textthree
import com.app.insuranceapplication.screens.ui.theme.Texttwo
import com.app.insuranceapplication.screens.ui.theme.textname
import com.app.insuranceapplication.screens.ui.theme.textname1
import com.google.accompanist.flowlayout.FlowRow

class InsuranceProductActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Make the status bar white and icons dark
        window.statusBarColor = android.graphics.Color.WHITE
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            val context = LocalContext.current
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        androidx.compose.material3.Surface(
                            tonalElevation = 14.dp, // elevation shadow
                            shadowElevation = 14.dp, // extra shadow
                            color = Color.White
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color.White)
                                    .clickable {
                                        val intent = Intent(context, AddInsuranceProduct::class.java)
                                        context.startActivity(intent)
                                        startActivity(intent)
                                    }
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Add Insurance Product",
                                    color = Color.Black,
                                    fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Greeting17(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting17(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(16.dp)
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(28.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    // Back Icon (Left)
                    Icon(
                        painter = painterResource(R.drawable.back_icon),
                        contentDescription = null,
                        modifier = Modifier
                            .size(Padding25)
                            .clickable {
                                val activity = context as? Activity
                                activity?.finish()
                            }
                    )

                    Spacer(modifier = Modifier.width(15.dp)) // spacing between icon and text

                    // Title (right after back icon)
                    Text(
                        text = "Insurance Products",
                        color = Color.Black,
                        fontFamily = FontFamily(Font(R.font.roboto_bold)),
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                }

                // Right Icon (remains on the far right)
                Icon(
                    painter = painterResource(R.drawable.info_ins),
                    contentDescription = "Edit",
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(24.dp)
                        .clickable {
                            // handle click
                        }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        var products by remember { mutableStateOf<List<InsuranceProduct>>(emptyList()) }
        var isLoading by remember { mutableStateOf(false) }
        var errorMessage by remember { mutableStateOf<String?>(null) }

        // Fetch data once when this composable enters composition
        LaunchedEffect(Unit) {
            isLoading = true
            errorMessage = null
            try {
                val resp = RetrofitInstance.api.getinsuranceproducts()
                products = resp.data
            } catch (t: Throwable) {
                errorMessage = t.localizedMessage ?: "Unknown error"
            } finally {
                isLoading = false
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        when {
            isLoading -> {
                Text("Loading products...")
            }
            errorMessage != null -> {
                Text("Error: $errorMessage", color = Color.Red)
            }
            products.isNotEmpty() -> {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    products.forEach { product ->
                        ProductItem(product = product, context = context)
                    }
                }
            }
            else -> {
                Text("No products found")
            }
        }
    }
}

@Composable
fun ProductItem(product: InsuranceProduct, context: android.content.Context) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Color.White)
            .clickable {
                val intent = Intent(context, InsuranceProductDetailActivity::class.java)
                intent.putExtra("name", product.name)
                intent.putExtra("type_id", product.product_type)
                intent.putExtra("type", product.product_type_name)
                intent.putExtra("premium", product.premium_amount)
                intent.putExtra("coverage", product.coverage_amount)
                intent.putExtra("features", product.features)
                intent.putExtra("terms", product.terms)
                intent.putExtra("logo", product.logo)
                context.startActivity(intent)
            }
            .padding(12.dp)
    ) {
        // show logo
        if (!product.logo.isNullOrBlank()) {
            androidx.compose.foundation.Image(
                painter = rememberAsyncImagePainter(product.logo),
                contentDescription = product.name,
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(6.dp))
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(product.name ?: "N/A", fontWeight = FontWeight.Bold)
            Text("Premium: ₹${product.premium_amount ?: 0.0}")
            Text("Coverage: ₹${product.coverage_amount ?: 0.0}")
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview18() {
    InsuranceApplicationTheme {
        Greeting17("Android")
    }
}