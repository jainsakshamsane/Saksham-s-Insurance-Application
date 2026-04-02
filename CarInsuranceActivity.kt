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
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.textname2

class CarInsuranceActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                CarInsuranceScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarInsuranceScreen() {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    val languages = listOf("English", "Hindi")
    var selectedLanguage by remember { mutableStateOf("English") }

    // First-level items
    val items = listOf(
        "Common Car Insurance Terms",
        "Car Insurance Guide",
        "Buying Car Insurance on PhonePe",
        "Policy Document and mParivahan",
        "KYC and Inspection",
        "My Policies",
        "Ownership Transfer",
        "e-Insurance Account",
        "Support and Grievance"
    )

    // First-level → Second-level mapping
    val itemData = mapOf(
        "Common Car Insurance Terms" to listOf(
            "Add-Ons", "Comprehensive cover", "Claim", "Cashless claim",
            "Chassis number", "Claim settlement", "Claim settlement ratio",
            "Consumables cover", "Deductible", "Endorsement", "Financial endorsement",
            "Non-financial endorsement", "Engine Protection", "FNOL", "Grace Period",
            "Insured Declared Value", "Invoice Cover", "Issuance date", "KYC",
            "Loss of Personal Belongings", "No Claim Bonus", "NCB Protect Cover",
            "Odometer", "Own Damage (OD) Cover", "Paid Driver Cover", "Passenger Assistance",
            "Policy Start Date", "Premium", "Personal Accident Cover",
            "Registration Certificate (RC)", "Reimbursement claims", "Renewal",
            "Self-Inspection", "Third-party Insurance", "Total Loss",
            "Tyre Protection", "Zero Depreciation"
        ),
        "Car Insurance Guide" to listOf(
            "Getting Started with Car Insurance",
            "Insurance Coverage and Add-ons"
        ),
        "Buying Car Insurance on PhonePe" to listOf(
            "Benefits of Buying Car Insurance",
            "How do I buy Car Insurance",
            "Details Required to buy Car Insurance",
            "Choose the Right Policy",
            "Premium Calculation"
        ),
        "Policy Document and mParivahan" to listOf(
            "Document Download",
            "Features of a Policy Document",
            "mParivahan",
            "Important dates"
        ),
        "KYC and Inspection" to listOf(
            "Why am I asked to complete KYC for Car Insurance",
            "How do I complete my KYC on PhonePe?",
            "What is Self-Inspection for Car Insurance?",
            "By when do I need to submit KYC documents?",
            "How do I complete the Self-Inspection for my car on PhonePe?"
        ),
        "My Policies" to listOf(
            "Policy Document and mParivahan",
            "Changes in Policy Details",
            "Ownership Transfer",
            "Claims",
            "Policy Cancellation",
            "Policy Renewal",
            "Other FAQs"
        ),
        "Ownership Transfer" to listOf(
            "Process of Ownership Transfer",
            "Documents Required",
            "Fees and Timeline"
        ),
        "e-Insurance Account" to listOf(
            "What is e-Insurance Account?",
            "Benefits of e-Insurance Account",
            "How to Create an e-Insurance Account"
        ),
        "Support and Grievance" to listOf(
            "How can I reach Customer Support?",
            "I haven't received a resolution for my issue",
            "How can I view my support tickets?",
            "I am not happy with the resolution – how do I raise a grievance?"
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
                    // Back button
                    Icon(
                        painter = painterResource(R.drawable.leftarrow),
                        contentDescription = "Back",
                        tint = Color.Black,
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { (context as? Activity)?.finish() }
                    )

                    // Language dropdown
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

                // Title
                Text(
                    modifier = Modifier.padding(start = 8.dp),
                    text = "Car Insurance",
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
                                    Intent(context, GenericInfoActivityCarInsurance::class.java).apply {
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

        // Contact Us button at bottom
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Button(
                onClick = { /* Handle Contact us click */ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6A0DAD) // Purple
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(text = "Contact us", color = Color.White)
            }
        }
    }
}
