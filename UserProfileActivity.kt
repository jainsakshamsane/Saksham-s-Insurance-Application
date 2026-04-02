package com.app.insuranceapplication.screens

import android.app.Activity
import android.content.Intent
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.PolicyTypeData
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody

class UserProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting18(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting18(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var userId by remember { mutableStateOf<Int?>(null) }
    var userName by remember { mutableStateOf("") }
    var userEmail by remember { mutableStateOf("") }
    var userPhone by remember { mutableStateOf("") }
    var userDob by remember { mutableStateOf("") }
    var userGender by remember { mutableStateOf("") }
    var userCountry by remember { mutableStateOf("") }
    var userState by remember { mutableStateOf("") }
    var userCity by remember { mutableStateOf("") }
    var userAddress by remember { mutableStateOf("") }
    var userPincode by remember { mutableStateOf("") }
    var profilePicUrl by remember { mutableStateOf<String?>(null) }

    var selectedUri by remember { mutableStateOf<Uri?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var message by remember { mutableStateOf("") }
    var messageColor by remember { mutableStateOf(Color.Red) }

    // Field-specific error messages
    var nameError by remember { mutableStateOf("") }
    var phoneError by remember { mutableStateOf("") }
    var dobError by remember { mutableStateOf("") }
    var genderError by remember { mutableStateOf("") }
    var countryError by remember { mutableStateOf("") }
    var stateError by remember { mutableStateOf("") }
    var cityError by remember { mutableStateOf("") }
    var addressError by remember { mutableStateOf("") }
    var pincodeError by remember { mutableStateOf("") }

    // ---------- File Picker ----------
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedUri = uri
        uri?.let { profilePicUrl = it.toString() }
    }

    // ---------- Date Picker ----------
    val datePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) {}

    val datePickerDialog = android.app.DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            userDob = "%04d-%02d-%02d".format(year, month + 1, dayOfMonth)
        },
        2000, 0, 1
    )

    // ---------- Fetch User Profile ----------
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            try {
                val token = TokenDataStore.getToken(context)
                val response = RetrofitInstance.api.getUserProfile("Bearer $token")
                if (response.isSuccessful) {
                    val user = response.body()?.data?.firstOrNull()
                    if (user != null) {
                        userId = user.id
                        userName = user.name
                        userEmail = user.email
                        userPhone = user.phone
                        userDob = user.date_of_birth
                        userGender = user.gender
                        userCountry = user.country
                        userState = user.state
                        userCity = user.city
                        userAddress = user.address
                        userPincode = user.pincode
                        profilePicUrl = user.profile_pic
                    }
                } else {
                    message = "Failed to load profile."
                }
            } catch (e: Exception) {
                message = "Exception: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    // ---------- UI ----------
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(16.dp)
            .statusBarsPadding()
    ) {
        // Header
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(R.drawable.back_icon),
                contentDescription = null,
                modifier = Modifier
                    .size(28.dp)
                    .clickable { (context as? Activity)?.finish() }
            )
            Spacer(Modifier.width(15.dp))
            Text(
                text = "User Profile",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
        }

        Spacer(Modifier.height(20.dp))

        if (isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .fillMaxWidth()
            ) {
                // Profile Pic
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .clickable { imagePickerLauncher.launch("image/*") }
                ) {
                    if (profilePicUrl != null) {
                        androidx.compose.foundation.Image(
                            painter = rememberAsyncImagePainter(profilePicUrl),
                            contentDescription = null,
                            modifier = Modifier
                                .size(100.dp)
                                .background(Color.LightGray, RoundedCornerShape(50.dp))
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(100.dp)
                                .background(Color.LightGray, RoundedCornerShape(50.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Upload", color = Color.DarkGray)
                        }
                    }
                }

                Spacer(Modifier.height(20.dp))

                // Name
                OutlinedTextField(
                    value = userName,
                    onValueChange = {
                        userName = it
                        nameError = ""
                    },
                    label = { Text("Name") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = nameError.isNotEmpty()
                )
                if (nameError.isNotEmpty()) Text(nameError, color = Color.Red, fontSize = 12.sp)

                Spacer(Modifier.height(10.dp))

                // Email (readonly)
                OutlinedTextField(
                    value = userEmail,
                    onValueChange = {},
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = false
                )

                Spacer(Modifier.height(10.dp))

                // Phone (max 10 digits)
                OutlinedTextField(
                    value = userPhone,
                    onValueChange = {
                        if (it.length <= 10 && it.all { ch -> ch.isDigit() }) {
                            userPhone = it
                            phoneError = ""
                        }
                    },
                    label = { Text("Phone") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isError = phoneError.isNotEmpty()
                )
                if (phoneError.isNotEmpty()) Text(phoneError, color = Color.Red, fontSize = 12.sp)

                Spacer(Modifier.height(10.dp))

                // DOB (opens date picker)
                OutlinedTextField(
                    value = userDob,
                    onValueChange = {},
                    label = { Text("Date of Birth (YYYY-MM-DD)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            datePickerDialog.show()
                            dobError = ""
                        },
                    enabled = false,
                    isError = dobError.isNotEmpty()
                )
                if (dobError.isNotEmpty()) Text(dobError, color = Color.Red, fontSize = 12.sp)

                Spacer(Modifier.height(10.dp))

                // Gender
                OutlinedTextField(
                    value = userGender,
                    onValueChange = {
                        userGender = it
                        genderError = ""
                    },
                    label = { Text("Gender") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = genderError.isNotEmpty()
                )
                if (genderError.isNotEmpty()) Text(genderError, color = Color.Red, fontSize = 12.sp)

                Spacer(Modifier.height(10.dp))

                //Country
                OutlinedTextField(
                    value = userCountry,
                    onValueChange = {
                        userCountry = it
                        countryError = ""
                    },
                    label = { Text("Country") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = countryError.isNotEmpty()
                )
                if (countryError.isNotEmpty()) Text(countryError, color = Color.Red, fontSize = 12.sp)

                Spacer(Modifier.height(10.dp))

                //State
                OutlinedTextField(
                    value = userState,
                    onValueChange = {
                        userState = it
                        stateError = ""
                    },
                    label = { Text("State") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = stateError.isNotEmpty()
                )
                if (stateError.isNotEmpty()) Text(stateError, color = Color.Red, fontSize = 12.sp)

                Spacer(Modifier.height(10.dp))

                //City
                OutlinedTextField(
                    value = userCity,
                    onValueChange = {
                        userCity = it
                        cityError = ""
                    },
                    label = { Text("City") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = cityError.isNotEmpty()
                )
                if (cityError.isNotEmpty()) Text(cityError, color = Color.Red, fontSize = 12.sp)

                Spacer(Modifier.height(10.dp))

                //Address
                OutlinedTextField(
                    value = userAddress,
                    onValueChange = {
                        userAddress = it
                        addressError = ""
                    },
                    label = { Text("Address") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = addressError.isNotEmpty()
                )
                if (addressError.isNotEmpty()) Text(addressError, color = Color.Red, fontSize = 12.sp)

                Spacer(Modifier.height(10.dp))

                //Pincode
                OutlinedTextField(
                    value = userPincode,
                    onValueChange = {
                        if (it.length <= 6 && it.all { ch -> ch.isDigit() }) {
                            userPincode = it
                            pincodeError = ""
                        }
                    },
                    label = { Text("Pincode") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isError = pincodeError.isNotEmpty()
                )
                if (pincodeError.isNotEmpty()) Text(pincodeError, color = Color.Red, fontSize = 12.sp)

                Spacer(Modifier.height(20.dp))

                // Save Button
                Button(
                    onClick = {
                        coroutineScope.launch {
                            // Validation
                            var hasError = false
                            if (userName.isBlank()) {
                                nameError = "Please enter your name"
                                hasError = true
                            }
                            if (userPhone.isBlank()) {
                                phoneError = "Please enter your phone number"
                                hasError = true
                            } else if (userPhone.length < 10) {
                                phoneError = "Phone number must be 10 digits"
                                hasError = true
                            }
                            if (userDob.isBlank()) {
                                dobError = "Please select your date of birth"
                                hasError = true
                            }
                            if (userGender.isBlank()) {
                                genderError = "Please enter your gender"
                                hasError = true
                            }
                            if (userCountry.isBlank()) {
                                countryError = "Please enter your country"
                                hasError = true
                            }
                            if (userState.isBlank()) {
                                stateError = "Please enter your state"
                                hasError = true
                            }
                            if (userCity.isBlank()) {
                                cityError = "Please enter your city"
                                hasError = true
                            }
                            if (userAddress.isBlank()) {
                                addressError = "Please enter your Address"
                                hasError = true
                            }
                            if (userPincode.isBlank()) {
                                pincodeError = "Please enter your pincode"
                                hasError = true
                            }
                            if (hasError) return@launch

                            if (userId == null) {
                                messageColor = Color.Red
                                message = "User ID not found"
                                return@launch
                            }

                            isLoading = true
                            message = ""
                            try {
                                val token = TokenDataStore.getToken(context)
                                val mt = "text/plain".toMediaTypeOrNull()

                                val nameBody = userName.toRequestBody(mt)
                                val phoneBody = userPhone.toRequestBody(mt)
                                val dobBody = userDob.toRequestBody(mt)
                                val genderBody = userGender.toRequestBody(mt)
                                val countryBody = userCountry.toRequestBody(mt)
                                val stateBody = userState.toRequestBody(mt)
                                val cityBody = userCity.toRequestBody(mt)
                                val addressBody = userAddress.toRequestBody(mt)
                                val pincodeBody = userPincode.toRequestBody(mt)

                                val imagePart = selectedUri?.let { uri ->
                                    val file = uriToFile(uri, context)
                                    val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
                                    MultipartBody.Part.createFormData("profile_pic", file.name, requestFile)
                                }

                                val response = RetrofitInstance.api.updateUserProfile(
                                    token = "Bearer $token",
                                    name = nameBody,
                                    phone = phoneBody,
                                    dateOfBirth = dobBody,
                                    gender = genderBody,
                                    country = countryBody,
                                    state = stateBody,
                                    city = cityBody,
                                    address = addressBody,
                                    pincode = pincodeBody,
                                    profile_pic = imagePart
                                )

                                if (response.isSuccessful) {
                                    messageColor = Color(0xFF008000)
                                    message = response.body()?.message ?: "Profile updated successfully"
                                } else {
                                    messageColor = Color.Red
                                    val errorJson = response.errorBody()?.string()
                                    val messageRegex = """"message"\s*:\s*"([^"]+)"""".toRegex()
                                    message = messageRegex.find(errorJson ?: "")?.groupValues?.get(1)
                                        ?: "Something went wrong. Please try again."
                                }
                            } catch (e: Exception) {
                                messageColor = Color.Red
                                message = e.localizedMessage ?: "An unexpected error occurred."
                            } finally {
                                isLoading = false
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = AppMain),
                    enabled = !isLoading
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Spacer(Modifier.width(8.dp))
                        Text("Saving...")
                    } else {
                        Text("Save Changes")
                    }
                }

                if (message.isNotEmpty()) {
                    Spacer(Modifier.height(10.dp))
                    Text(message, color = messageColor)
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview19() {
    InsuranceApplicationTheme {
        Greeting18("Android")
    }
}