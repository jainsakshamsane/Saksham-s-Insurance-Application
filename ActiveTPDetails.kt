package com.app.insuranceapplication.screens

import android.app.Activity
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.scale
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
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding10
import com.app.insuranceapplication.screens.ui.theme.Padding12
import com.app.insuranceapplication.screens.ui.theme.Padding14
import com.app.insuranceapplication.screens.ui.theme.Padding16
import com.app.insuranceapplication.screens.ui.theme.Padding20
import com.app.insuranceapplication.screens.ui.theme.Padding25
import com.app.insuranceapplication.screens.ui.theme.Padding4
import com.app.insuranceapplication.screens.ui.theme.Padding40
import com.app.insuranceapplication.screens.ui.theme.Padding8
import com.app.insuranceapplication.screens.ui.theme.Purple40

class ActiveTPDetails : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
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
                            tonalElevation = 4.dp,
                            shadowElevation = 8.dp,
                            color = Color.LightGray
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color.LightGray)
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "CONTINUE",
                                    color = Color.Black,
                                    fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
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
                        Greeting7(
                            name = "Android",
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
fun Greeting7(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var showPopup by remember { mutableStateOf(false) }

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
                            text = "Provide Active TP details",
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
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Padding10), // space from screen edges
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp) // equal padding inside the card
                    ) {
                            Text(
                                text = "Active TP policy details",
                                color = Color.Black,
                                fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                fontSize = 18.sp
                            )

                            Text(
                                text = "We just need to make sure you have an active Third Party only policy valid for at least a year so we can go ahead and issue you the Own Damage only policy as per your need.",
                                color = Color.Gray,
                                fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                fontSize = 14.sp,
                                modifier = Modifier.clickable {
                                    // 👉 Add intent or logic for "Change"
                                }
                            )

                        Spacer(modifier = Modifier.height(40.dp))

                        var insurername by remember { mutableStateOf("") }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // ✅ Editable text field with hint
                                BasicTextField(
                                    value = insurername,
                                    onValueChange = { insurername = it },
                                    modifier = Modifier.weight(1f),
                                    textStyle = TextStyle(
                                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                        fontSize = 20.sp,
                                        color = Color.Black
                                    ),
                                    singleLine = true,
                                    decorationBox = { innerTextField ->
                                        Box(
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            if (insurername.isEmpty()) {
                                                Text(
                                                    text = "Active TP Insurer Name", // hint
                                                    fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                                    fontSize = 20.sp,
                                                    color = Color.Gray
                                                )
                                            }
                                            innerTextField()
                                        }
                                    }
                                )

                                // ✅ Right-side icon (sits above underline)
                                Icon(
                                    painter = painterResource(id = R.drawable.arrow_down),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clickable {
                                            showPopup = true
                                        }
                                        .padding(start = 8.dp),
                                    tint = Purple40
                                )
                            }

                            // ✅ underline spans full width (text + icon)
                            Spacer(modifier = Modifier.height(6.dp))
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(Color.Gray)
                            )
                        }

                        Spacer(modifier = Modifier.height(40.dp))

                        var policyenddate by remember { mutableStateOf("") }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // ✅ Editable text field with hint
                                BasicTextField(
                                    value = policyenddate,
                                    onValueChange = { policyenddate = it },
                                    modifier = Modifier.weight(1f),
                                    textStyle = TextStyle(
                                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                        fontSize = 20.sp,
                                        color = Color.Black
                                    ),
                                    singleLine = true,
                                    decorationBox = { innerTextField ->
                                        Box(
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            if (policyenddate.isEmpty()) {
                                                Text(
                                                    text = "Active TP Policy End Date", // hint
                                                    fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                                    fontSize = 20.sp,
                                                    color = Color.Gray
                                                )
                                            }
                                            innerTextField()
                                        }
                                    }
                                )

                                // ✅ Right-side icon (sits above underline)
                                Icon(
                                    painter = painterResource(id = R.drawable.calendar),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(34.dp)
                                        .padding(start = 8.dp),
                                    tint = Purple40
                                )
                            }

                            // ✅ underline spans full width (text + icon)
                            Spacer(modifier = Modifier.height(6.dp))
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(Color.Gray)
                            )
                        }

                        Spacer(modifier = Modifier.height(40.dp))

                        BasicTextField(
                            value = "",
                            onValueChange = {}, // no-op
                            modifier = Modifier.fillMaxWidth(),
                            textStyle = TextStyle(
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                fontSize = 20.sp,
                                color = Color.Black
                            ),
                            singleLine = true,
                            decorationBox = { innerTextField ->
                                Column {
                                    Box(
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        // Always show hint since value never changes
                                        Text(
                                            text = "Active TP Policy Number",
                                            fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                            fontSize = 20.sp,
                                            color = Color.Gray
                                        )
                                        innerTextField()
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Box(
                                        Modifier
                                            .fillMaxWidth()
                                            .height(1.dp)
                                            .background(Color.Gray)
                                    )
                                }
                            }
                        )

                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }
            }
        }
    }
    if (showPopup) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0x80000000)) // semi-transparent overlay
                .clickable { showPopup = false }, // dismiss on outside click
            contentAlignment = Alignment.BottomCenter
        ) {
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(625.dp),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                elevation = CardDefaults.elevatedCardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(Padding10)
                ) {
                    // Heading row with cancel "X"
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = Padding10, start = Padding10, end = Padding10),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Active TP Insurer Name",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Text(
                            text = "X",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            modifier = Modifier.clickable { showPopup = false }
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Five vertical texts with icons
                    Column(
                        verticalArrangement = Arrangement.spacedBy(14.dp), // more vertical space
                        modifier = Modifier.padding(top = Padding10, start = Padding10, end = Padding10)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Acko General Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Bajaj Allianz General Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Bharti AXA General Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Cholamandalam MS General Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("DHFL General Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Edelweiss General Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Future Generali India Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Go Digit General Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("HDFC ERGO General Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("ICICI Lombard General Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("IFFCO Tokio General Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview8() {
    InsuranceApplicationTheme {
        Greeting7("Android")
    }
}