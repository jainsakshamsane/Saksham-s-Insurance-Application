package com.app.insuranceapplication.screens

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.TabRowDefaults.Divider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ElevatedCard
import androidx.compose.runtime.*
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding25

class BikeDetailsPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val bikeName = intent.getStringExtra("bike_name") ?: ""
        val vehicleNumber = intent.getStringExtra("vehicle_number") ?: ""
        enableEdgeToEdge()
        // Make the status bar white and icons dark
        window.statusBarColor = android.graphics.Color.WHITE
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        androidx.compose.material3.Surface(
                            tonalElevation = 4.dp, // elevation shadow
                            shadowElevation = 8.dp, // extra shadow
                            color = Color.White
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color.White)
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "ALL PRICES ARE EXCLUSIVE OF GST",
                                    color = Color.Black,
                                    fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Greeting3(
                        bikeName = bikeName,
                        vehicleNumber = vehicleNumber,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Greeting3(
    bikeName: String,
    vehicleNumber: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header Row
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(horizontal = 15.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Back Icon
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

                    Spacer(modifier = Modifier.width(18.dp))

                    // Another Icon
                    Image(
                        painter = painterResource(R.drawable.bike_ins),
                        contentDescription = null,
                        modifier = Modifier.size(28.dp)
                    )

                    Spacer(modifier = Modifier.width(18.dp))

                    // Heading + Subheading stacked
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = bikeName,
                                color = Color.Black,
                                fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                fontWeight = FontWeight.Bold,
                                fontSize = 22.sp
                            )

                            Spacer(modifier = Modifier.width(6.dp))

                            Icon(
                                painter = painterResource(R.drawable.pencil_icon), // replace with your pencil icon drawable
                                contentDescription = "Edit Bike Name",
                                modifier = Modifier
                                    .size(18.dp)
                                    .clickable {
                                        // handle pencil click
                                    }
                            )
                        }

                        Text(
                            text = vehicleNumber,
                            color = Color.Gray,
                            fontFamily = FontFamily(Font(R.font.roboto_medium)),
                            fontSize = 14.sp
                        )
                    }
                }

                // 🔽 Two spinners parallel
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SplitSpinner(
                        fixedText = "Policy Type",
                        options = listOf("Own Damage", "Car", "Truck"),
                        selectedOption = null,
                        onOptionSelected = { /* handle */ },
                        modifier = Modifier.weight(1f) // 👈 makes it take half width
                    )

                    SplitSpinner(
                        fixedText = "IDV",
                        options = listOf("Minimum", "Maximum", "Fire"),
                        selectedOption = null,
                        onOptionSelected = { /* handle */ },
                        modifier = Modifier.weight(1f) // 👈 makes it take half width
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))

                // 🔽 Horizontal line (full width)
                Divider(
                    color = Color.Gray.copy(alpha = 0.5f), // subtle gray line
                    thickness = 1.dp,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // 🔽 Two heading texts (left + right)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp), // same side padding as rest of UI
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Popular Add-Ons",
                        color = Color.Black,
                        fontFamily = FontFamily(Font(R.font.roboto_bold)),
                        fontSize = 16.sp
                    )

                    Text(
                        text = "View All",
                        color = ButtonColor,
                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                        fontSize = 16.sp,
                        modifier = Modifier.clickable {
                            val intent = Intent(context, BikeQuotesPage::class.java).apply {
                                putExtra("bike_name", bikeName)
                                putExtra("vehicle_number", vehicleNumber)
                            }
                            context.startActivity(intent)
                        }
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // ✅ Checkbox 1
                    CurvedCheckBoxWithText(
                        text = "Zero Dep"
                    )

                    // ✅ Checkbox 2
                    CurvedCheckBoxWithText(
                        text = "24x7 Roadside Assistance"
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))

                // ✅ "Showing 1 plan" box inside LazyColumn
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF5F5F5)) // light gray background
                        .padding(horizontal = 15.dp, vertical = 12.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // ✅ Title text
                        Text(
                            text = "Showing 1 plan",
                            color = Color.Black,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 18.sp
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // ✅ Elevated Card
                        ElevatedCard(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.elevatedCardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(22.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                // ✅ Left side content
                                Row(
                                    modifier = Modifier.weight(1f),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Icon
                                    Image(
                                        painter = painterResource(R.drawable.icicibank_logo), // replace with your icon
                                        contentDescription = null,
                                        modifier = Modifier.size(36.dp)
                                    )

                                    Spacer(modifier = Modifier.width(12.dp))

                                    // Texts stacked
                                    Column {
                                        Text(
                                            text = "ICICI Lombard >",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                            color = Color.Black
                                        )

                                        Text(
                                            text = "IDV ₹ 94,472",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                            color = Color.Black
                                        )

                                        Text(
                                            text = "~ 93% claim settlement",
                                            fontSize = 11.sp,
                                            fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                            color = Color.DarkGray
                                        )
                                    }
                                }

                                // ✅ Right side Button (center aligned vertically)
                                Button(
                                    onClick = { /* handle click */ },
                                    modifier = Modifier
                                        .height(40.dp),
                                    shape = RoundedCornerShape(20.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = ButtonColor)
                                ) {
                                    Text("₹ 649 >", fontSize = 14.sp, color = Color.White)
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(30.dp))
                        
                    }
                }
            }
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SplitSpinner(
    fixedText: String,
    options: List<String>,
    selectedOption: String? = null,
    onOptionSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    // ✅ If no selected option provided, default to first
    var currentSelection by remember {
        mutableStateOf(selectedOption ?: options.firstOrNull())
    }

    Box(
        modifier = modifier
            .height(30.dp)
            .clip(RoundedCornerShape(10.dp))
            .border(1.dp, Color.Gray, RoundedCornerShape(10.dp))
            .background(Color.White)
            .clickable { expanded = !expanded }
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left fixed part
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = fixedText,
                    fontSize = 12.sp,
                    color = Color.DarkGray,
                    fontWeight = FontWeight.Medium
                )
            }

            // Divider line
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight()
                    .background(Color.Gray.copy(alpha = 0.5f))
            )

            // Right dropdown part
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = currentSelection ?: "Select",
                    fontSize = 12.sp,
                    color = if (currentSelection == null) Color.Gray else Color.Black
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    tint = Color.Gray
                )
            }
        }

        // Dropdown menu
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(Color.White)
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        currentSelection = option
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}


@Composable
fun CurvedCheckBoxWithText(text: String) {
    var checked by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, if (checked) Color.Blue else Color.Gray, RoundedCornerShape(20.dp))
            .background(Color.White)
            .padding(horizontal = 10.dp)
            .clickable { checked = !checked },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = { checked = it },
            colors = androidx.compose.material3.CheckboxDefaults.colors(
                checkedColor = Color.Blue,
                uncheckedColor = Color.Gray
            )
        )

        Text(
            text = text,
            color = if (checked) Color.Black else Color.DarkGray,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily(Font(R.font.roboto_medium)),
            fontSize = 12.sp
        )
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview4() {
    InsuranceApplicationTheme {
        Greeting3("Android", vehicleNumber = String())
    }
}