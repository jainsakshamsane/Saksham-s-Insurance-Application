package com.app.insuranceapplication.screens

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding100
import com.app.insuranceapplication.screens.ui.theme.Padding25
import com.app.insuranceapplication.screens.ui.theme.Textthree
import com.app.insuranceapplication.screens.ui.theme.Texttwo
import com.app.insuranceapplication.screens.ui.theme.textname
import com.app.insuranceapplication.screens.ui.theme.textname1
import com.google.accompanist.flowlayout.FlowRow

class AddLifePolicyDetails : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Make the status bar white and icons dark
        window.statusBarColor = android.graphics.Color.WHITE
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        androidx.compose.material3.Surface(
                            tonalElevation = 14.dp, // elevation shadow
                            shadowElevation = 14.dp, // extra shadow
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
                                    text = "Add Policy",
                                    color = Color.Black,
                                    fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Greeting14(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting14(name: String, modifier: Modifier = Modifier) {
    var selectedFileName by remember { mutableStateOf("Upload Document") }

    val context = LocalContext.current
    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val fileName = uri.lastPathSegment?.substringAfterLast("/") ?: "Selected Document"
            selectedFileName = fileName
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(16.dp)
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(28.dp)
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
                        text = "Add Life Policy",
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

        Spacer(modifier = Modifier.height(24.dp))

        // 🔹 Scrollable content starts here
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()) // ✅ makes below content scrollable
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                onClick = { filePickerLauncher.launch("*/*") }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    // ✅ Heading
                    Text(
                        text = "Policy Document",
                        style = Textthree,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    // ✅ Subheading
                    Text(
                        text = "You can delete or download this at any time",
                        style = textname1,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // ✅ Centered Column content with border
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                width = 1.dp,                // thin border
                                color = Color.Gray,         // border color
                                shape = RoundedCornerShape(12.dp) // curved edges
                            )
                            .padding(16.dp), // spacing inside border
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.upload),
                            contentDescription = "Upload",
                            modifier = Modifier.size(32.dp),
                            tint = AppMain
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Upload Policy Document",
                            color = AppMain,
                            style = Texttwo,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(3.dp))

                        Text(
                            text = "PDF Format, Max size: 20MB",
                            style = textname,
                            color = Color.Gray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Padding100),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp) // equal padding inside the card
                ) {
                    // ✅ Row for vehicle number (left) + right text
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Life Insurance Policy",
                            style = Textthree,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )

                        Text(
                            text = "Ensure your details are correct, you can edit them later",
                            style = textname1,
                            color = Color.Gray
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = "Policy nickname *",
                            style = textname1,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        var inputText by remember { mutableStateOf("") }
                        var borderColor by remember { mutableStateOf(ButtonColor) } // default border color

                        Row(
                            modifier = Modifier
                                .border(
                                    1.dp,
                                    Color.Gray,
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
                                                text = "Enter your policy nickname",
                                                fontSize = 14.sp,
                                                color = Color.Gray
                                            )
                                        }
                                        innerTextField()
                                    }
                                }
                            )

                            Spacer(modifier = Modifier.width(14.dp))
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "We will help you with renewal reminders",
                            style = textname1,
                            color = Color.Gray
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = "Select premium payment frequency *",
                            style = textname1,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        val cities = listOf(
                            "Monthly", "Quaterly", "Half yearly", "Annually"
                        )

                        var inputText by remember { mutableStateOf("") }

                        FlowRow(
                            mainAxisSpacing = 8.dp, // horizontal spacing between chips
                            crossAxisSpacing = 8.dp, // vertical spacing between rows
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            cities.forEach { city ->
                                val isHighlighted = inputText.isNotEmpty() &&
                                        city.startsWith(inputText, ignoreCase = true)

                                androidx.compose.material3.Surface(
                                    color = Color.White,
                                    shape = RoundedCornerShape(10.dp), // curved chip
                                    modifier = Modifier.clickable {
                                        inputText = city
                                    },
                                    tonalElevation = 2.dp
                                ) {
                                    Text(
                                        text = city,
                                        color = if (isHighlighted) ButtonColor else Color.Black,
                                        fontSize = 14.sp,
                                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                        modifier = Modifier
                                            .border(
                                                width = 1.dp,
                                                color = if (isHighlighted) ButtonColor else Color.Gray,
                                                shape = RoundedCornerShape(10.dp)
                                            )
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = "Next Payment date",
                            style = textname1,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        var inputText by remember { mutableStateOf("") }
                        var borderColor by remember { mutableStateOf(ButtonColor) } // default border color

                        Row(
                            modifier = Modifier
                                .border(
                                    1.dp,
                                    Color.Gray,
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
                                                text = "DD/MM/YYYY",
                                                fontSize = 14.sp,
                                                color = Color.Gray
                                            )
                                        }
                                        innerTextField()
                                    }
                                }
                            )
                            Spacer(modifier = Modifier.width(14.dp))
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "I only remember next payment month",
                            style = textname1,
                            color = Color.Gray
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = "Which insurer have you taken policy from? *",
                            style = textname1,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        var expanded by remember { mutableStateOf(false) }
                        var selectedOption by remember { mutableStateOf("Select") } // default option
                        val options = listOf("Select", "Tata AIG", "Shriram Insurance")

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.White)
                                .clickable { expanded = true }
                                .padding(horizontal = 12.dp, vertical = 12.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = selectedOption,
                                    fontSize = 14.sp,
                                    color = Color.Gray
                                )

                                // 🔽 Arrow icon (changes based on expanded state)
                                Icon(
                                    imageVector = if (expanded)
                                        androidx.compose.material.icons.Icons.Default.KeyboardArrowUp
                                    else
                                        androidx.compose.material.icons.Icons.Default.KeyboardArrowDown,
                                    contentDescription = null,
                                    tint = Color.Gray,
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            androidx.compose.material3.DropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false }
                            ) {
                                options.forEach { option ->
                                    androidx.compose.material3.DropdownMenuItem(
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

                    Spacer(modifier = Modifier.height(20.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = "Plan type *",
                            style = textname1,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        var expanded by remember { mutableStateOf(false) }
                        var selectedOption by remember { mutableStateOf("Select") } // default option
                        val options = listOf("Select", "Monthly", "Annually")

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.White)
                                .clickable { expanded = true }
                                .padding(horizontal = 12.dp, vertical = 12.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = selectedOption,
                                    fontSize = 14.sp,
                                    color = Color.Gray
                                )

                                // 🔽 Arrow icon (changes based on expanded state)
                                Icon(
                                    imageVector = if (expanded)
                                        androidx.compose.material.icons.Icons.Default.KeyboardArrowUp
                                    else
                                        androidx.compose.material.icons.Icons.Default.KeyboardArrowDown,
                                    contentDescription = null,
                                    tint = Color.Gray,
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            androidx.compose.material3.DropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false }
                            ) {
                                options.forEach { option ->
                                    androidx.compose.material3.DropdownMenuItem(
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

                    Spacer(modifier = Modifier.height(20.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = "Sum Assured",
                            style = textname1,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        var inputText by remember { mutableStateOf("") }
                        var borderColor by remember { mutableStateOf(ButtonColor) } // default border color

                        Row(
                            modifier = Modifier
                                .border(
                                    1.dp,
                                    Color.Gray,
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
                                                text = "₹ Eg: ₹50,00,000",
                                                fontSize = 14.sp,
                                                color = Color.Gray
                                            )
                                        }
                                        innerTextField()
                                    }
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = "Cover till age",
                            style = textname1,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        var inputText by remember { mutableStateOf("") }
                        var borderColor by remember { mutableStateOf(ButtonColor) } // default border color

                        Row(
                            modifier = Modifier
                                .border(
                                    1.dp,
                                    Color.Gray,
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
                                                text = "Eg: 60 Years",
                                                fontSize = 14.sp,
                                                color = Color.Gray
                                            )
                                        }
                                        innerTextField()
                                    }
                                }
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
fun GreetingPreview15() {
    InsuranceApplicationTheme {
        Greeting14("Android")
    }
}