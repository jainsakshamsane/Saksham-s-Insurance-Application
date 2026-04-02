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

class HealthInsuranceDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val title = intent.getStringExtra("TITLE") ?: ""

        setContent {
            InsuranceApplicationTheme {
                HealthInsuranceDetailScreen(title)

            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun HealthInsuranceDetailScreen(title: String) {
        val context = LocalContext.current

        // Example dynamic FAQs with description
        val faqMap: Map<String, List<Triple<String, String?, String>>> = mapOf(
            "Getting Started with Health Insurance" to listOf(
                Triple(
                    "What is Health Insurance?",
                    "Popular",
                    "Health Insurance provides financial coverage for medical expenses."
                ),
                Triple(
                    "Why is Health Insurance important?",
                    "Important",
                    "It ensures financial security against unexpected medical emergencies."
                ),
                Triple(
                    "Who can buy Health Insurance?",
                    null,
                    "Anyone can buy Health Insurance based on eligibility criteria set by insurers."
                )
            ),
            "Choosing the Right Insurance Plan" to listOf(
                Triple(
                    "How to choose a Health Insurance plan?",
                    "Popular",
                    "Compare coverage, premiums, network hospitals, and policy features."
                ),
                Triple(
                    "Can I customize my plan?",
                    "Important",
                    "Yes, some plans allow add-ons for critical illness, maternity, etc."
                ),
                Triple(
                    "Should I consider family or individual plan?",
                    null,
                    "Depends on the number of members and coverage requirements."
                )
            ),
            "Understanding Key Terms" to listOf(
                Triple(
                    "What is Sum Insured?",
                    "Popular",
                    "The maximum amount your insurer will pay for a claim during policy tenure."
                ),
                Triple(
                    "What is Premium?",
                    "Important",
                    "The amount you pay periodically to keep your policy active."
                ),
                Triple(
                    "What is Deductible?",
                    null,
                    "The portion of claim amount you pay before insurance coverage applies."
                )
            ),
            "Purchasing Health Insurance" to listOf(
                Triple(
                    "Where can I buy Health Insurance?",
                    "Popular",
                    "You can buy online, via agents, or directly from insurers."
                ),
                Triple(
                    "What documents are required?",
                    null,
                    "ID proof, age proof, medical reports (if required) and other KYC documents."
                ),
                Triple(
                    "Can I pay online?",
                    "Important",
                    "Yes, most insurers allow online payment via cards, netbanking, or UPI."
                )
            ),
            "Managing Your Health Insurance Policy" to listOf(
                Triple(
                    "How to update personal details?",
                    null,
                    "Contact insurer support or update through the online portal."
                ),
                Triple(
                    "Can I change my nominee?",
                    "Important",
                    "Yes, nominee details can be updated anytime during policy tenure."
                ),
                Triple(
                    "How to download policy documents?",
                    null,
                    "Policy documents can be downloaded from the insurer portal or app."
                )
            ),
            "Health Insurance Claims" to listOf(
                Triple(
                    "How to file a claim?",
                    "Popular",
                    "Claims can be filed online, through app, or by submitting forms to insurer."
                ),
                Triple(
                    "What is cashless claim?",
                    null,
                    "Direct settlement by insurer with network hospitals, no upfront payment required."
                ),
                Triple(
                    "What is reimbursement claim?",
                    "Important",
                    "You pay first and submit bills to insurer for reimbursement."
                )
            ),
            "Health Insurance Renewals" to listOf(
                Triple(
                    "When should I renew my policy?",
                    "Popular",
                    "Before the policy expiry date to avoid coverage gaps."
                ),
                Triple(
                    "Is there a grace period?",
                    null,
                    "Most insurers provide 15-30 days grace period for renewal."
                ),
                Triple(
                    "Does premium change on renewal?",
                    "Important",
                    "Premium may change based on age, claims history, or policy terms."
                )
            ),
            "e-Insurance Account" to listOf(
                Triple(
                    "What is e-Insurance Account?",
                    "Popular",
                    "A digital account to manage all insurance policies in one place."
                ),
                Triple(
                    "How to open an e-Insurance Account?",
                    "Important",
                    "Register on the official portal using your KYC details."
                ),
                Triple(
                    "Can I link multiple policies?",
                    null,
                    "Yes, you can link and view all your policies under one account."
                )
            ),
            "Support and Grievance" to listOf(
                Triple(
                    "How to contact support?",
                    "Popular",
                    "Contact your insurer via phone, email, or their official portal."
                ),
                Triple(
                    "How to register a complaint?",
                    "Important",
                    "File a complaint online, via mail, or contact the Insurance Ombudsman."
                ),
                Triple(
                    "What is the expected resolution time?",
                    null,
                    "Typically 30 days, depending on the nature of the grievance."
                )
            )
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
                                            val intent =
                                                Intent(
                                                    context,
                                                    GroupAccidentDetailActivity::class.java
                                                )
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
                                                        if (tag == "Popular") Color(0xFF8E24AA) else Color(
                                                            0xFF2E7D32
                                                        ),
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
                                val intent =
                                    Intent(context, GroupAccidentDetailActivity::class.java)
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

                }
            }
        }
    }
}
