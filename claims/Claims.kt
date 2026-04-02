package com.app.insuranceapplication.screens.claims

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.claims.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Heading
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.ripple

data class Claim(val name: String, val date: String)

class Claims : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                ClaimsUI()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClaimsUI() {
    var selectedTab by remember { mutableStateOf("Your plans") }
    var showBottomSheet by remember { mutableStateOf(false) }

    val context = LocalContext.current

    val claims = remember {
        mutableStateListOf(
            Claim("Car Accident", "2025-08-15"),
            Claim("Health Insurance Claim", "2025-08-10")
        )
    }

    val plans = remember {
        listOf(
            "Contact an insurer",
            "Know how to file a claim",
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.info_ins),
                    contentDescription = "Info",
                    tint = Color(0xFF1976D2),
                    modifier = Modifier.size(32.dp)
                )
                Icon(
                    painter = painterResource(id = R.drawable.info_ins),
                    contentDescription = "Scan",
                    tint = Color.Black,
                    modifier = Modifier.size(28.dp)
                )
            }

            Text(
                text = "No policies yet? 🤔",
                fontSize = 20.sp,
                style = Heading,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Let's figure out how we can still help you",
                fontSize = 12.sp,
                fontFamily = FontFamily(Font(R.font.roboto_regular)),
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Custom Selection Tabs with Box Style
            var selectedTab by remember { mutableStateOf("Your plans") }

            val items = listOf("Your plans", "Track claims")

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(0.dp)
                    .background(Color(0xFFF6F6F6)),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                items.forEach { item ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(8.dp)
                            .background(
                                color = if (selectedTab == item) Color.White else Color(0xFFF6F6F6),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) { selectedTab = item },
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = item,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                color = if (selectedTab == item) Color.Black else Color.Gray
                            )
                        }
                    }
                }
            }


            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    if (selectedTab == "Your plans") {
                        if (plans.isEmpty()) {
                            Text(
                                text = "No plans available",
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.roboto_regular)),
                                color = Color.Gray,
                                modifier = Modifier.padding(16.dp)
                            )
                        } else {
                            plans.forEach { plan ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    onClick = {
                                        if (plan == "Contact an insurer") {
                                            showBottomSheet = true
                                        }
                                    } // ✅ use Card's built-in onClick (Material3)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.info_ins),
                                            contentDescription = null,
                                            modifier = Modifier.size(24.dp),
                                            tint = Color.Black
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(text = plan, fontWeight = FontWeight.Medium)
                                            Text(
                                                text = "Policy details and benefits",
                                                fontSize = 12.sp,
                                                fontFamily = FontFamily(Font(R.font.roboto_regular)),
                                                color = Color.Gray
                                            )
                                        }
                                        Icon(
                                            painter = painterResource(id = R.drawable.info_ins),
                                            modifier = Modifier.size(20.dp),
                                            contentDescription = null,
                                            tint = Color.Gray
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        if (claims.isEmpty()) {
                            Text(
                                text = "No claims found",
                                fontSize = 14.sp,
                                fontFamily = FontFamily(Font(R.font.roboto_regular)),
                                color = Color.Gray,
                                modifier = Modifier.padding(16.dp)
                            )
                        } else {
                            claims.forEach { claim ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White)
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(
                                            text = claim.name,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "Date: ${claim.date}",
                                            fontSize = 14.sp,
                                            color = Color.Gray
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(8.dp))
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                painter = painterResource(id = R.drawable.info_ins),
                                contentDescription = null,
                                tint = Color.Red,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Some special offers for you",
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily(Font(R.font.roboto_regular))
                            )
                            Text(
                                text = "Explore some of our top insurance plans",
                                color = Color.Gray,
                                fontFamily = FontFamily(Font(R.font.roboto_regular)),
                                fontSize = 13.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.clickable {
                                    val intent = Intent(context, ExploreClaimsActivity::class.java) // replace with your target activity
                                    context.startActivity(intent)
                                }
                            ) {
                                Text(
                                    text = "Explore",
                                    color = Color.Black,
                                    fontFamily = FontFamily(Font(R.font.roboto_regular)),
                                    fontWeight = FontWeight.Medium
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    painter = painterResource(id = R.drawable.info_ins),
                                    contentDescription = null,
                                    tint = Color.Black,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Select Product",
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    listOf(
                        "Health Insurance",
                        "Car Insurance",
                        "Two Wheeler Insurance",
                        "Travel Insurance"
                    ).forEach { product ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            elevation = CardDefaults.cardElevation(0.dp),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .padding(16.dp)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.info_ins),
                                    contentDescription = null,
                                    modifier = Modifier.size(24.dp),
                                    tint = Color.Blue
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = product,
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily(Font(R.font.roboto_regular)),
                                    fontWeight = FontWeight.Medium
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                Icon(
                                    painter = painterResource(id = R.drawable.info_ins),
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp),
                                    tint = Color.Gray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}



