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
import androidx.compose.material.TabRowDefaults.Divider
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.app.insuranceapplication.R
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import com.app.insuranceapplication.screens.ui.theme.Purple40
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding12
import com.app.insuranceapplication.screens.ui.theme.Padding25
import com.app.insuranceapplication.screens.ui.theme.Padding4
import com.app.insuranceapplication.screens.ui.theme.Padding8
import com.app.insuranceapplication.screens.ui.theme.Purple40

class SelectBikePlanActivity : ComponentActivity() {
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
                            color = Color.LightGray
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color.LightGray)
                                    .padding(vertical = 12.dp)
                            ) {
                                Text(
                                    text = "Note: Prices are exclusive of GST",
                                    color = Color.Black,
                                    fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(Padding8).padding(start = 16.dp)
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
                        Greeting6(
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
fun Greeting6(bikeName: String,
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
                            text = "Select Plan",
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
                            text = "Bike Details",
                            color = Color.Black,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 14.sp
                        )

                        Text(
                            text = "Modify",
                            color = Purple40,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 14.sp,
                            modifier = Modifier.clickable {
                                // 👉 Add intent or logic for "Change"
                            }
                        )
                    }

                    // ✅ Row for Vehicle Number + Another Text
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = vehicleNumber + " - ",
                            color = Color.Gray,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 16.sp
                        )

                        Text(
                            text = bikeName,
                            color = Color.Gray,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 16.sp
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(10.dp))
            }

            // Inside LazyColumn after your previous item
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left Spinner
                    CurvedSpinner(
                        label = "Plan",
                        options = listOf("Own Damage", "Option 2", "Option 3"),
                        modifier = Modifier.weight(1f)
                    )

                    // Right Spinner
                    CurvedSpinner(
                        label = "IDV",
                        options = listOf("Minimum", "Option B", "Option C"),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }

            item {
                Divider(
                    color = Color.Gray.copy(alpha = 0.5f), // subtle gray line
                    thickness = 1.dp,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                var isChecked by remember { mutableStateOf(false) }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp, end = 16.dp, bottom = 6.dp, start = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    // Left small image
                    Image(
                        painter = painterResource(R.drawable.bike_ins),
                        contentDescription = "Left Icon",
                        modifier = Modifier.size(22.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp)) // spacing

                    // Text
                    Text(
                        text = "Add Zero Depreciation",
                        color = Color.Black,
                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                        fontSize = 16.sp
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    // Middle small image
                    Image(
                        painter = painterResource(R.drawable.info_ins),
                        contentDescription = "Middle Icon",
                        modifier = Modifier.size(20.dp),
                        colorFilter = ColorFilter.tint(Color.LightGray)
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    Switch(
                        checked = isChecked,
                        onCheckedChange = { isChecked = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = Purple40,
                            uncheckedThumbColor = Color.White,
                            uncheckedTrackColor = Color.Gray
                        ),
                        modifier = Modifier.scale(0.8f)
                    )
                }
            }

            item {
                Divider(
                    color = Color.Gray.copy(alpha = 0.5f), // subtle gray line
                    thickness = 1.dp,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                RepeatedCurvedBoxes()
            }
        }
    }
}

@Composable
fun CurvedSpinner(
    label: String,
    options: List<String>,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf(options[0]) }

    Box(modifier = modifier) {
        OutlinedCard(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable { expanded = true },
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.outlinedCardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color.White)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Texts on left
                Column {
                    Text(
                        text = label,
                        color = Color.Gray,
                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                        fontSize = 14.sp
                    )
                    Text(
                        text = selectedOption,
                        color = Color.Black,
                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                        fontSize = 16.sp
                    )
                }

                // Down arrow icon on right
                Icon(
                    painter = painterResource(id = R.drawable.arrow_down),
                    contentDescription = "Dropdown arrow",
                    modifier = Modifier.size(10.dp)
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(12.dp)
                )
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        selectedOption = option
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun RepeatedCurvedBoxes() {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp) // spacing between cards
    ) {
        repeat(10) { index ->
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp), // fixed height for neatness
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left image
                    Image(
                        painter = painterResource(R.drawable.bike_ins),
                        contentDescription = "Icon",
                        modifier = Modifier.size(40.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    // Heading + Subheading
                    Column(
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "ICICI Lombard",
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 16.sp,
                            color = Color.Black
                        )
                        Text(
                            text = "IDV: ₹60,720",
                            fontFamily = FontFamily(Font(R.font.roboto_medium)),
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f)) // pushes right box to corner

                    // Right small curved square box
                    OutlinedCard(
                        modifier = Modifier.width(120.dp)   // set width
                            .height(55.dp), // set height
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(2.dp, Purple40),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(2.dp)
                                .clickable {
                                    val intent = Intent(context, ActiveTPDetails::class.java)
                                    context.startActivity(intent)
                                },
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Buy Now",
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                fontSize = 12.sp,
                                color = Purple40
                            )
                            Text(
                                text = "₹427",
                                fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                fontSize = 15.sp,
                                color = Purple40
                            )
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview7() {
    InsuranceApplicationTheme {
        Greeting6("Android", vehicleNumber = String())
    }
}