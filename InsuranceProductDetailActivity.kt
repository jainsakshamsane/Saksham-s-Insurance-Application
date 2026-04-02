package com.app.insuranceapplication.screens

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.TabRowDefaults.Divider
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.PolicyAppRequest
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class InsuranceProductDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val name = intent.getStringExtra("name")
        val type_id = intent.getStringExtra("type_id")
        val type = intent.getStringExtra("type")
        val premium = intent.getDoubleExtra("premium", 0.0)
        val coverage = intent.getDoubleExtra("coverage", 0.0)
        val features = intent.getStringExtra("features")
        val terms = intent.getStringExtra("terms")
        val logo = intent.getStringExtra("logo")
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting22(
                        name = name ?: "",
                        type_id = type_id?.toIntOrNull() ?: 1,
                        type = type ?: "",
                        premium = premium,
                        coverage = coverage,
                        features = features ?: "",
                        terms = terms ?: "",
                        logo = logo ?: "",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting22(name: String,
               type_id: Int,
               type: String,
               premium: Double,
               coverage: Double,
               features: String,
               terms: String,
               logo: String, modifier: Modifier = Modifier) {

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                painter = painterResource(R.drawable.leftarrow),
                contentDescription = "Back",
                modifier = Modifier
                    .size(20.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { (context as? Activity)?.finish() }
            )

            Icon(
                painter = painterResource(R.drawable.phone),
                contentDescription = "Help",
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Insurance Product",
            style = Heading,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(start = 5.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF6F6F6))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            if (logo.isNotEmpty()) {
                Image(
                    painter = rememberAsyncImagePainter(logo),
                    contentDescription = name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(10.dp))
                )
            }

            Text(name, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("Type: $type", color = Color.Gray)
            Text("Premium: ₹$premium", color = Color(0xFF1565C0))
            Text("Coverage: ₹$coverage", color = Color(0xFF2E7D32))
            Divider()
            Text("Features:", fontWeight = FontWeight.Bold)
            Text(features)
            Divider()
            Text("Terms:", fontWeight = FontWeight.Bold)
            Text(terms)

            Button(
                onClick = {
                    val scope = CoroutineScope(Dispatchers.IO)
                    val currentDate = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())

                    val request = PolicyAppRequest(
                        insurance_product_id = type_id,
                        application_status = "Pending",
                        submission_date = currentDate
                    )

                    scope.launch {
                        try {
                            val token = TokenDataStore.getToken(context)
                            val response = RetrofitInstance.api.createPolicyApplication("Bearer $token", request)
                            if (response.isSuccessful) {
                                val body = response.body()
                                CoroutineScope(Dispatchers.Main).launch {
                                    Toast.makeText(context, body?.message ?: "Success", Toast.LENGTH_SHORT).show()
                                }
                            } else {
                                CoroutineScope(Dispatchers.Main).launch {
                                    Toast.makeText(context, "Error: ${response.code()}", Toast.LENGTH_SHORT).show()
                                }
                            }
                        } catch (e: Exception) {
                            CoroutineScope(Dispatchers.Main).launch {
                                Toast.makeText(context, "Failed: ${e.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clip(RoundedCornerShape(10.dp))
            ) {
                Text("Purchase", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview23() {
    InsuranceApplicationTheme {
        Greeting22(
            name = "Health Insurance Plus",
            type_id = 1,
            type = "Health Insurance",
            premium = 2500.0,
            coverage = 500000.0,
            features = "• Free medical checkups\n• Cashless hospitalization\n• Family coverage included",
            terms = "• Policy valid for 1 year\n• Renewal required before expiry\n• Subject to company terms",
            logo = "https://example.com/sample_logo.png")
    }
}