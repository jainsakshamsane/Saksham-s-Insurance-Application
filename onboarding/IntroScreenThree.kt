package com.app.insuranceapplication.screens.onboarding

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.home.HomeActivity
import com.app.insuranceapplication.screens.login.LoginScreen
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.FontSize16
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding10
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class IntroScreenThree : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting3(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting3(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope() // ✅ for launching coroutines on click

    // Auto navigation after 2 seconds
    LaunchedEffect(Unit) {
        delay(700)
        val token = TokenDataStore.getToken(context)
        val intent = if (!token.isNullOrEmpty()) {
            Intent(context, HomeActivity::class.java)
        } else {
            Intent(context, LoginScreen::class.java)
        }
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        context.startActivity(intent)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .imePadding()
    ) {
        // Center scrollable content
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Padding10),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.bikeinsurance),
                contentDescription = null,
                modifier = Modifier.size(400.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Very Affordable Premium",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }

        // ✅ Button fixed at bottom center
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .clip(MaterialTheme.shapes.medium)
                .padding(bottom = 40.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = ripple(bounded = true, color = Color.Gray)
                ) {
                    coroutineScope.launch {
                        val token = TokenDataStore.getToken(context)
                        val intent = if (!token.isNullOrEmpty()) {
                            Intent(context, HomeActivity::class.java)
                        } else {
                            Intent(context, LoginScreen::class.java)
                        }
                        intent.flags =
                            Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        context.startActivity(intent)
                    }
                }
                .background(Color.White, shape = MaterialTheme.shapes.medium)
                .border(2.dp, Color.Black, shape = MaterialTheme.shapes.medium)
                .padding(horizontal = 30.dp, vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Get started now >",
                fontSize = FontSize16,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview3() {
    InsuranceApplicationTheme {
        Greeting3()
    }
}
