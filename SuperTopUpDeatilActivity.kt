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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.*
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class SuperTopUpDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val title = intent.getStringExtra("TITLE") ?: ""
        setContent {
            InsuranceApplicationTheme {
                SuperTopUpDetailScreen(title)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuperTopUpDetailScreen(title: String) {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    var selectedLanguage by remember { mutableStateOf("English") }

    val faqMap: Map<String, List<Triple<String, String?, String>>> = mapOf(
        "About Super Top-up" to listOf(
            Triple("What is Super Top-up?", "Popular", "It helps you increase your health insurance cover at a lower cost."),
            Triple("Who should buy it?", null, "Ideal for people with existing health cover who want extra protection."),
        ),
        "Build your plans" to listOf(
            Triple("How to customize?", "Important", "Choose deductible amount and sum insured to match your needs."),
            Triple("Can I cover family?", null, "Yes, Super Top-up can be extended to family members."),
        ),
        "Policy Issuance" to listOf(
            Triple("How is the policy issued?", null, "You will receive the policy via email or download it from portal."),
        ),
        "Modifying or cancelling your policy" to listOf(
            Triple("How to modify?", "Important", "Login to the portal or contact support to update details."),
            Triple("How to cancel?", null, "Submit cancellation request online or through support."),
        ),
        "Insurance Claims" to listOf(
            Triple("How to claim?", "Popular", "Submit claim online with documents."),
            Triple("Cashless or reimbursement?", null, "Cashless is available in network hospitals, reimbursement otherwise."),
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

                    // 🔹 Language dropdown box
                    Box {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clickable { expanded = !expanded }
                                .background(Color.White, RoundedCornerShape(6.dp))
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = selectedLanguage,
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

                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            listOf("English", "हिन्दी", "मराठी").forEach { language ->
                                DropdownMenuItem(
                                    text = { Text(language) },
                                    onClick = {
                                        selectedLanguage = language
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
            // 🔹 Top FAQs (Grid of 2)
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
                        if (rowIndex.size < 2) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 🔹 Remaining FAQs (List)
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

