package com.app.insuranceapplication.screens

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.textname2


class BikeInsuranceActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                BikeInsuranceScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BikeInsuranceScreen() {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    val languages = listOf("English", "Hindi")
    var selectedLanguage by remember { mutableStateOf("English") }



    // Sub-items map
    val items = listOf(
        "Common Bike Insurance Terms",
        "Bike Insurance Guide",
        "Buying Bike Insurance on PhonePe",
        "KYC verification",
        "Vehicle and Previous Policy Details",
        "My Policies",
        "e-Insurance Account",
        "Support and Grievance"
    )

    // Sub-items map
    val itemData = mapOf(
        "Common Bike Insurance Terms" to listOf(
            "Policy",
            "Deductible",
            "Claim",
            "Coverage",
            "Underwriting",
            "Beneficiary",
            "Liability",
            "Exclusion",
            "Indemnity",
            "Insured",
            "Insurer",
            "Risk"
        ),
        "Bike Insurance Guide" to listOf(
            "Getting Started with Bike Insurance",
            "Insurance Coverage and Add-ons"
        ),
        "Buying Bike Insurance on PhonePe" to listOf(
            "Benefits of Buying Bike Insurance",
            "How do I buy Bike Insurance",
            "Details Required to buy Bike Insurance",
            "Choose the Right Policy",
            "Premium Calculation"
        ),
        "KYC verification" to listOf(
            "What is KYC Verification?",
            "Why is it Required?",
            "Steps for Completing KYC"
        ),
        "Vehicle and Previous Policy Details" to listOf(
            "Enter Vehicle Number", "Provide Previous Policy Details",
            "Check Policy Validity"
        ),
        "My Policies" to listOf(
            "Policy Document and mParivahan",
            "Changes in Policy Details",
            "Ownership Transfer",
            "Claims",
            "Network Garages",
            "Claim Rejected",
            "Cancellations",
            "Policy Renewal"
        ),
        "e-Insurance Account" to listOf(
            "What is e-Insurance Account?",
            "What are the benefits of creating",
            "How do I create"
        ),
        "Support and Grievance" to listOf(
            "How can I reach out to Customer Support?",
            "I haven't received a resolution for the ticket raised for my issue.",
            "How can I view my Insurance tickets?",
            "I am not happy with the resolution provided to my support ticket. How do I raise a grievance"
        )
    )

    Scaffold(
        containerColor = BackgroundColor,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BackgroundColor)
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        painter = painterResource(R.drawable.leftarrow),
                        contentDescription = "Back",
                        tint = Color.Black,
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { (context as? Activity)?.finish() }
                    )
                    Box {
                        Text(
                            text = selectedLanguage,
                            color = Color.Black,
                            modifier = Modifier
                                .clickable { expanded = true }
                                .background(Color.White, RoundedCornerShape(6.dp))
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            languages.forEach { lang ->
                                DropdownMenuItem(
                                    text = { Text(lang) },
                                    onClick = {
                                        selectedLanguage = lang
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    modifier = Modifier.padding(start = 8.dp),
                    text = "Bike Insurance",
                    style = Heading
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(horizontal = 18.dp)
        ) {
            items.forEach { label ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            itemData[label]?.let { subItems ->
                                context.startActivity(
                                    Intent(context, GenericInfoActivityBikeInsrance::class.java).apply {
                                        putExtra("title", label)
                                        putStringArrayListExtra("items", ArrayList(subItems))
                                    }
                                )
                            }
                        }
                        .padding(vertical = 18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = label, style = textname2)
                    Icon(
                        painter = painterResource(R.drawable.rightarrow),
                        contentDescription = "Go",
                        tint = Color.Black,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Divider(color = Color.DarkGray, thickness = 0.6.dp)
            }
        }
    }
}

