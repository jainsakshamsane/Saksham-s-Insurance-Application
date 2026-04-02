package com.app.insuranceapplication.screens

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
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
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import coil.compose.AsyncImage
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.MainActivity
import com.app.insuranceapplication.Models.LoginModel
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.login.LoginScreen
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding10
import com.app.insuranceapplication.screens.ui.theme.Padding12
import com.app.insuranceapplication.screens.ui.theme.Padding24
import com.app.insuranceapplication.screens.ui.theme.Padding30
import com.app.insuranceapplication.screens.ui.theme.normalstyle
import kotlinx.coroutines.launch

class ForgotPasswordActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val email = intent.getStringExtra("EMAIL") ?: ""
        // Make the status bar white and icons dark
        window.statusBarColor = BackgroundColor.toArgb()
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting2(
                        name = "Android",
                        email = email,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting2(name: String, email: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current

    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    var newPasswordError by remember { mutableStateOf("") }
    var confirmPasswordError by remember { mutableStateOf("") }

    val scrollState = rememberScrollState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(Padding10)
            .imePadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            AsyncImage(
                model = R.drawable.loginscreen,
                contentDescription = null,
                modifier = Modifier
                    .size(200.dp)
                    .clip(RoundedCornerShape(16))
            )

            Text(
                text = "Forgot Password",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 16.dp)
            )

            Text(
                text = "Reset your password here",
                style = normalstyle,
                modifier = Modifier.padding(top = Padding10, bottom = 16.dp)
            )

            // New Password
            RoundedTextFieldWithIcon(
                value = newPassword,
                onValueChange = {
                    newPassword = it
                    newPasswordError = ""
                },
                hint = "Enter your new password",
                iconResId = R.drawable.lock,
                isError = newPasswordError.isNotEmpty(),
                errorMessage = newPasswordError
            )

            // Confirm Password
            RoundedTextFieldWithIcon(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                    confirmPasswordError = ""
                },
                hint = "Confirm your new password",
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
                            newPasswordError = "New password cannot be empty"
                            hasError = true
                        } else if (newPassword.length < 6) {
                            newPasswordError = "Password must be at least 6 characters"
                            hasError = true
                        }

                        if (confirmPassword.isEmpty()) {
                            confirmPasswordError = "Confirm password cannot be empty"
                            hasError = true
                        } else if (confirmPassword != newPassword) {
                            confirmPasswordError = "Passwords do not match"
                            hasError = true
                        }

                        if (!hasError) {
                            // ✅ Call API
                            scope.launch {
                                try {
                                    val request = LoginModel(
                                        email = email,
                                        password = newPassword)
                                    val response = RetrofitInstance.api.resetpassword(request)

                                    if (response.isSuccessful) {
                                        val body = response.body()
                                        Toast.makeText(context, body?.message ?: "Password reset successful", Toast.LENGTH_SHORT).show()

                                        // Navigate back to login screen
                                        val intent = Intent(context, LoginScreen::class.java)
                                        context.startActivity(intent)
                                    } else {
                                        Toast.makeText(context, "Error: ${response.code()}", Toast.LENGTH_SHORT).show()
                                    }
                                } catch (e: Exception) {
                                    Toast.makeText(context, "Failed: ${e.message}", Toast.LENGTH_SHORT).show()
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
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview3() {
    InsuranceApplicationTheme {
        Greeting2("Android", email = String())
    }
}