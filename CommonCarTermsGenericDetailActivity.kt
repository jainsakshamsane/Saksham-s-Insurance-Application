package com.app.insuranceapplication.screens

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

class CommonCarTermsGenericDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val title = intent.getStringExtra("title") ?: "Detail"
        val description = intent.getStringExtra("description") ?: "No details available."

        setContent {
            InsuranceApplicationTheme {
                CarGenericDetailScreen(title, description)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarGenericDetailScreen(title: String, description: String) {
    val context = LocalContext.current
    var isHelpful by remember { mutableStateOf<Boolean?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        // Top Bar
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
                onClick = { /* Language Change */ },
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
            text = title,
            style = Heading
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Description
        Text(
            modifier = Modifier.padding(start = 8.dp),
            text = description,
            style = textname2.copy(lineHeight = 22.sp)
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
            Text(text = "Was this article helpful?", style = textname2)

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(32.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.thumb_up_svgrepo_com),
                    contentDescription = "Yes",
                    tint = if (isHelpful == true) Color.Green else Color.Gray,
                    modifier = Modifier
                        .size(28.dp)
                        .clickable { isHelpful = true }
                )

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
