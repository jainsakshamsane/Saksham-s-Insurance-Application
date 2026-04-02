package com.app.insuranceapplication.screens

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme

class AboutUsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting30(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting30(name: String, modifier: Modifier = Modifier) {

    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
    ) {

        // ---------- FIXED TOP HEADER ----------
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Back Icon (Left)
            Icon(
                painter = painterResource(R.drawable.back_icon),
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)
                    .clickable { (context as? Activity)?.finish() }
            )

            // Center Title
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "About Us",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )
            }

            // Info Icon (Right)
            Icon(
                painter = painterResource(R.drawable.info_ins),
                contentDescription = "Info",
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(Modifier.height(8.dp))

        // ---------- SCROLLABLE BODY ONLY ----------
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {

            Text(
                text = """
                Welcome to our Insurance Application — a smart and reliable platform designed to simplify your insurance journey. We aim to make insurance accessible, transparent, and effortless for everyone.

                1. **Our Mission**
                Our mission is to empower customers with the right insurance information and easy-to-use digital tools so they can make informed decisions for a financially secure future.

                2. **Who We Are**
                We are a team of professionals from the insurance and technology industries, dedicated to providing seamless digital services and personalized insurance solutions.

                3. **What We Offer**
                - Easy policy comparison and application
                - Secure digital documentation
                - Real-time policy updates
                - Claim assistance and tracking
                - Transparent premium calculation

                4. **Why Choose Us?**
                - Modern and user-friendly interface
                - Fast and reliable services
                - 100% secure handling of your personal data
                - Customer-first approach
                - Regular updates with new features

                5. **Our Commitment**
                We are committed to delivering trust, convenience, and transparency. Your satisfaction, privacy, and financial security are our top priorities.

                Thank you for choosing our Insurance Application. We are honored to be part of your trusted financial protection journey.
                """.trimIndent(),
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = Color.Black
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview31() {
    InsuranceApplicationTheme {
        Greeting30("Android")
    }
}
