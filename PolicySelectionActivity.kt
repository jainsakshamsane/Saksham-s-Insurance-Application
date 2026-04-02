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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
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
import com.app.insuranceapplication.screens.ui.theme.DarkGreen
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding25
import com.app.insuranceapplication.screens.ui.theme.Padding320
import com.app.insuranceapplication.screens.ui.theme.Padding40
import com.app.insuranceapplication.screens.ui.theme.Padding8
import com.app.insuranceapplication.screens.ui.theme.Purple40
import com.app.insuranceapplication.screens.ui.theme.VeryLightGreen
import com.google.accompanist.flowlayout.FlowRow

class PolicySelectionActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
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
                                    .clickable { }
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "CONTINUE",
                                    color = Color.Black,
                                    fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    modifier = Modifier.padding(Padding8)
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Greeting10(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting10(name: String, modifier: Modifier = Modifier) {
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
                            painter = painterResource(R.drawable.leftarrow),
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier
                                .size(Padding25)
                                .clickable {
                                    val activity = context as? Activity
                                    activity?.finish()
                                }
                        )

                        Spacer(modifier = Modifier.width(15.dp))

                        // Title (right after back icon)
                        Text(
                            text = "Health Insurance",
                            color = Color.Black,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp
                        )
                    }

                    // 🔹 Two replicate rows at top right corner
                    Row(
                        modifier = Modifier
                            .align(Alignment.CenterEnd),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp) // space between both rows
                    ) {
                        // First row
                        Row(
                            modifier = Modifier
                                .border(1.dp, Color.Green, RoundedCornerShape(6.dp))
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color.White)
                                .padding(horizontal = 4.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "En",
                                fontSize = 12.sp,
                                color = Color.Green,
                                fontFamily = FontFamily(Font(R.font.roboto_regular))
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Icon(
                                painter = painterResource(R.drawable.downarrow),
                                contentDescription = "Dropdown",
                                modifier = Modifier.size(14.dp),
                                tint = Color.Green
                            )
                        }

                        // Second replicate row
                        Row(
                            modifier = Modifier
                                .border(1.dp, VeryLightGreen, RoundedCornerShape(6.dp))
                                .clip(RoundedCornerShape(6.dp))
                                .background(VeryLightGreen)
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Image(
                                painter = painterResource(R.drawable.phonecall),
                                contentDescription = "Dropdown",
                                modifier = Modifier.size(14.dp),
                                colorFilter = ColorFilter.tint(DarkGreen)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Help",
                                fontSize = 12.sp,
                                color = DarkGreen,
                                fontFamily = FontFamily(Font(R.font.roboto_regular))
                            )
                        }
                    }
                }
            }


            item {
                Spacer(modifier = Modifier.height(2.dp))
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    // ✅ Progress text
                    Text(
                        text = "100% complete",
                        color = Color.Black,
                        fontFamily = FontFamily(Font(R.font.roboto_bold)),
                        fontSize = 16.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // ✅ Progress bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(12.dp) // thickness of bar
                            .background(
                                Color.LightGray.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(6.dp)
                            )
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(1f)
                                .height(12.dp)
                                .background(
                                    Color(0xFF4CAF50),
                                    shape = RoundedCornerShape(6.dp)
                                ) // green progress
                        )
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    // ✅ Next label
                    Text(
                        text = "Select your policy",
                        color = Color.Black,
                        fontFamily = FontFamily(Font(R.font.roboto_bold)),
                        fontSize = 28.sp
                    )
                }
            }


            item {
                Spacer(modifier = Modifier.height(14.dp))
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(top = 6.dp, end = 16.dp, bottom = Padding40, start = 16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Left small image
                        Image(
                            painter = painterResource(R.drawable.insurance_health),
                            contentDescription = "Left Icon",
                            modifier = Modifier.size(34.dp)
                        )

                        Spacer(modifier = Modifier.width(10.dp))
                        // Text above the row
                        Text(
                            text = "This will help us in finding the appropriate & best policy for your health",
                            color = Color.Black,
                            fontSize = 16.sp,
                            fontFamily = FontFamily(Font(R.font.roboto_regular))
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp)) // space between text and row

                    // Row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        var inputText by remember { mutableStateOf("") }
                        var borderColor by remember { mutableStateOf(ButtonColor) } // default border color

                        // Editable Box
                        Row(
                            modifier = Modifier
                                .weight(1f) // take remaining space
                                .border(
                                    1.dp,
                                    borderColor,
                                    RoundedCornerShape(8.dp)
                                )
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.White),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Editable TextField
                            BasicTextField(
                                value = inputText,
                                onValueChange = {
                                    inputText = it
                                    borderColor = ButtonColor // reset border when typing
                                },
                                singleLine = true,
                                textStyle = TextStyle(fontSize = 14.sp, color = Color.Black),
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(vertical = 12.dp, horizontal = 8.dp),
                                decorationBox = { innerTextField ->
                                    Box {
                                        if (inputText.isEmpty()) {
                                            Text(
                                                text = "Search your policy",
                                                fontSize = 14.sp,
                                                color = Color.Gray
                                            )
                                        }
                                        innerTextField()
                                    }
                                }
                            )

                            Spacer(modifier = Modifier.width(14.dp)) // spacing between box and right icon

                            // Right small down arrow
                            Icon(
                                painter = painterResource(R.drawable.search_icon),
                                contentDescription = "Dropdown",
                                modifier = Modifier.size(16.dp),
                                tint = Color.Black
                            )

                            Spacer(modifier = Modifier.width(14.dp))
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Popular policies",
                            color = Color.Black,
                            fontFamily = FontFamily(Font(R.font.roboto_bold)),
                            fontSize = 16.sp
                        )
                    }

                    RepeatedPolicyBoxes()
                }
            }
        }
    }
}

@Composable
fun RepeatedPolicyBoxes() {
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
                        painter = painterResource(R.drawable.insurance_health),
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
                                text = "Select",
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                fontSize = 12.sp,
                                color = Purple40
                            )
                            Text(
                                text = "₹499/ P.M.",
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
fun GreetingPreview11() {
    InsuranceApplicationTheme {
        Greeting10("Android")
    }
}