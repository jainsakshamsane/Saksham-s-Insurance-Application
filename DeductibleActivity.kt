package com.app.insuranceapplication.screens

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.textname2

class DeductibleActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                    DeductibleScreen(
                    )
                }
            }
        }
    }


@Composable
fun DeductibleScreen() {
    val context = LocalContext.current

    var isHelpful by remember { mutableStateOf<Boolean?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        // Top Bar with back and language
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.leftarrow),
                contentDescription = "Back",
                tint = Color.Black,
                modifier = Modifier
                    .size(20.dp)
                    .clickable { (context as? Activity)?.finish() }
            )

            Button(
                onClick = { /* language change */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("English", color = Color.Black, fontSize = 14.sp)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Title
        Text(
            modifier = Modifier.padding(start = 8.dp),

            text = "Deductible",
            style = Heading

        )

        Spacer(modifier = Modifier.height(10.dp))

        // Description
        Text(
            modifier = Modifier.padding(start = 8.dp),

            text = "The amount the insured must pay out of pocket before the insurance coverage starts",
            style = textname2.copy(
                lineHeight = 22.sp // adjust this value for more/less spacing
            )
        )


        Spacer(modifier = Modifier.height(40.dp))

        // Feedback Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(12.dp))
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Was this article helpful?",
                style = textname2
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(32.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Thumbs Up
                Icon(
                    painter = painterResource(R.drawable.thumb_up_svgrepo_com),
                    contentDescription = "Yes",
                    tint = if (isHelpful == true) Color.Green else Color.Gray,
                    modifier = Modifier
                        .size(28.dp)
                        .clickable { isHelpful = true }
                )

                // Thumbs Down
                Icon(
                    painter = painterResource(R.drawable.thumb_down_svgrepo_com__1_),
                    contentDescription = "No",
                    tint = if (isHelpful == false) Color.Red else Color.Gray,
                    modifier = Modifier
                        .size(28.dp)
                        .clickable { isHelpful = false }
                )
            }
        }
    }
}