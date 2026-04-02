package com.app.insuranceapplication.screens

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.*

class MyPolicyActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                MyPoliciesScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyPoliciesScreen() {
    val context = LocalContext.current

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
                        modifier = Modifier
                            .size(22.dp)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            )  { (context as? Activity)?.finish() }             )
                    Icon(
                        painter = painterResource(R.drawable.info_ins),
                        contentDescription = "Help",
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "My Policies",
                    style = Heading,
                    color = Color.Black,
                    modifier = Modifier.padding(start = 5.dp)
                )
            }
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp, end = 10.dp)
                    .navigationBarsPadding(),
                contentAlignment = Alignment.BottomEnd
            ) {
                Button(
                    onClick = {  context.startActivity(
                        Intent(context, NoPolicyDocumentActivity::class.java)
                    ) },
                    colors = ButtonDefaults.buttonColors(containerColor = AppMain),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .wrapContentWidth()
                        .height(48.dp)
                        .clickable {
                            // Navigate to AutopayActivity

                        }// fixed button height
                ) {
                    Text("+ Add new policy", fontSize = 16.sp, color = Color.White)
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Header
            Text(
                text = "One place for all your policies",
                style = Heading,
                color = Color.Black
            )
            Text(
                text = "Track, store and manage",
                style = textname2,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Horizontal cards
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
            ) {
                PolicyFeatureCard(
                    title = "Set reminders for timely",
                    subtitle = "Renew on-time and avoid any penalties"
                )
                PolicyFeatureCard(
                    title = "Keep your policies together",
                    subtitle = "One destination for your family's insurance policies"
                )
                PolicyFeatureCard(
                    title = "Access anytime, anywhere",
                    subtitle = "Your policies are always with you"
                )
            }
            Spacer(modifier = Modifier.height(20.dp))

// Show existing policies
            Column {
                PolicyItemBox(
                    policyName = "Health Insurance",
                    policyDate = "20 Sep 2025",
                    amount = "₹15,000",
                    onClick = { /* Navigate to detail */ }
                )
                PolicyItemBox(
                    policyName = "Car Insurance",
                    policyDate = "12 Dec 2024",
                    amount = "₹8,500",
                    onClick = { /* Navigate to detail */ }
                )
                PolicyItemBox(
                    policyName = "Life Insurance",
                    policyDate = "05 Jan 2025",
                    amount = "₹25,000",
                    onClick = { /* Navigate to detail */ }
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

//            Spacer(modifier = Modifier.height(40.dp))
//
//            // Empty state
//            Column(
//                modifier = Modifier.fillMaxSize(),
//                verticalArrangement = Arrangement.Center,
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                Icon(
//                    painter = painterResource(id = R.drawable.info_ins),
//                    contentDescription = null,
//                    modifier = Modifier.size(34.dp)
//                )
//                Spacer(modifier = Modifier.height(16.dp))
//                Text(
//                    text = "Oh no!\nYou have no active policies",
//                    style = Heading,
//                    textAlign = TextAlign.Center
//                )
//                Spacer(modifier = Modifier.height(8.dp))
//                Text(
//                    text = "You do not have any policies bought on.",
//                    style = textname2,
//                    color = Color.Gray,
//                    textAlign = TextAlign.Center,
//                    modifier = Modifier.padding(horizontal = 24.dp)
//                )
//            }
        }
    }
}

@Composable
fun PolicyFeatureCard(
    title: String,
    subtitle: String
) {
    Card(
        modifier = Modifier
            .width(220.dp)   // consistent width
            .padding(start = 2.dp, end = 12.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(title, style = textname2, fontWeight = FontWeight.Bold)
            Text(
                subtitle,
                style = textname,
                color = Color.Gray,
                fontSize = 13.sp,
                maxLines = 2
            )
        }
    }
}
@Composable
fun PolicyItemBox(
    policyName: String,
    policyDate: String,
    amount: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = policyName, style = textname2, fontWeight = FontWeight.Bold, color = Color.Black)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = policyDate, style = textname,     fontSize = 10.sp,
                    color = Color.Gray)
                Text(text = "Amount: $amount", style = textname,fontSize = 10.sp, color = Color.Gray)
            }
            Icon(
                painter = painterResource(R.drawable.rightarrow), // your arrow icon
                contentDescription = "View details",
                tint = Color.Gray,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

