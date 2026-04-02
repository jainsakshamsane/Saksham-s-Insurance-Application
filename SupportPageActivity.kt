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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.textname2

class SupportPageActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                SupportPageScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupportPageScreen() {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    val languages = listOf("English", "Hindi")
    var selectedLanguage by remember { mutableStateOf("English") }

    val insuranceItems = listOf(
        InsuranceItem("Bike Insurance", R.drawable.info_ins),
        InsuranceItem("Car Insurance", R.drawable.info_ins),
        InsuranceItem("Group Personal Accident Insurance", R.drawable.info_ins),
        InsuranceItem("Health Insurance", R.drawable.info_ins),
        InsuranceItem("International Travel Insurance", R.drawable.info_ins),
        InsuranceItem("Shop Insurance", R.drawable.info_ins),
        InsuranceItem("Super Top-up", R.drawable.info_ins),
        InsuranceItem("Term Life Insurance", R.drawable.info_ins),
    )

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
                    // Back button
                    Icon(
                        painter = painterResource(R.drawable.leftarrow),
                        contentDescription = "Back",
                        tint = Color.Black,
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { (context as? Activity)?.finish() }
                    )

                    // Language dropdown
                    Box {
                        Text(
                            text = selectedLanguage,
                            color = Color.Black,
                            modifier = Modifier
                                .clickable { expanded = true }
                                .background(Color.White, RoundedCornerShape(6.dp))
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            languages.forEach { lang ->
                                DropdownMenuItem(
                                    text = { Text(lang) },
                                    onClick = {
                                        selectedLanguage = lang
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Title
                Text(
                    modifier = Modifier.padding(start = 10.dp),
                    text = "Insurance",
                    style = Heading
                )
            }
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .navigationBarsPadding(),

                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = {  },
                    colors = ButtonDefaults.buttonColors(containerColor = AppMain),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text("Insurance Transaction Support", color = Color.White, fontSize = 16.sp)
                }
            }
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(innerPadding)
                .padding(12.dp)
        ) {
            items(insuranceItems) { item ->
                InsuranceCard(item)
            }
        }
    }
}

@Composable
fun InsuranceCard(item: InsuranceItem) {
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .padding(8.dp)
            .clip(RoundedCornerShape(12.dp))
           .background(Color.White)
            .fillMaxWidth()
            .height(100.dp)
            .clickable {
                when (item.title) {
                    "Bike Insurance" -> {
                        context.startActivity(
                            Intent(context, BikeInsuranceActivity::class.java)
                        )
                    }
                    "Car Insurance" -> {
                        context.startActivity(
                            Intent(context, CarInsuranceActivity::class.java)
                        )
                    }
                    "Group Personal Accident Insurance" -> {
                        context.startActivity(
                            Intent(context, GroupPersonalAccidentInsurance::class.java)
                        )
                    }
                    "Health Insurance" -> {
                        context.startActivity(
                            Intent(context, HealthInsuranceActivity::class.java)
                        )
                    }
                    "International Travel Insurance" -> {
                        context.startActivity(
                            Intent(context, InternationalTravelInsuranceActivity::class.java)
                        )
                    }
                    "Shop Insurance" -> {
                        context.startActivity(
                            Intent(context, ShopInsuranceActivity::class.java)
                        )
                    }
                    "Super Top-up" -> {
                        context.startActivity(
                            Intent(context, SuperTopUpActivity::class.java)
                        )
                    }
                    "Term Life Insurance" -> {
                        context.startActivity(
                            Intent(context, TermLifeInsuranceActivity::class.java)
                        )
                    }
                    "Home Insurance" -> {
                        context.startActivity(
                            Intent(context, HomeInsuranceActivity::class.java)
                        )
                    }
                    // add more if needed later
                }
            }
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(item.iconRes),
                contentDescription = item.title,
                tint = Color.Black,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = item.title,
                style = textname2.copy(lineHeight = 20.sp),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 2
            )
        }
    }
}

data class InsuranceItem(
    val title: String,
    val iconRes: Int
)
