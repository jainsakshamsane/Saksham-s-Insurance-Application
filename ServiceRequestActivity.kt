package com.app.insuranceapplication.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.textname
import com.app.insuranceapplication.screens.ui.theme.textname2

class ServiceRequestActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                ServiceRequestScreen()
            }
        }
    }
}

@Composable
fun ServiceRequestScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()   // ← Ensures content starts below status bar

    ) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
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
                        .clickable { /* Handle back click */ }
                )

                Icon(
                    painter = painterResource(R.drawable.phone),  // Your help icon
                    contentDescription = "Help",
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Service Request",
                style = Heading,
                modifier = Modifier.align(Alignment.Start)
                    .padding(start = 5.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .padding(24.dp),
                    verticalAlignment = Alignment.CenterVertically // Align icon center to column
                ) {
                    // Left side icon
                    Icon(
                        painter = painterResource(id = R.drawable.info_ins),
                        contentDescription = null,
                        modifier = Modifier.size(34.dp)
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    // Right side texts
                    Column {
                        Text(
                            text = "No service request yet!",
                            style = textname2
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Please raise a service request, if you have any concerns with your policy.",
                            style = textname,
                            color = Color.Gray


                            )
                    }
                }
            }

        }

    }
