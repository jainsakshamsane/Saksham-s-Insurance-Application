package com.app.insuranceapplication.screens

import android.R.attr.clickable
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.InsuranceProduct
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.textname
import com.app.insuranceapplication.screens.ui.theme.textname2
import com.app.insuranceapplication.ui.theme.InsuranceApplicationTheme

class NoPoliciesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                InsuranceCategoryScreen()
            }
        }
    }
}

@Composable
fun InsuranceCategoryScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(16.dp)
            .statusBarsPadding()   // ← Ensures content starts below status bar

    )
    {
        Column(
            modifier = Modifier
                .fillMaxWidth()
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
                        )  { (context as? Activity)?.finish() }                )

                Icon(
                    painter = painterResource(R.drawable.phone),  // Your help icon
                    contentDescription = "Help",
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))

        // Top Title Text
        Text(
            text = "Select an insurance category",
            style = Heading,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(3.dp))

        Text(
            text = "Choose category and enter your details",
            style = textname2,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        val categories = listOf(
            "Car" to R.drawable.service_contract_svgrepo_com,
            "Bike" to R.drawable.service_contract_svgrepo_com,
            "Health" to R.drawable.service_contract_svgrepo_com,
            "Life" to R.drawable.service_contract_svgrepo_com,
            "Travel" to R.drawable.service_contract_svgrepo_com,
            "Others" to R.drawable.service_contract_svgrepo_com
        )

        categories.forEach { (name, iconRes) ->
            CategoryItem(name = name, iconRes = iconRes)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun CategoryItem(name: String, iconRes: Int) {
    val context = LocalContext.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable {
                val intent = when (name) {
                    "Car" -> Intent(context, NoPolicyDocumentActivity::class.java)
                    "Bike" -> Intent(context, NoPolicyDocumentActivity::class.java)
                    "Health" -> Intent(context, AddHealthPolicyDetails::class.java)
                    "Life" -> Intent(context, AddLifePolicyDetails::class.java)
                    "Travel" -> Intent(context, AddTravelInsuranceDetails::class.java)
                    "Others" -> Intent(context, AddOtherInsuranceDetails::class.java)
                    else -> Intent(context, NoPolicyDocumentActivity::class.java) // fallback
                }
                context.startActivity(intent)
            }
            .background(Color.White)
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = "$name Icon",
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = name,
            style = textname
        )
    }
}


@Preview(showBackground = true)
@Composable
fun InsuranceCategoryPreview() {
    InsuranceApplicationTheme {
        InsuranceCategoryScreen()
    }
}
