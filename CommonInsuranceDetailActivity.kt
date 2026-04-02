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

class CommonInsuranceDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val title = intent.getStringExtra("TITLE") ?: ""
        setContent {
            InsuranceApplicationTheme {
                CommonInsuranceDetailScreen(title)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonInsuranceDetailScreen(title: String) {
    val context = LocalContext.current

    // Example dynamic FAQs with description
    val faqMap: Map<String, List<Triple<String, String?, String>>> = mapOf(
        "About Group Personal Accident Insurance" to listOf(
            Triple("What is the Group Personal Accident Insurance?", "Popular", "Group Personal Accident Insurance provides financial protection in case of accidental death or disability."),
            Triple("Why should I buy Group Personal Accident Insurance", "Important", "It ensures financial security for employees or family members against accidents."),
            Triple("What is covered under permanent total disablement?", null, "Permanent total disablement includes loss of limbs, vision, or other permanent disabilities."),
            Triple("What is the premium amount that I have to pay for the policy?", null, "The premium depends on the sum insured, age, and coverage terms."),
            Triple("What is the minimum and maximum age to buy the policy?", null, "Typically, age limits are 18 to 65 years."),
            Triple("What does the Group Personal Accident Insurance policy not cover?", null, "Exclusions include self-harm, war, or participation in illegal activities."),
            Triple("From when will the risks be covered after buying the policy?", null, "Coverage starts immediately after the policy is issued."),
            Triple("What if I meet with an accident on the last day of the policy?", null, "Claims are valid if the accident occurs within the policy period.")
        ),
        "Buying Group Personal Accident Insurance" to listOf(
            Triple("What is the minimum and maximum age to buy the policy?", "Popular", "Age requirements range between 18 to 65 years."),
            Triple("From when will the risks be covered after buying the policy?", "Important", "Coverage begins immediately after purchase."),
            Triple("Can I buy multiple policies?", null, "Yes, you can buy multiple policies as per requirements."),
            Triple("Can I buy this policy online?", null, "Yes, online purchase is available on the official portal.")
        ),
        "Insurance Claims" to listOf(
            Triple("When can I file a claim in case of an accident?", "Popular", "Claims can be filed immediately after an accident occurs."),
            Triple("How do I file a claim for my Group Personal Accident insurance?", "Important", "Claims can be submitted online or via the insurance company branch."),
            Triple("How will the Group Personal Accident Insurance claim be settled?", null, "Claims are settled based on the policy terms and verification."),
            Triple("What documents are required to file a claim for my Group Personal Accident insurance?", null, "Required documents include policy copy, FIR (if applicable), and medical reports."),
            Triple("How do I track the status of my Group Personal Accident Insurance claim?", null, "Track claims via the insurance company website or customer support."),
            Triple("How long does it take to process a claim?", null, "Typically 15-30 days depending on document verification."),
            Triple("Do I need to submit any documents?", null, "Yes, documents are mandatory for claim processing."),
            Triple("How will I get the claim amount?", null, "Claim amount is credited to your bank account."),
            Triple("Is the claim payable in case of natural death?", null, "Claims for natural death are not covered unless specified in policy.")
        )
        // Add more sections as needed
    )

    val faqList = faqMap[title] ?: emptyList()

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

                    // Right side language switcher
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "English",
                            style = textname2.copy(fontSize = 14.sp),
                            color = Color.Black
                        )
                        Icon(
                            painter = painterResource(R.drawable.downarrow),
                            contentDescription = "Language",
                            tint = Color.Black,
                            modifier = Modifier
                                .padding(start = 4.dp)
                                .size(16.dp)
                        )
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
                                                    if (tag == "Popular") Color(0xFF8E24AA) else Color(0xFF2E7D32),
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
                        modifier = Modifier.weight(1f) // <-- important
                    )
                    Icon(
                        painter = painterResource(R.drawable.rightarrow),
                        contentDescription = "Go",
                        tint = Color.Black,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Divider(color = Color.LightGray, thickness = 0.8.dp)

            }      }
    }
}
