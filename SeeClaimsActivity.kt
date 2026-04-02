package com.app.insuranceapplication.screens

import android.app.Activity
import android.widget.Toast
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.ClaimData
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding20
import com.app.insuranceapplication.screens.ui.theme.Padding5
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SeeClaimsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting24(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting24(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var claims by remember { mutableStateOf<List<ClaimData>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    // ✅ Fetch claims on start
    LaunchedEffect(Unit) {
        coroutineScope.launch(Dispatchers.IO) {
            try {
                val token = TokenDataStore.getToken(context)
                val response = RetrofitInstance.api.getClaims("Bearer $token")
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful && response.body()?.status == "success") {
                        claims = response.body()?.data ?: emptyList()
                    } else {
                        Toast.makeText(context, "Failed to fetch claims", Toast.LENGTH_SHORT).show()
                    }
                    isLoading = false
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                    isLoading = false
                }
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        if (isLoading) {
            // ✅ Loading indicator
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = Color(0xFF0077B6)
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                // Header
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(15.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.leftarrow),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(start = Padding5)
                                .size(Padding20)
                                .clickable {
                                    val activity = context as? Activity
                                    activity?.finish()
                                }
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(R.drawable.call_message),
                                contentDescription = null,
                                modifier = Modifier.size(35.dp)
                            )
                        }
                    }
                }

                // Heading
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp)
                    ) {
                        Text(
                            text = "See Claims",
                            color = Color.Black,
                            fontFamily = FontFamily(Font(R.font.roboto_medium)),
                            fontSize = 30.sp,
                            modifier = Modifier.padding(horizontal = 15.dp)
                        )
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(
                            text = "Check your filed claims and their status updates here",
                            color = Color.LightGray,
                            fontFamily = FontFamily(Font(R.font.roboto_medium)),
                            fontSize = 14.sp,
                            modifier = Modifier.padding(horizontal = 15.dp)
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }

                // ✅ Show Claims Data
                if (claims.isEmpty()) {
                    item {
                        Text(
                            text = "No claims found.",
                            color = Color.Gray,
                            fontSize = 16.sp,
                            modifier = Modifier
                                .padding(20.dp)
                                .align(Alignment.CenterHorizontally as Alignment)
                        )
                    }
                } else {
                    items(claims) { claim ->
                        ElevatedCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 15.dp, vertical = 8.dp),
                            colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                        ) {
                            Column(modifier = Modifier.padding(15.dp)) {
                                Text(
                                    text = "Policy: ${claim.policy_application_name}",
                                    fontSize = 18.sp,
                                    color = Color.Black,
                                    fontFamily = FontFamily(Font(R.font.roboto_medium))
                                )
                                Spacer(modifier = Modifier.height(5.dp))
                                Text("Claim Type: ${claim.claim_type}", color = Color.DarkGray)
                                Text("Status: ${claim.claim_status}", color = Color(0xFF0077B6))
                                Text("Amount: ₹${claim.claim_amount}", color = Color.Black)
                                Text("Settlement Date: ${claim.settlement_date}", color = Color.Gray)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview25() {
    InsuranceApplicationTheme {
        Greeting24("Android")
    }
}