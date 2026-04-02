package com.app.insuranceapplication.screens.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import coil.compose.AsyncImage
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import com.app.insuranceapplication.R
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.EmailCheckModel
import com.app.insuranceapplication.Models.LoginModel
import com.app.insuranceapplication.screens.ForgotPasswordActivity
import com.app.insuranceapplication.screens.PasswordCreationScreen
import com.app.insuranceapplication.screens.RoundedTextFieldWithIcon
import com.app.insuranceapplication.screens.home.HomeActivity
import com.app.insuranceapplication.screens.login.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.FontSize12
import com.app.insuranceapplication.screens.ui.theme.FontSize14
import com.app.insuranceapplication.screens.ui.theme.Padding10
import com.app.insuranceapplication.screens.ui.theme.Padding100
import com.app.insuranceapplication.screens.ui.theme.Padding12
import com.app.insuranceapplication.screens.ui.theme.Padding15
import com.app.insuranceapplication.screens.ui.theme.Padding16
import com.app.insuranceapplication.screens.ui.theme.Padding20
import com.app.insuranceapplication.screens.ui.theme.Padding24
import com.app.insuranceapplication.screens.ui.theme.Padding34
import com.app.insuranceapplication.screens.ui.theme.Padding4
import com.app.insuranceapplication.screens.ui.theme.Padding40
import com.app.insuranceapplication.screens.ui.theme.Padding5
import com.app.insuranceapplication.screens.ui.theme.Padding6
import com.app.insuranceapplication.screens.ui.theme.forgetpassword
import com.app.insuranceapplication.screens.ui.theme.login
import com.app.insuranceapplication.screens.ui.theme.normalstyle
import com.app.insuranceapplication.screens.ui.theme.white
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject

class LoginScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Make the status bar white and icons dark
        window.statusBarColor = BackgroundColor.toArgb()
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {

    var isEmailError by remember { mutableStateOf(false) }
    var isPasswordError by remember { mutableStateOf(false) }
    var emailErrorText by remember { mutableStateOf("") }
    var passwordErrorText by remember { mutableStateOf("") }

    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .imePadding() // Adjusts for keyboard
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(Padding10),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState()) // Scrollable when needed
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
                    text = "Welcome",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(top = Padding16)
                )

                Text(
                    text = "Login to your insurance portal securely",
                    style = normalstyle,
                    modifier = Modifier.padding(top = Padding15, bottom = Padding20)
                )

                RoundedTextFieldWithIcon(
                    value = email,
                    onValueChange = {
                        email = it
                        isEmailError = false
                        emailErrorText = ""
                    },
                    hint = "Enter your Email",
                    iconResId = R.drawable.user_grey,
                    isError = isEmailError,
                    errorMessage = emailErrorText
                )

                RoundedTextFieldWithIcon(
                    value = password,
                    onValueChange = {
                        password = it
                        isPasswordError = false
                        passwordErrorText = ""
                    },
                    hint = "Enter your password",
                    iconResId = R.drawable.lock,
                    isError = isPasswordError,
                    errorMessage = passwordErrorText
                )

                Text(
                    text = "Forget your password?",
                    style = forgetpassword,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = Padding15)
                        .clickable {
                            // First check if email is empty
                            if (email.isEmpty()) {
                                isEmailError = true
                                emailErrorText = "Please enter your email first"
                                return@clickable
                            }

                            // ✅ If email is not empty, call the Forgot Password API
                            CoroutineScope(Dispatchers.IO).launch {
                                try {
                                    val request = EmailCheckModel(
                                        email = email
                                    ) // your API payload
                                    val response = RetrofitInstance.api.checkemail(request)

                                    withContext(Dispatchers.Main) {
                                        if (response.isSuccessful && response.body()?.status == "success") {
                                            Toast.makeText(
                                                context,
                                                response.body()?.message ?: "Reset instructions sent!",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                            // Optionally navigate to OTP/Password Creation screen
                                            val intent = Intent(context, ForgotPasswordActivity::class.java)
                                            intent.putExtra("EMAIL", email)
                                            context.startActivity(intent)
                                        } else {
                                            val errorMessage = try {
                                                val errorJson = response.errorBody()?.string()
                                                val json = JSONObject(errorJson ?: "{}")
                                                json.optString("message", "Failed to send reset instructions")
                                            } catch (e: Exception) {
                                                "Failed to send reset instructions"
                                            }
                                            Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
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
                        }
                )

                // Login Button
                Box(
                    modifier = Modifier
                        .padding(top = Padding34)
                        .fillMaxWidth()
                        .background(ButtonColor, RoundedCornerShape(20))
                        .clip(RoundedCornerShape(20))
                        .clickable {
                            isEmailError = false
                            isPasswordError = false
                            emailErrorText = ""
                            passwordErrorText = ""

                            val isEnrollmentEmpty = email.isEmpty()
                            val isPasswordEmpty = password.isEmpty()

                            if (isEnrollmentEmpty || isPasswordEmpty) {
                                if (isEnrollmentEmpty) {
                                    isEmailError = true
                                    emailErrorText = "Email cannot be empty"
                                }
                                if (isPasswordEmpty) {
                                    isPasswordError = true
                                    passwordErrorText = "Password cannot be empty"
                                }
                                return@clickable
                            }

                            // 🔥 API Call inside coroutine
                            CoroutineScope(Dispatchers.IO).launch {
                                try {
                                    val request = LoginModel(
                                        email = email,
                                        password = password
                                    )
                                    val response = RetrofitInstance.api.login(request)

                                    withContext(Dispatchers.Main) {
                                        if (response.isSuccessful && response.body()?.status == "success") {
                                            val accessToken = response.body()?.token?.access ?: ""
                                            val refreshToken = response.body()?.token?.refresh ?: ""

                                            TokenDataStore.saveAccessToken(context, accessToken)
                                            TokenDataStore.saveRefreshToken(context, refreshToken)

                                            Toast.makeText(context, "Login Successful!", Toast.LENGTH_SHORT).show()
                                            val intent = Intent(context, HomeActivity::class.java)
                                            context.startActivity(intent)
                                        } else {
                                            val errorMessage = try {
                                                val errorJson = response.errorBody()?.string()
                                                val json = JSONObject(errorJson ?: "{}")
                                                json.optString("message", "Invalid credentials")
                                            } catch (e: Exception) {
                                                "Invalid credentials"
                                            }

                                            Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()

                                            if (errorMessage.contains("user", ignoreCase = true)) {
                                                isEmailError = true
                                                emailErrorText = errorMessage
                                            } else {
                                                isPasswordError = true
                                                passwordErrorText = errorMessage
                                            }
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
                        }
                ) {
                    Text(
                        text = "Log In",
                        style = login,
                        modifier = Modifier
                            .padding(vertical = Padding15)
                            .align(Alignment.Center)
                    )
                }

                // ⬇️ Sign Up text below Login button
                Text(
                    text = "New Customer? Sign up now",
                    style = forgetpassword,
                    modifier = Modifier
                        .padding(top = Padding20) // spacing between login button and sign up
                        .align(Alignment.CenterHorizontally) // center align
                        .clickable {
                            val intent = Intent(context, SignupActivity::class.java)
                            context.startActivity(intent)
                        }
                )
                Spacer(modifier = Modifier.height(40.dp)) // Optional padding for scroll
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