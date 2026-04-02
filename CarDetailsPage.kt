package com.app.insuranceapplication.screens

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.app.insuranceapplication.screens.ui.theme.Padding20
import com.app.insuranceapplication.screens.ui.theme.Padding25

class CarDetailsPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val bikeName = intent.getStringExtra("bike_name") ?: ""
        val vehicleNumber = intent.getStringExtra("vehicle_number") ?: ""
        enableEdgeToEdge()
        // Make the status bar white and icons dark
        window.statusBarColor = android.graphics.Color.WHITE
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        androidx.compose.material3.Surface(
                            tonalElevation = 4.dp, // elevation shadow
                            shadowElevation = 8.dp, // extra shadow
                            color = ButtonColor
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(ButtonColor)
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "VIEW PLANS",
                                    color = Color.White,
                                    fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    }) { innerPadding ->
                    Greeting4(
                        bikeName = bikeName,
                        vehicleNumber = vehicleNumber,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting4( bikeName: String,
               vehicleNumber: String,
               modifier: Modifier = Modifier) {
    val context = LocalContext.current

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
                        .padding(horizontal = 15.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Back Icon (Left)
                    Icon(
                        painter = painterResource(R.drawable.leftarrow),
                        contentDescription = null,
                        modifier = Modifier
                            .align(Alignment.CenterStart) // left
                            .size(Padding25)
                            .clickable {
                                val activity = context as? Activity
                                activity?.finish()
                            }
                    )

                    // Title (Centered both ways)
                    Text(
                        text = "Car details",
                        color = Color.Black,
                        fontFamily = FontFamily(Font(R.font.roboto_bold)),
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        modifier = Modifier.align(Alignment.Center) // true center
                    )

                    // Right Icon
                    Icon(
                        painter = painterResource(R.drawable.info_ins), // change icon if needed
                        contentDescription = "Edit",
                        modifier = Modifier
                            .align(Alignment.CenterEnd) // right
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

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(horizontal = 22.dp, vertical = 22.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // ✅ Title text
                        Text(
                            text = "Car number",
                            color = Color.Gray,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 14.sp
                        )

                        // ✅ Row for vehicle number (left) + right text
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = vehicleNumber,
                                color = Color.Black,
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                fontSize = 20.sp
                            )

                            Text(
                                text = "Change", // 👈 replace with your desired text
                                color = ButtonColor,
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                fontSize = 16.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "Which car do you drive?",
                            color = Color.Gray,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 14.sp
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = bikeName,
                                color = Color.Black,
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                fontSize = 20.sp
                            )

                            Image(
                                painter = painterResource(R.drawable.search_icon),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(Padding25)
                            )
                        }

                        Spacer(modifier = Modifier.height(15.dp))

                        Text(
                            text = "Search car name or model",
                            color = Color.Gray,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 14.sp
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "When was your car registered?",
                            color = Color.Gray,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 14.sp
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "2019",
                                color = Color.Black,
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                fontSize = 20.sp
                            )

                            Image(
                                painter = painterResource(R.drawable.downarrow),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(Padding20)
                                    .clickable {
                                        val activity = context as? Activity
                                        activity?.finish()
                                    }
                            )
                        }

                            Spacer(modifier = Modifier.height(20.dp))

                            Text(
                                text = "What do you use the Car for?",
                                color = Color.Gray,
                                fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                fontSize = 14.sp
                            )
                                SelectableOptionRow()

                        Text(
                            text = "What is your previous policy type?",
                            color = Color.Gray,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 14.sp
                        )
                             SelectablePolicyType()

                        Text(
                            text = "Did car ownership change in the last 12 months?",
                            color = Color.Gray,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 14.sp
                        )
                            SelectableOwnership()

                        Text(
                            text = "Has your previous policy expired?",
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

@Composable
fun SelectableOptionRow() {
    var selectedOption by remember { mutableStateOf("Personal") }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp),
        horizontalArrangement = Arrangement.Start,
    ) {
        OptionBox(
            text = "Personal",
            isSelected = selectedOption == "Personal",
            onClick = { selectedOption = "Personal" },
            modifier = Modifier
                .width(95.dp)
                .height(42.dp)
        )

        Spacer(modifier = Modifier.width(10.dp))

        OptionBox(
            text = "Taxi",
            isSelected = selectedOption == "Taxi",
            onClick = { selectedOption = "Taxi" },
            modifier = Modifier
                .width(75.dp)
                .height(42.dp)
        )
    }
}

@Composable
fun SelectablePolicyType() {
    var selectedOption by remember { mutableStateOf("Comprehensive") }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp),
        horizontalArrangement = Arrangement.Start,
    ) {
        OptionBox(
            text = "Comprehensive",
            isSelected = selectedOption == "Comprehensive",
            onClick = { selectedOption = "Comprehensive" },
            modifier = Modifier
                .width(135.dp)
                .height(42.dp)
        )

        Spacer(modifier = Modifier.width(10.dp))

        OptionBox(
            text = "Third Party",
            isSelected = selectedOption == "Third Party",
            onClick = { selectedOption = "Third Party" },
            modifier = Modifier
                .width(115.dp)
                .height(42.dp)
        )
    }
}

@Composable
fun SelectableOwnership() {
    var selectedOption by remember { mutableStateOf("No") }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp),
        horizontalArrangement = Arrangement.Start,
    ) {
        OptionBox(
            text = "Yes",
            isSelected = selectedOption == "Yes",
            onClick = { selectedOption = "Yes" },
            modifier = Modifier
                .width(75.dp)
                .height(42.dp)
        )

        Spacer(modifier = Modifier.width(10.dp))

        OptionBox(
            text = "No",
            isSelected = selectedOption == "No",
            onClick = { selectedOption = "No" },
            modifier = Modifier
                .width(75.dp)
                .height(42.dp)
        )
    }
}

@Composable
fun SelectablePolicyPeriod() {
    var selectedOption by remember { mutableStateOf("Yes") }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp),
        horizontalArrangement = Arrangement.Start,
    ) {
        OptionBox(
            text = "Yes",
            isSelected = selectedOption == "Yes",
            onClick = { selectedOption = "Yes" },
            modifier = Modifier
                .width(75.dp)
                .height(42.dp)
        )

        Spacer(modifier = Modifier.width(10.dp))

        OptionBox(
            text = "No",
            isSelected = selectedOption == "No",
            onClick = { selectedOption = "No" },
            modifier = Modifier
                .width(75.dp)
                .height(42.dp)
        )
    }
}

@Composable
fun OptionBox(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val purple = Color(0xFF636AE8)
    val darkGreen = Color(0xFF006400)

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(if (isSelected) darkGreen else Color.White)
            .border(
                width = 2.dp,
                color = if (isSelected) darkGreen else purple,
                shape = RoundedCornerShape(6.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontFamily = FontFamily(Font(R.font.roboto_medium)),
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.White else purple
        )
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview5() {
    InsuranceApplicationTheme {
        Greeting4("Android", vehicleNumber = String())
    }
}