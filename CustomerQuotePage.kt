package com.app.insuranceapplication.screens

import android.app.Activity
import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.ContactRequest
import com.app.insuranceapplication.Models.CustomerQuoteRequest
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.*
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.launch
import java.util.*

class CustomerQuotePage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting20(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting20(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var username by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("Select") }
    var email by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val genderOptions = listOf("Select", "Male", "Female", "Other")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        // -------------------- Header --------------------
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
                    ) { (context as? Activity)?.finish() }
            )

            Icon(
                painter = painterResource(R.drawable.phone),
                contentDescription = "Help",
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Enter Details",
            style = Heading,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(start = 5.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Customer Quote", style = Heading)

            Spacer(Modifier.height(16.dp))

            FormCardField(
                placeholder = "Enter Name",
                value = username,
                onValueChange = { username = it }
            )

            Spacer(Modifier.height(12.dp))

            FormCardField(
                placeholder = "Enter Phone Number",
                value = phoneNumber,
                onValueChange = {
                    if (it.length <= 10 && it.all { ch -> ch.isDigit() })
                        phoneNumber = it
                },
                keyboardType = KeyboardType.Phone
            )

            Spacer(Modifier.height(12.dp))

            // 📅 DOB Picker (Calendar Dialog)
            FormCardField(
                placeholder = "Select Date of Birth (YYYY-MM-DD)",
                value = dob,
                onValueChange = {},
                readOnly = true,
                onClick = {
                    val calendar = Calendar.getInstance()
                    val year = calendar.get(Calendar.YEAR)
                    val month = calendar.get(Calendar.MONTH)
                    val day = calendar.get(Calendar.DAY_OF_MONTH)

                    DatePickerDialog(
                        context,
                        { _, selectedYear, selectedMonth, selectedDay ->
                            val formattedDate = String.format(
                                "%04d-%02d-%02d",
                                selectedYear,
                                selectedMonth + 1,
                                selectedDay
                            )
                            dob = formattedDate
                        },
                        year,
                        month,
                        day
                    ).show()
                }
            )

            Spacer(Modifier.height(12.dp))

            // 🚻 Gender Dropdown (Spinner)
            var expanded by remember { mutableStateOf(false) }

            Box(modifier = Modifier.fillMaxWidth()) {
                FormCardField(
                    placeholder = "Select Gender",
                    value = gender,
                    onValueChange = {},
                    readOnly = true,
                    onClick = { expanded = true }
                )

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    genderOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                gender = option
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            FormCardField(
                placeholder = "Enter Email",
                value = email,
                onValueChange = { email = it }
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    if (username.isBlank() || phoneNumber.isBlank() ||
                        dob.isBlank() || gender == "Select" || email.isBlank()
                    ) {
                        Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    coroutineScope.launch {
                        try {
                            isLoading = true
                            val token = TokenDataStore.getToken(context)
                            val request = CustomerQuoteRequest(
                                name = username,
                                email = email,
                                phone = phoneNumber,
                                dob = dob,
                                gender = gender
                            )

                            val response = RetrofitInstance.api.postCustomerQuote(
                                "Bearer $token",
                                request
                            )

                            if (response.isSuccessful && response.body() != null) {
                                val res = response.body()!!
                                Toast.makeText(context, res.message ?: "Success", Toast.LENGTH_LONG).show()

                                // clear inputs
                                username = ""
                                phoneNumber = ""
                                dob = ""
                                gender = "Select"
                                email = ""

                                (context as? Activity)?.finish()
                            } else {
                                Toast.makeText(context, "Failed: ${response.message()}", Toast.LENGTH_LONG).show()
                            }
                        } catch (e: Exception) {
                            Toast.makeText(context, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                        } finally {
                            isLoading = false
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppMain),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(if (isLoading) "Submitting..." else "Submit", color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview21() {
    InsuranceApplicationTheme {
        Greeting20("Android")
    }
}
