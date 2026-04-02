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
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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

class ShopInsuranceDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val title = intent.getStringExtra("TITLE") ?: ""
        setContent {
            InsuranceApplicationTheme {
                ShopInsuranceDetailScreen(title)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopInsuranceDetailScreen(title: String) {
    val context = LocalContext.current

    val faqMap: Map<String, List<Triple<String, String?, String>>> = mapOf(
        "About Shop Insurance" to listOf(
            Triple("What is Shop Insurance?", "Popular", "Shop Insurance provides coverage for business property, equipment, and liabilities."),
            Triple("Why do I need Shop Insurance?", "Important", "It protects your business against unexpected losses, theft, or damages."),
            Triple("Who can buy Shop Insurance?", null, "Any shop or small business owner can purchase a shop insurance policy."),
            Triple("What are the types of Shop Insurance?", null, "Includes fire, burglary, liability, and combined business coverage.")
        ),
        "Buying Shop Insurance" to listOf(
            Triple("Where can I buy Shop Insurance?", "Popular", "You can buy online, through agents, or directly from insurers."),
            Triple("What documents are required?", "Important", "ID proof, business registration documents, property documents, and KYC."),
            Triple("Can I customize my coverage?", null, "Yes, you can select coverage types like fire, theft, or liability according to your business needs."),
            Triple("Is online payment available?", null, "Most insurers accept online payment via card, netbanking, or UPI.")
        ),
        "Policy Issuance" to listOf(
            Triple("How long does it take to issue the policy?", "Popular", "Policies are usually issued within 1-3 working days after verification."),
            Triple("Can I get instant coverage?", "Important", "Yes, some insurers offer instant digital policies for small shops."),
            Triple("How do I receive my policy documents?", null, "Documents can be downloaded online or sent via email.")
        ),
        "Insurance Claims" to listOf(
            Triple("How to file a claim?", "Popular", "Claims can be filed online, via email, or through an agent."),
            Triple("What documents are needed for a claim?", null, "Claim form, policy copy, invoices, FIR (if applicable), and damage report."),
            Triple("Is there a cashless claim option?", "Important", "Cashless claims are available only for certain types of property coverage.")
        ),
        "e-Insurance Account" to listOf(
            Triple("What is e-Insurance Account?", "Popular", "A digital account to manage all business insurance policies in one place."),
            Triple("How to open an e-Insurance Account?", "Important", "Register on the official portal with KYC and policy details."),
            Triple("Can I link multiple policies?", null, "Yes, you can link and view all your shop insurance policies.")
        ),
        "Support and Grievance" to listOf(
            Triple("How to contact support?", "Popular", "Contact your insurer via phone, email, or official website."),
            Triple("How to register a complaint?", "Important", "File a complaint online, via mail, or contact the Insurance Ombudsman."),
            Triple("What is the expected resolution time?", null, "Typically 30 days depending on the nature of the grievance.")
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 12.dp)
        ) {
            // Top FAQs in Grid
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
                                        style = textname2.copy(fontSize = 14.sp, lineHeight = 20.sp)
                                    )
                                }
                            }
                        }
                        if (rowIndex.size < 2) Spacer(modifier = Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Remaining FAQs
            faqList.drop(4).forEach { (question, tag, description) ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val intent = Intent(context, GroupAccidentDetailActivity::class.java)
                            intent.putExtra("title", question)
                            intent.putExtra("description", description)
                            context.startActivity(intent)
                        }
                        .padding(vertical = 16.dp)
                ) {
                    if (tag != null) {
                        Text(
                            text = tag,
                            color = if (tag == "Popular") Color(0xFF8E24AA) else Color(0xFF2E7D32),
                            fontSize = 12.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                    }
                    Text(
                        text = question,
                        style = textname2.copy(fontSize = 14.sp, lineHeight = 20.sp)
                    )
                    Divider(
                        color = Color.LightGray,
                        thickness = 0.8.dp,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }
            }
        }
    }
}
