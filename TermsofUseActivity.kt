package com.app.insuranceapplication.screens

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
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
import com.capaceedge.utils.TokenDataStore

class TermsofUseActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting29(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Greeting29(name: String, modifier: Modifier = Modifier) {

    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .padding(16.dp)
    ) {

        // ---------- TOP HEADER (FIXED) ----------
        Row(
            modifier = Modifier.fillMaxWidth(),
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
                    text = "Terms of Use",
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

        Spacer(Modifier.height(20.dp))


        // ---------- BODY SCROLLABLE PART ----------
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)    // ← scrolling enabled here
        ) {
            Text(
                text = """
                Welcome to the Insurance Application. By using this app, you agree to comply with the following Terms of Use. Please read them carefully before proceeding.

                1. **Eligibility**
                This application is intended for users who have registered with valid personal information. You are responsible for ensuring that all details provided by you are accurate and up to date.

                2. **Use of Services**
                The app provides insurance-related services such as policy viewing, policy application, premium calculations, and claim support. These services are for personal and non-commercial use only.

                3. **Data Privacy**
                By using this app, you consent to the collection and processing of your personal data for providing insurance services. Your data will be handled securely in accordance with legal guidelines.

                4. **User Responsibilities**
                You must not misuse the application by:
                - Providing false or misleading information
                - Attempting unauthorized access
                - Interfering with the app's performance or security

                5. **Policy Information**
                All insurance products displayed in the application are governed by the respective insurance company's terms and conditions. The app does not guarantee approvals of applications or claims.

                6. **Liability Disclaimer**
                While we strive for accuracy, the app may occasionally display incorrect or outdated information due to technical or server-related issues. The developers are not liable for any financial decisions made based on such data.

                7. **Modifications**
                We reserve the right to modify or update these Terms of Use at any time. Continued use of the app after changes implies your acceptance of the revised terms.

                8. **Termination of Access**
                Misuse of the application or violation of these terms may result in account suspension or permanent termination.

                If you do not agree with any of the above terms, please discontinue using the application.
                """.trimIndent(),
                color = Color.Black,
                fontSize = 15.sp,
                lineHeight = 22.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview30() {
    InsuranceApplicationTheme {
        Greeting29("Android")
    }
}