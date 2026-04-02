package com.app.insuranceapplication.screens

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.ContactRequest
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.textname
import com.app.insuranceapplication.screens.ui.theme.textname1
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.launch

class ContactActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting19(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting19(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var username by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var preferredTime by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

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
            Text("Contact Us", style = Heading)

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

            // ⏰ Preferred Time Picker (non-editable field)
            // ⏰ Preferred Time Picker (non-editable field)
            FormCardField(
                placeholder = "Preferred Time (HH:mm:ss)",
                value = preferredTime,
                onValueChange = {},
                readOnly = true, // make it non-editable
                onClick = {
                    // open time picker
                    val cal = java.util.Calendar.getInstance()
                    val hour = cal.get(java.util.Calendar.HOUR_OF_DAY)
                    val minute = cal.get(java.util.Calendar.MINUTE)

                    android.app.TimePickerDialog(
                        context,
                        { _, selectedHour, selectedMinute ->
                            // ⏱ Automatically set seconds = "00"
                            val formattedTime = String.format(
                                "%02d:%02d:00",
                                selectedHour,
                                selectedMinute
                            )
                            preferredTime = formattedTime
                        },
                        hour,
                        minute,
                        true
                    ).show()
                }
            )

            Spacer(Modifier.height(12.dp))

            FormCardField(
                placeholder = "Enter Message",
                value = message,
                onValueChange = { message = it }
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    if (username.isBlank() || phoneNumber.isBlank() ||
                        preferredTime.isBlank() || message.isBlank()
                    ) {
                        Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    coroutineScope.launch {
                        try {
                            isLoading = true
                            val token = TokenDataStore.getToken(context)
                            val request = ContactRequest(
                                username = username,
                                phoneNumber = phoneNumber,
                                preferredTime = preferredTime,
                                message = message
                            )

                            val response =
                                RetrofitInstance.api.postContact("Bearer $token", request)

                            if (response.isSuccessful && response.body() != null) {
                                val res = response.body()!!
                                Toast.makeText(context, res.message, Toast.LENGTH_LONG).show()

                                // ✅ Clear fields
                                username = ""
                                phoneNumber = ""
                                preferredTime = ""
                                message = ""

                                (context as? Activity)?.finish()
                            } else {
                                Toast.makeText(
                                    context,
                                    "Failed: ${response.message()}",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        } catch (e: Exception) {
                            Toast.makeText(
                                context,
                                "Error: ${e.localizedMessage}",
                                Toast.LENGTH_LONG
                            ).show()
                        } finally {
                            isLoading = false
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ButtonColor),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(if (isLoading) "Submitting..." else "Submit", color = Color.White)
            }

            Spacer(Modifier.height(12.dp))

            OutlinedButton(
                onClick = {
                    val intent = Intent(context, SeeContactRequestActivity::class.java)
                    context.startActivity(intent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, ButtonColor),
                colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White)
            ) {
                Text("See your Contact Requests", color = ButtonColor, fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun FormCardField(
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit,
    isError: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    readOnly: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    // 🔹 Outer Box handles clicks (covers text, placeholder, and padding)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = if (isError) 2.dp else 1.dp,
                color = if (isError) Color.Red else Color.LightGray,
                shape = RoundedCornerShape(10.dp)
            )
            .background(Color.White, RoundedCornerShape(10.dp))
            .then(
                if (readOnly && onClick != null)
                    Modifier.clickable(
                        indication = null,
                        interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                    ) { onClick() }
                else Modifier
            )
            .padding(4.dp)
    ) {
        // 🔹 Make TextField fully non-focusable when readOnly, so clicks pass through easily
        androidx.compose.material3.TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, style = textname1) },
            textStyle = textname,
            singleLine = singleLine,
            readOnly = readOnly,
            enabled = !readOnly, // disables internal focus handling
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = androidx.compose.material3.TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = AppMain
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview20() {
    InsuranceApplicationTheme {
        Greeting19("Android")
    }
}