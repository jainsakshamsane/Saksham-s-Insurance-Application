package com.app.insuranceapplication.screens

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.SemanticsProperties.ImeAction
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding10
import com.app.insuranceapplication.screens.ui.theme.Padding12
import com.app.insuranceapplication.screens.ui.theme.Padding2
import com.app.insuranceapplication.screens.ui.theme.Padding20
import com.app.insuranceapplication.screens.ui.theme.Padding25
import com.app.insuranceapplication.screens.ui.theme.Padding30
import com.app.insuranceapplication.screens.ui.theme.Padding4
import com.app.insuranceapplication.screens.ui.theme.Padding5
import com.app.insuranceapplication.screens.ui.theme.Padding8
import com.app.insuranceapplication.screens.ui.theme.Purple40
import com.app.insuranceapplication.screens.ui.theme.Purple80

class BikeQuotesPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val bikeName = intent.getStringExtra("bike_name") ?: ""
        val vehicleNumber = intent.getStringExtra("vehicle_number") ?: ""
        // Make the status bar white and icons dark
        window.statusBarColor = android.graphics.Color.WHITE
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            val context = LocalContext.current
            InsuranceApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        androidx.compose.material3.Surface(
                            tonalElevation = 4.dp,
                            shadowElevation = 8.dp,
                            color = Purple40
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Purple40)
                                    .clickable {
                                        val intent = Intent(context, SelectBikePlanActivity::class.java).apply {
                                            putExtra("bike_name", bikeName)
                                            putExtra("vehicle_number", vehicleNumber)
                                        }
                                        context.startActivity(intent)
                                        startActivity(intent)
                                    }
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "VIEW QUOTES",
                                    color = Color.White,
                                    fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    modifier = Modifier.padding(Padding8)
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        // Your main content
                        Greeting5(
                            bikeName = bikeName,
                            vehicleNumber = vehicleNumber,
                            modifier = Modifier.fillMaxSize()
                        )

                        Button(
                            onClick = { /* handle click */ },
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(bottom = 8.dp), // add right spacing too
                            shape = RoundedCornerShape(
                                topStart = 12.dp,
                                bottomStart = 12.dp,
                                topEnd = 0.dp,
                                bottomEnd = 0.dp
                            ),
                            colors = ButtonDefaults.buttonColors(containerColor = ButtonColor)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(Padding4)
                            ) {
                                Image(
                                    painter = painterResource(R.drawable.headphones),
                                    contentDescription = "Help",
                                    modifier = Modifier
                                        .size(36.dp)
                                        .padding(end = 12.dp) // space between icon & text
                                )
                                Text(
                                    text = "NEED HELP?",
                                    fontSize = 14.sp,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting5(bikeName: String,
               vehicleNumber: String,
               modifier: Modifier = Modifier) {

    val context = LocalContext.current

    // Vehicle Number
    var vehicleNumberState by remember { mutableStateOf(vehicleNumber) }
    var bikenameState by remember { mutableStateOf(bikeName)}
    var bikeyear by remember { mutableStateOf("2019")}

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header Row
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp) // standard toolbar height
                        .background(Color.White)
                        .padding(horizontal = 15.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.align(Alignment.CenterStart)
                    ) {
                        // Back Icon (Left)
                        Icon(
                            painter = painterResource(R.drawable.back_icon),
                            contentDescription = null,
                            modifier = Modifier
                                .size(Padding25)
                                .clickable {
                                    val activity = context as? Activity
                                    activity?.finish()
                                }
                        )

                        Spacer(modifier = Modifier.width(15.dp)) // spacing between icon and text

                        // Title (right after back icon)
                        Text(
                            text = "Bike details",
                            color = Color.Black,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp
                        )
                    }

                    // Right Icon (remains on the far right)
                    Icon(
                        painter = painterResource(R.drawable.info_ins),
                        contentDescription = "Edit",
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .size(24.dp)
                            .clickable {
                                // handle click
                            }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(10.dp))
            }

            item {
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp), // space from screen edges
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp) // equal padding inside the card
                    ) {
                        // ✅ Row for vehicle number (left) + right text
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Bike number",
                                color = Color.Gray,
                                fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                fontSize = 14.sp
                            )

                            Text(
                                text = "Change",
                                color = Purple40,
                                fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                fontSize = 14.sp,
                                modifier = Modifier.clickable {
                                    // 👉 Add intent or logic for "Change"
                                }
                            )
                        }

                        // ✅ TextField below the Row
                        BasicTextField(
                            value = vehicleNumberState,
                            onValueChange = { vehicleNumberState = it },
                            modifier = Modifier.fillMaxWidth(),
                            textStyle = TextStyle(
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                fontSize = 20.sp,
                                color = Color.Black
                            ),
                            singleLine = true
                        ) { innerTextField ->
                            Column {
                                innerTextField()
                                Spacer(modifier = Modifier.height(4.dp))
                                Box(
                                    Modifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(Color.Gray)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = "Which bike do you ride?",
                                color = Color.Gray,
                                fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                fontSize = 14.sp
                            )

                            Image(
                                painter = painterResource(R.drawable.search_icon),
                                contentDescription = null,
                                modifier = Modifier.size(Padding25),
                                colorFilter = ColorFilter.tint(Purple40)
                            )

                        }

                        BasicTextField(
                            value = bikenameState,
                            onValueChange = { bikenameState = it },
                            modifier = Modifier.fillMaxWidth(),
                            textStyle = TextStyle(
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                fontSize = 20.sp,
                                color = Color.Black
                            ),
                            singleLine = true
                        ) { innerTextField ->
                            Column {
                                innerTextField()
                                Spacer(modifier = Modifier.height(4.dp))
                                Box(
                                    Modifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(Color.Gray)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = "When was your bike registered?",
                                color = Color.Gray,
                                fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                fontSize = 14.sp
                            )

                            Image(
                                painter = painterResource(R.drawable.arrow_down),
                                contentDescription = null,
                                colorFilter = ColorFilter.tint(Purple40),
                                modifier = Modifier.size(Padding12)
                            )
                        }

                        BasicTextField(
                            value = bikeyear,
                            onValueChange = { bikeyear = it },
                            modifier = Modifier.fillMaxWidth(),
                            textStyle = TextStyle(
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                fontSize = 20.sp,
                                color = Color.Black
                            ),
                            singleLine = true
                        ) { innerTextField ->
                            Column {
                                innerTextField()
                                Spacer(modifier = Modifier.height(4.dp))
                                Box(
                                    Modifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(Color.Gray)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "Has your Own Damage policy expired 90 days before?",
                            color = Color.Gray,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 14.sp
                        )

                        SelectablePolicyPeriod()
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview6() {
    InsuranceApplicationTheme {
        Greeting5("Android", vehicleNumber = String())
    }
}