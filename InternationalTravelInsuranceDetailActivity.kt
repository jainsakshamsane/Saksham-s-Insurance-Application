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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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

class InternationalTravelInsuranceDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val title = intent.getStringExtra("TITLE") ?: ""

        setContent {
            InsuranceApplicationTheme {
                InternationalTravelInsuranceDetailScreen(title)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InternationalTravelInsuranceDetailScreen(title: String) {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    var selectedLanguage by remember { mutableStateOf("English") }

    val languages = listOf("English", "Hindi", "Marathi")

    val faqMap: Map<String, List<Triple<String, String?, String>>> = mapOf(
        "About International Travel Insurance" to listOf(
            Triple("What is International Travel Insurance?", "Popular", "It covers medical expenses and emergencies during travel abroad."),
            Triple("Who can buy it?", null, "Anyone traveling internationally can buy this policy."),
        ),
        "Buying Travel Insurance" to listOf(
            Triple("Where to buy?", "Popular", "Purchase online, via agents, or at insurance offices."),
            Triple("What documents are required?", "Important", "Passport, visa, and travel details."),
        ),
        "Policy Issuance" to listOf(
            Triple("How is policy issued?", null, "You receive the policy document via email or post."),
        ),
        "Modifying or cancelling your policy" to listOf(
            Triple("How to modify?", "Important", "Contact insurer support or online portal to update policy details."),
            Triple("How to cancel?", null, "Cancellation can be done online or via insurer support."),
        ),
        "Insurance Claims" to listOf(
            Triple("How to file a claim?", "Popular", "Claims can be filed online or at insurance offices."),
            Triple("Cashless vs Reimbursement?", null, "Cashless claims are direct, reimbursement requires upfront payment."),
        ),
        "e-Insurance Account" to listOf(
            Triple("What is e-Insurance Account?", "Important", "A digital account to manage all your policies online."),
        ),
        "Support and Grievance" to listOf(
            Triple("How to contact support?", "Popular", "Contact via phone, email, or online portal."),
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

                    // 🔹 Language Dropdown Box
                    Box {
                        Text(
                            text = selectedLanguage,
                            style = textname2.copy(fontSize = 14.sp),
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
                                        style = textname2.copy(fontSize = 14.sp, lineHeight = 20.sp)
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

