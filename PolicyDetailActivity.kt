package com.app.insuranceapplication.screens

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.ui.theme.InsuranceApplicationTheme

class PolicyDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val extras = intent.extras
        setContent {
            InsuranceApplicationTheme {
                PolicyDetailScreen(
                    planType = extras?.getString("plan_type") ?: "",
                    username = extras?.getString("username") ?: "",
                    vehicleNumber = extras?.getString("vehicle_number") ?: "",
                    registration_year = extras?.getString("registration_year") ?: "",
                    expiryDate = extras?.getString("expiry_date") ?: "",
                    vehicle_model = extras?.getString("vehicle_model") ?: "",
                    vehicleBrand = extras?.getString("vehicle_brand") ?: "",
                    fuelType = extras?.getString("fuel_type") ?: "",
                    variant = extras?.getString("variant") ?: "",
                    policy_nickname = extras?.getString("policy_nickname") ?: "",
                    insurer_name = extras?.getString("insurer_name") ?: ""
                )
            }
        }
    }
}

@Composable
fun PolicyDetailScreen(
    planType: String,
    username: String,
    vehicleNumber: String,
    registration_year: String,
    expiryDate: String,
    vehicle_model: String,
    vehicleBrand: String,
    fuelType: String,
    variant: String,
    policy_nickname: String,
    insurer_name: String
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(16.dp)
            .statusBarsPadding()
    ) {
        // Header
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(R.drawable.back_icon),
                contentDescription = null,
                modifier = Modifier
                    .size(28.dp)
                    .clickable { (context as? Activity)?.finish() }
            )
            Spacer(Modifier.width(15.dp))
            Text(
                text = "Insurance Policy Details",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
        }

        Spacer(Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = planType,
                style = MaterialTheme.typography.headlineSmall,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(16.dp))

            DetailItem("Username", username)
            DetailItem("Vehicle Number", vehicleNumber)
            DetailItem("Registration Year", registration_year)
            DetailItem("Expiry Date", expiryDate)
            DetailItem("Vehicle Model", vehicle_model)
            DetailItem("Vehicle Brand", vehicleBrand)
            DetailItem("Fuel Type", fuelType)
            DetailItem("Variant", variant)
            DetailItem("Policy Nickname", policy_nickname)
            DetailItem("Insurer Name", insurer_name)
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
        Text(text = value.ifEmpty { "N/A" }, style = MaterialTheme.typography.bodyLarge, color = Color.Black)
    }
}


@Preview(showBackground = true)
@Composable
fun PolicyDetailScreen() {
    InsuranceApplicationTheme {
        PolicyDetailScreen()
    }
}