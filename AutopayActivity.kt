package com.app.insuranceapplication.screens

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.Padding15
import com.app.insuranceapplication.screens.ui.theme.Textone
import com.app.insuranceapplication.screens.ui.theme.textname
import com.app.insuranceapplication.ui.theme.InsuranceApplicationTheme

class AutopayActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                AutoPayScreen()
            }
        }
    }
}
@Composable
fun AutoPayScreen() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Ongoing", "Archived")
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()   // ← Ensures content starts below status bar

    ) {
        // Top App Bar
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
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
                        .size(20.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        )  { (context as? Activity)?.finish() }

                )

                Icon(
                    painter = painterResource(R.drawable.phone),  // Your help icon
                    contentDescription = "Help",
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Autopay",
                style = Heading,
                modifier = Modifier.align(Alignment.Start)
                    .padding(start = 5.dp)
            )
        }

        Spacer(modifier = Modifier.height(0.dp))

        // White background for TabRow and Tabs
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
        ) {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.White,
                indicator = { tabPositions ->
                    TabRowDefaults.Indicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = Color(0xFF0259C6)
                    )
                }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        text = { Text(title) },
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        selectedContentColor = Color(0xFF0259C6),
                        unselectedContentColor = Color.Gray
                    )
                }
            }
        }

        // Background below TabRow
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(16.dp)
        ) {
            when (selectedTab) {
                0 -> EmptyOngoingState()
                1 -> ArchivedAutoPayItemsList()   // Show multiple cards
            }
        }
    }
}
@Composable
fun EmptyOngoingState() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.info_ins),  // Empty State Image
            contentDescription = "Empty State",
            modifier = Modifier.size(100.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "You have no active AutoPays currently",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
@Composable
fun ArchivedAutoPayItemsList() {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        ArchivedAutoPayItem(
            name = "SAAVNMEDIALIMITED",
            email = "jiosavan1paytm@hdfcbank",
            status = "AutoPay deleted"
        )

        ArchivedAutoPayItem(
            name = "MYCORPLIMITED",
            email = "mycorp1paytm@hdfcbank",
            status = "AutoPay disabled"
        )

        ArchivedAutoPayItem(
            name = "SUPPLIERPAYMENTS",
            email = "supplierpay@hdfcbank",
            status = "AuoPay expired"
        )
    }}
@Composable
fun ArchivedAutoPayItem(name: String, email: String, status: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Circle Avatar with "S"
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(Color(0xFF00BCD4), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = name.firstOrNull()?.uppercase() ?: "S",
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = name,
                            style = textname,
                            color = Color.Black
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = "Next"
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = email,
                        style = textname,
                        color = Color.Gray
                    )
                }
            }

            Divider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                color = Color.Gray.copy(alpha = 0.3f)
            )

            Text(
                text = status,
                style = textname,
                color = Color.Gray
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun AutoPayScreenPreview() {
    InsuranceApplicationTheme {
        AutoPayScreen()
    }
}
