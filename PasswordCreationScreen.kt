package com.app.insuranceapplication.screens

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import coil.compose.AsyncImage
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.MainActivity
import com.app.insuranceapplication.Models.LoginModel
import com.app.insuranceapplication.Models.PasswordModel
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding10
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.home.HomeActivity
import com.app.insuranceapplication.screens.login.LoginScreen
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.Padding12
import com.app.insuranceapplication.screens.ui.theme.Padding24
import com.app.insuranceapplication.screens.ui.theme.Padding30
import com.app.insuranceapplication.screens.ui.theme.normalstyle
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject

class PasswordCreationScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Make the status bar white and icons dark
        window.statusBarColor = BackgroundColor.toArgb()
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        val accessToken = intent.getStringExtra("ACCESS_TOKEN") ?: ""
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        accessToken = accessToken,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting( accessToken: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current

    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var newPasswordError by remember { mutableStateOf("") }
    var confirmPasswordError by remember { mutableStateOf("") }

    val scrollState = rememberScrollState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(Padding10)
            .imePadding(), // Adjust padding for keyboard
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp)) // Add top space for better layout

            AsyncImage(
                model = R.drawable.loginscreen,
                contentDescription = null,
                modifier = Modifier
                    .size(200.dp)
                    .clip(RoundedCornerShape(16))
            )

            Text(
                text = "Password Creation",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 16.dp)
            )

            Text(
                text = "Create your password for secure login.",
                style = normalstyle,
                modifier = Modifier.padding(top = Padding10, bottom = 16.dp)
            )

            RoundedTextFieldWithIcon(
                value = newPassword,
                onValueChange = {
                    newPassword = it
                    newPasswordError = ""
                },
                hint = "Enter your password",
                iconResId = R.drawable.lock,
                isError = newPasswordError.isNotEmpty(),
                errorMessage = newPasswordError
            )

            RoundedTextFieldWithIcon(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                    confirmPasswordError = ""
                },
                hint = "Confirm your password",
                iconResId = R.drawable.lock,
                isError = confirmPasswordError.isNotEmpty(),
                errorMessage = confirmPasswordError
            )

            Box(
                modifier = Modifier
                    .padding(top = Padding24, bottom = Padding30)
                    .fillMaxWidth()
                    .background(ButtonColor, RoundedCornerShape(20))
                    .clip(RoundedCornerShape(20))
                    .clickable {
                        var hasError = false

                        if (newPassword.isEmpty()) {
                            newPasswordError = "password cannot be empty"
                            hasError = true
                        } else {
                            newPasswordError = ""
                        }

                        if (confirmPassword.isEmpty()) {
                            confirmPasswordError = "confirm password cannot be empty"
                            hasError = true
                        } else {
                            confirmPasswordError = ""
                        }

                        if (hasError) return@clickable

                        if (newPassword != confirmPassword) {
                            confirmPasswordError = "Passwords do not match"
                            return@clickable
                        }
                        // 🔥 API Call inside coroutine with Bearer token
                        CoroutineScope(Dispatchers.IO).launch {
                            try {
                                val request = PasswordModel(
                                    password = newPassword,
                                    password2 = confirmPassword
                                )

                                val response = RetrofitInstance.api.createpassword(
                                    token = "Bearer $accessToken",
                                    passwordModel = request
                                )

                                withContext(Dispatchers.Main) {
                                    if (response.isSuccessful &&
                                        response.body()?.status == "success"
                                    ) {
                                        Toast.makeText(
                                            context,
                                            response.body()?.message
                                                ?: "Password Set Successfully",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        val intent =
                                            Intent(context, LoginScreen::class.java)
                                        context.startActivity(intent)
                                    } else {
                                        val errorMessage = try {
                                            val errorJson =
                                                response.errorBody()?.string()
                                            val json = JSONObject(errorJson ?: "{}")
                                            json.optString("message", "Failed to set password")
                                        } catch (e: Exception) {
                                            "Failed to set password"
                                        }
                                        Toast.makeText(
                                            context,
                                            errorMessage,
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                }
                            } catch (e: Exception) {
                                withContext(Dispatchers.Main) {
                                    Toast.makeText(
                                        context,
                                        "Error: ${e.localizedMessage}",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Submit",
                    color = Color.White,
                    modifier = Modifier.padding(Padding12)
                        .clickable {
                            val intent = Intent(context, MainActivity::class.java)
                            context.startActivity(intent)
                        }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    InsuranceApplicationTheme {
        Greeting("Android")
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoundedTextFieldWithIcon(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String = "",
    iconResId: Int,
    isError: Boolean = false,
    errorMessage: String = ""
) {
    Column(modifier = Modifier.fillMaxWidth()) {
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
            isError = false, // disable built-in error styling
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent
            ),
            shape = RoundedCornerShape(6.dp),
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
