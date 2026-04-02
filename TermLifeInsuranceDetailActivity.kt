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

class TermLifeInsuranceDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val title = intent.getStringExtra("title") ?: "Details"
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                TermLifeInsuranceDetailScreen(title)
            }
        }
    }
}

@Composable
fun TermLifeInsuranceDetailScreen(title: String) {
    val context = LocalContext.current

    // 🔹 Language dropdown states
    var expanded by remember { mutableStateOf(false) }
    val languages = listOf("English", "Hindi")
    var selectedLanguage by remember { mutableStateOf("English") }

    // 🔹 FAQ list for Term Life Insurance
    val faqList = listOf(
        Triple(
            "About Term Life Insurance",
            "Popular",
            "Term Life Insurance provides financial protection to your family in case of your unfortunate demise during the policy term. It is the most affordable form of life insurance with high coverage."
        ),
        Triple(
            "Buying Term Life Insurance",
            "Important",
            "You can buy term life insurance online or offline by providing your personal details, income proof, and medical history. Choose a plan that suits your family's financial needs."
        ),
        Triple(
            "Policy Issuance",
            null,
            "Once the proposal form, documents, and medical tests are submitted, the policy will be issued within a few working days."
        ),
        Triple(
            "Modifying or Cancelling Your Policy",
            null,
            "You can update details like nominee, address, or contact info anytime. Policies also come with a free-look period (usually 15 days)."
        ),
        Triple(
            "Insurance Claims",
            null,
            "In case of the policyholder's demise, the nominee should inform the insurance company and submit documents like death certificate, claim form, and ID proof."
        ),
        Triple(
            "e-Insurance Account",
            null,
            "An e-Insurance Account (eIA) is a digital account that holds all your insurance policies electronically in one place."
        ),
        Triple(
            "Support and Grievance",
            null,
            "For queries or grievances, you can contact customer support via helpline, email, or by visiting the nearest branch office."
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

                    // 🔹 Language dropdown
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
                    text = title,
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
            // 🔹 Top 4 FAQs in Grid
            val topFaqs = faqList.take(4)
            Column(modifier = Modifier.fillMaxWidth()) {
                for (rowIndex in topFaqs.chunked(2)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowIndex.forEach { (question, tag, description) ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 110.dp)
                                    .clickable {
                                        val intent = Intent(context, GroupAccidentDetailActivity::class.java)
                                        intent.putExtra("title", question)
                                        intent.putExtra("description", description)
                                        context.startActivity(intent)
                                    },
                                colors = CardDefaults.cardColors(
                                    containerColor = when (tag) {
                                        "Popular" -> Color(0xFFF3E8FF)
                                        "Important" -> Color(0xFFE8F5E9)
                                        else -> Color.White
                                    }
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    if (tag != null) {
                                        Box(
                                            modifier = Modifier
                                                .background(
                                                    if (tag == "Popular") Color(0xFF8E24AA)
                                                    else Color(0xFF2E7D32),
                                                    shape = RoundedCornerShape(6.dp)
                                                )
                                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = tag,
                                                style = textname2.copy(lineHeight = 20.sp),
                                                color = Color.White,
                                                fontSize = 12.sp
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(8.dp))
                                    }
                                    Text(
                                        text = question,
                                        style = textname2.copy(
                                            fontSize = 14.sp,
                                            lineHeight = 20.sp
                                        )
                                    )
                                }
                            }
                        }
                        if (rowIndex.size < 2) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 🔹 Remaining FAQs in list
            faqList.drop(4).forEach { (question, _, description) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val intent = Intent(context, GroupAccidentDetailActivity::class.java)
                            intent.putExtra("title", question)
                            intent.putExtra("description", description)
                            context.startActivity(intent)
                        }
                        .padding(vertical = 18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = question,
                        style = textname2.copy(lineHeight = 20.sp),
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        painter = painterResource(R.drawable.rightarrow),
                        contentDescription = "Go",
                        tint = Color.Black,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Divider(color = Color.LightGray, thickness = 0.8.dp)
            }
        }
    }
}
