package com.app.insuranceapplication.screens.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import coil.compose.AsyncImage
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.RegistrationModel
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.PasswordCreationScreen
import com.app.insuranceapplication.screens.RoundedTextFieldWithIcon
import com.app.insuranceapplication.screens.login.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.Padding10
import com.app.insuranceapplication.screens.ui.theme.Padding15
import com.app.insuranceapplication.screens.ui.theme.Padding16
import com.app.insuranceapplication.screens.ui.theme.Padding20
import com.app.insuranceapplication.screens.ui.theme.Padding34
import com.app.insuranceapplication.screens.ui.theme.forgetpassword
import com.app.insuranceapplication.screens.ui.theme.login
import com.app.insuranceapplication.screens.ui.theme.normalstyle
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SignupActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Make the status bar white and icons dark
        window.statusBarColor = BackgroundColor.toArgb()
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SignupScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SignupScreen(modifier: Modifier = Modifier) {
    var fullName by remember { mutableStateOf("") }
    var emailaddress by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var dateofbirth by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }

    // ✅ Error states
    var isFullNameError by remember { mutableStateOf(false) }
    var isEmailError by remember { mutableStateOf(false) }
    var isPhoneError by remember { mutableStateOf(false) }
    var isDateofbirthError by remember { mutableStateOf(false) }
    var isgenderError by remember { mutableStateOf(false) }

    // ✅ Error messages
    var fullNameErrorText by remember { mutableStateOf("") }
    var emailErrorText by remember { mutableStateOf("") }
    var phoneErrorText by remember { mutableStateOf("") }
    var dateofbirthErrorText by remember { mutableStateOf("") }
    var genderErrorText by remember { mutableStateOf("") }

    val context = LocalContext.current

    // 📅 Date Picker Dialog
    val calendar = java.util.Calendar.getInstance()
    val year = calendar.get(java.util.Calendar.YEAR)
    val month = calendar.get(java.util.Calendar.MONTH)
    val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)

    val datePickerDialog = android.app.DatePickerDialog(
        context,
        { _, selectedYear, selectedMonth, selectedDay ->
            val formattedDate = String.format(
                "%04d-%02d-%02d",
                selectedYear,
                selectedMonth + 1,
                selectedDay
            )
            dateofbirth = formattedDate
            isDateofbirthError = false
            dateofbirthErrorText = ""
        },
        year,
        month,
        day
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .imePadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(Padding10),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = Padding16),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = R.drawable.loginscreen,
                    contentDescription = null,
                    modifier = Modifier
                        .size(200.dp)
                        .clip(RoundedCornerShape(16))
                )

                Text(
                    text = "Get Started",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(top = Padding16)
                )

                Text(
                    text = "Signup to access all insurance services",
                    style = normalstyle,
                    modifier = Modifier.padding(top = Padding15, bottom = Padding20)
                )

                // Input fields with error handling
                RoundedTextFieldWithIcon(
                    value = fullName,
                    onValueChange = {
                        fullName = it
                        isFullNameError = false
                        fullNameErrorText = ""
                    },
                    hint = "Full Name",
                    iconResId = R.drawable.user_grey,
                    isError = isFullNameError,
                    errorMessage = fullNameErrorText
                )

                RoundedTextFieldWithIcon(
                    value = emailaddress,
                    onValueChange = {
                        emailaddress = it
                        isEmailError = false
                        emailErrorText = ""
                    },
                    hint = "Email",
                    iconResId = R.drawable.mailbox,
                    isError = isEmailError,
                    errorMessage = emailErrorText
                )

                RoundedTextFieldMobileIcon(
                    value = phoneNumber,
                    onValueChange = {
                        if (it.length <= 10 && it.all { char -> char.isDigit() }) {
                            phoneNumber = it
                            isPhoneError = false
                            phoneErrorText = ""
                        } else if (it.length > 10) {
                            isPhoneError = true
                            phoneErrorText = "Phone number cannot exceed 10 digits"
                        }
                    },
                    hint = "Mobile",
                    iconResId = R.drawable.phone,
                    isError = isPhoneError,
                    errorMessage = phoneErrorText,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Next
                    )
                )

                RoundedTextFieldIcon(
                    value = dateofbirth,
                    onValueChange = { }, // no typing
                    hint = "Date of Birth",
                    iconResId = R.drawable.calendar_date,
                    isError = isDateofbirthError,
                    errorMessage = dateofbirthErrorText,
                    readOnly = true,
                    onClick = { datePickerDialog.show() } // ✅ always fires now
                )


                DropdownTextField(
                    options = listOf("Male", "Female", "Other"),
                    selectedOption = if (gender.isEmpty()) null else gender,
                    onOptionSelected = { selected ->
                        gender = selected ?: ""
                        isgenderError = false
                        genderErrorText = ""
                    },
                    hint = "Select Gender",
                    iconResId = R.drawable.user_grey,
                    isError = isgenderError,
                    errorMessage = genderErrorText
                )

                // Submit Button with validation
                Box(
                    modifier = Modifier
                        .padding(top = Padding34)
                        .fillMaxWidth()
                        .background(ButtonColor, RoundedCornerShape(20))
                        .clip(RoundedCornerShape(20))
                        .clickable {
                            // Reset errors
                            isFullNameError = false
                            isEmailError = false
                            isPhoneError = false
                            isDateofbirthError = false
                            isgenderError = false

                            fullNameErrorText = ""
                            emailErrorText = ""
                            phoneErrorText = ""
                            dateofbirthErrorText = ""
                            genderErrorText = ""

                            var hasError = false

                            if (fullName.isEmpty()) {
                                isFullNameError = true
                                fullNameErrorText = "Full name cannot be empty"
                                hasError = true
                            }
                            if (emailaddress.isEmpty()) {
                                isEmailError = true
                                emailErrorText = "Email cannot be empty"
                                hasError = true
                            }
                            if (phoneNumber.isEmpty()) {
                                isPhoneError = true
                                phoneErrorText = "Mobile cannot be empty"
                                hasError = true
                            }
                            if (dateofbirth.isEmpty()) {
                                isDateofbirthError = true
                                dateofbirthErrorText = "Date of Birth cannot be empty"
                                hasError = true
                            }
                            if (gender.isEmpty()) {
                                isgenderError = true
                                genderErrorText = "Gender cannot be empty"
                                hasError = true
                            }

                            if (!hasError) {
                                val request = RegistrationModel(
                                    name = fullName,
                                    email = emailaddress,
                                    phone = phoneNumber,
                                    date_of_birth = dateofbirth,
                                    gender = gender
                                )

                                CoroutineScope(Dispatchers.IO).launch {
                                    try {
                                        val response = RetrofitInstance.api.register(request)

                                        withContext(Dispatchers.Main) {
                                            if (response.isSuccessful && response.body()?.status == "success") {
                                                Toast.makeText(context, "Signup Successful!", Toast.LENGTH_SHORT).show()

                                                val accessToken = response.body()?.token?.access ?: ""

                                                val intent = Intent(context, PasswordCreationScreen::class.java)
                                                intent.putExtra("ACCESS_TOKEN", accessToken) // 👈 pass token
                                                context.startActivity(intent)
                                            } else {
                                                val errorMessage = try {
                                                    val errorJson = response.errorBody()?.string()
                                                    val json = org.json.JSONObject(errorJson)
                                                    json.getString("message") ?: "Signup failed"
                                                } catch (e: Exception) {
                                                    "Signup failed"
                                                }
                                                Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
                                            }
                                        }
                                    } catch (e: Exception) {
                                        withContext(Dispatchers.Main) {
                                            Toast.makeText(context, "Error: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                }
                            }
                        }
                ) {
                    Text(
                        text = "Submit",
                        style = login,
                        modifier = Modifier
                            .padding(vertical = Padding15)
                            .align(Alignment.Center)
                    )
                }

                // Log In link
                Text(
                    text = "Already existing customer? Log In now",
                    style = forgetpassword,
                    modifier = Modifier
                        .padding(top = Padding20)
                        .align(Alignment.CenterHorizontally)
                        .clickable {
                            val intent = Intent(context, LoginScreen::class.java)
                            context.startActivity(intent)
                        }
                )
                Spacer(modifier = Modifier.height(40.dp)) // Optional padding for scroll
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoundedTextFieldIcon(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String = "",
    iconResId: Int,
    isError: Boolean = false,
    errorMessage: String = "",
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    readOnly: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Box(modifier = Modifier.fillMaxWidth()) {
            TextField(
                value = value,
                onValueChange = onValueChange,
                placeholder = { Text(hint) },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = iconResId),
                        contentDescription = null
                    )
                },
                readOnly = readOnly,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(6.dp)
                    )
                    .border(
                        width = if (isError) 1.dp else 0.dp,
                        color = if (isError) Color.Red else Color.Transparent,
                        shape = RoundedCornerShape(6.dp)
                    ),
                shape = RoundedCornerShape(6.dp),
                isError = isError,
                keyboardOptions = keyboardOptions,
                keyboardActions = keyboardActions,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    disabledContainerColor = Color.White,
                    errorContainerColor = Color.White,   // ✅ keeps background white on error
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent // ✅ avoid default red underline
                )
            )

            // 👇 Transparent overlay that catches clicks
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clickable(enabled = onClick != null) {
                        onClick?.invoke()
                    }
            )
        }

        if (isError && errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = Color.Red,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp, start = 16.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoundedTextFieldMobileIcon(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String = "",
    iconResId: Int,
    isError: Boolean = false,
    errorMessage: String = "",
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    readOnly: Boolean = false,
    onClick: (() -> Unit)? = null // 👈 new param
) {
    Column(modifier = modifier.fillMaxWidth()) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(hint) },
            leadingIcon = {
                Icon(
                    painter = painterResource(id = iconResId),
                    contentDescription = null
                )
            },
            readOnly = readOnly,
            modifier = modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(6.dp)
                )
                .border(
                    width = if (isError) 1.dp else 0.dp,
                    color = if (isError) Color.Red else Color.Transparent,
                    shape = RoundedCornerShape(6.dp)
                )
                .clickable(enabled = onClick != null) {
                    onClick?.invoke() // 👈 trigger external click handler
                },
            shape = RoundedCornerShape(6.dp),
            isError = isError,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                errorContainerColor = Color.White,   // ✅ keeps background white on error
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Transparent // ✅ avoid default red underline
            )
        )

        if (isError && errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = Color.Red,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp, start = 16.dp)
            )
        }
    }
}

@Composable
fun DropdownTextField(
    options: List<String>,
    selectedOption: String?,
    onOptionSelected: (String?) -> Unit,
    hint: String,
    iconResId: Int,
    isError: Boolean = false,
    errorMessage: String = ""
) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .background(Color.White, RoundedCornerShape(6.dp))
                .border(
                    width = if (isError) 1.dp else 0.dp,
                    color = if (isError) Color.Red else Color.Transparent,
                    shape = RoundedCornerShape(6.dp)
                )
                .clickable { expanded = true }
                .padding(horizontal = 12.dp, vertical = 14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = iconResId),
                        contentDescription = null,
                        tint = Color.Black,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = selectedOption ?: hint,
                        color = if (selectedOption == null) Color.Gray else Color.Black
                    )
                }
                Icon(
                    imageVector = if (expanded) androidx.compose.material.icons.Icons.Default.KeyboardArrowUp
                    else androidx.compose.material.icons.Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    tint = Color.Gray
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(Color.White)
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }

        if (isError && errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = Color.Red,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp, start = 16.dp)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun SignupPreview() {
    InsuranceApplicationTheme {
        SignupScreen()
    }
}
