package com.app.insuranceapplication.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Textone
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.PolicyApplicationRequest
import com.app.insuranceapplication.Models.PolicyTypeData
import com.app.insuranceapplication.screens.ui.theme.Textthree
import com.app.insuranceapplication.screens.ui.theme.Texttwo
import com.app.insuranceapplication.screens.ui.theme.textname
import com.app.insuranceapplication.screens.ui.theme.textname1
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.launch

class EnterDetailsManuallyActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                EnterDetailsManuallyScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnterDetailsManuallyScreen() {
    var policyNickname by remember { mutableStateOf("") }
    var registrationNumber by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("") }
    var insurer by remember { mutableStateOf("") }
    var registrationyear by remember { mutableStateOf("") }
    var vehiclebrand by remember { mutableStateOf("") }
    var vehiclemodel by remember { mutableStateOf("") }
    var fueltype by remember { mutableStateOf("") }
    var variant by remember { mutableStateOf("") }

    var selectedProductTypeName by remember { mutableStateOf("Select plan type") }
    var selectedProductTypeId by remember { mutableStateOf<Int?>(null) }
    var policyTypeList by remember { mutableStateOf<List<PolicyTypeData>>(emptyList()) }
    var expanded by remember { mutableStateOf(false) }

    var selectedFileName by remember { mutableStateOf("Upload Document") }
    var selectedFileError by remember { mutableStateOf(false) }

    var productTypeError by remember { mutableStateOf<String?>(null) }

    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    var message by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var policyApplicationId by remember { mutableStateOf<Int?>(null) }

    // Field error map
    var errorMap by remember {
        mutableStateOf(
            mutableMapOf<String, Boolean>(
                "vehicle_number" to false,
                "registration_year" to false,
                "expiry_date" to false,
                "vehicle_model" to false,
                "vehicle_brand" to false,
                "fuel_type" to false,
                "variant" to false,
                "policy_nickname" to false,
                "insurer_name" to false
            )
        )
    }

    // File picker
    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val fileName = uri.lastPathSegment?.substringAfterLast("/") ?: "Selected Document"
            selectedFileName = fileName
            selectedFileError = false
        }
    }

    LaunchedEffect(Unit) {
        coroutineScope.launch {
            try {
                val token = TokenDataStore.getToken(context)
                val response = RetrofitInstance.api.getPolicyApplications("Bearer $token")
                if (response.isSuccessful) {
                    val dataList = response.body()?.data
                    if (!dataList.isNullOrEmpty()) {
                        policyApplicationId = dataList.first().id
                        println("✅ policy_application_id = $policyApplicationId")
                    } else {
                        message = "No policy applications found"
                    }
                } else {
                    message = "Failed to fetch policy application list"
                }
            } catch (e: Exception) {
                message = "Error fetching application ID: ${e.localizedMessage}"
            }
        }
    }

    LaunchedEffect(Unit) {
        coroutineScope.launch {
            try {
                val token = TokenDataStore.getToken(context)
                val response = RetrofitInstance.api.getPolicyTypes("Bearer $token")
                if (response.isSuccessful) {
                    response.body()?.let {
                        policyTypeList = it.data
                    }
                } else {
                    message = "Failed to fetch policy types"
                }
            } catch (e: Exception) {
                message = "Error: ${e.localizedMessage}"
            }
        }
    }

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

        // -------------------- Scrollable Form --------------------
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())  // ✅ makes all below scrollable
        ) {
            // ---- Policy Document Card ----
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
                    Text(
                        text = "Policy Document",
                        style = Textthree,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Text(
                        text = "Store your policy document here to keep it handy",
                        style = textname1,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                width = 1.dp,
                                color = if (selectedFileError) Color.Red else Color.Gray,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(16.dp),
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
                            text = if (selectedFileName == "Upload Document") "Upload Policy Document" else selectedFileName,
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
                        if (selectedFileError) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                "Please upload a document",
                                color = Color.Red,
                                style = textname,
                                modifier = Modifier.background(Color.Transparent) // ✅ Transparent
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ---- Input Fields ----
            FormCardField(placeholder = "Enter Vehicle Number", value = registrationNumber, isError = errorMap["vehicle_number"] == true, onValueChange = { registrationNumber = it })
            Spacer(modifier = Modifier.height(12.dp))
            FormCardField(
                placeholder = "Enter Registration Year",
                value = registrationyear,
                isError = errorMap["registration_year"] == true,
                onValueChange = { input ->
                    // Allow only digits and max 4 chars
                    if (input.length <= 4 && input.all { it.isDigit() }) {
                        registrationyear = input
                    }
                },
                keyboardType = KeyboardType.Number // 👈 we'll add this param to FormCardField below
            )
            Spacer(modifier = Modifier.height(12.dp))
            ExpiryDatePickerField(
                expiryDate = expiryDate,
                onDateSelected = { expiryDate = it },
                isError = errorMap["expiry_date"] == true
            )
            Spacer(modifier = Modifier.height(12.dp))
            FormCardField(placeholder = "Enter Vehicle Model", value = vehiclemodel, isError = errorMap["vehicle_model"] == true, onValueChange = { vehiclemodel = it })
            Spacer(modifier = Modifier.height(12.dp))
            FormCardField(placeholder = "Enter Vehicle Brand", value = vehiclebrand, isError = errorMap["vehicle_brand"] == true, onValueChange = { vehiclebrand = it })
            Spacer(modifier = Modifier.height(12.dp))
            FormCardField(placeholder = "Enter Fuel Type", value = fueltype, isError = errorMap["fuel_type"] == true, onValueChange = { fueltype = it })
            Spacer(modifier = Modifier.height(12.dp))
            FormCardField(placeholder = "Enter Variant", value = variant, isError = errorMap["variant"] == true, onValueChange = { variant = it })
            Spacer(modifier = Modifier.height(12.dp))
            FormCardField(placeholder = "Enter Policy Nickname", value = policyNickname, isError = errorMap["policy_nickname"] == true, onValueChange = { policyNickname = it })
            Spacer(modifier = Modifier.height(12.dp))
            FormCardField(placeholder = "Enter Insurer Name", value = insurer, isError = errorMap["insurer_name"] == true, onValueChange = { insurer = it })

            Spacer(modifier = Modifier.height(12.dp))
            // Product Type Dropdown
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .border(
                        1.dp,
                        if (productTypeError != null) Color.Red else Color.Gray,
                        RoundedCornerShape(8.dp)
                    )
                    .clickable { expanded = true }
                    .padding(12.dp)
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(selectedProductTypeName, color = Color.Black)
                    Icon(
                        imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = null
                    )
                }

                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    policyTypeList.forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type.name) },
                            onClick = {
                                selectedProductTypeName = type.name
                                selectedProductTypeId = type.id
                                productTypeError = null
                                expanded = false
                            }
                        )
                    }
                }
            }

            if (productTypeError != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Please select a plan type",
                    color = Color.Red,
                    style = textname,
                    modifier = Modifier.background(Color.Transparent) // ✅ Transparent
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ---------- Submit Button ----------
            Button(
                onClick = {
                    if (selectedProductTypeId == null) {
                        productTypeError = "Please select a plan type"
                    } else {
                        productTypeError = null
                    }

                    val tempErrors = mutableMapOf<String, Boolean>()

                    val requiredFields = mapOf(
                        "vehicle_number" to registrationNumber,
                        "registration_year" to registrationyear,
                        "expiry_date" to expiryDate,
                        "vehicle_brand" to vehiclebrand,
                        "vehicle_model" to vehiclemodel,
                        "fuel_type" to fueltype,
                        "variant" to variant,
                        "policy_nickname" to policyNickname,
                        "registration_number" to registrationNumber,
                        "insurer_name" to insurer
                    )

                    requiredFields.forEach { (key, value) ->
                        tempErrors[key] = value.isBlank()
                    }

                    selectedFileError = selectedFileName == "Upload Document"
                    errorMap = tempErrors

                    if (!tempErrors.values.contains(true) && !selectedFileError && selectedProductTypeId != null) {
                        coroutineScope.launch {
                            try {
                                isLoading = true
                                val token = TokenDataStore.getToken(context)
                                val request = PolicyApplicationRequest(
                                    vehicle_number = registrationNumber,
                                    registration_year = registrationyear,
                                    expiry_date = expiryDate,
                                    vehicle_brand = vehiclebrand,
                                    fuel_type = fueltype,
                                    variant = variant,
                                    policy_nickname = policyNickname,
                                    registration_number = registrationNumber,
                                    insurer_name = insurer,
                                    plan_type_id = selectedProductTypeId ?: 1,  // ✅ use this name
                                    policy_application = policyApplicationId!!,
                                    plan_type = selectedProductTypeName,
                                    document_type = "RC Copy",
                                    policy_document = selectedFileName
                                )

                                val response = RetrofitInstance.api.postPolicyApplicationDetail(
                                    "Bearer $token", request
                                )

                                if (response.isSuccessful) {
                                    Toast.makeText(context, "✅ ${response.body()?.message}", Toast.LENGTH_LONG).show()

                                    // ✅ Clear all fields
                                    policyNickname = ""
                                    registrationNumber = ""
                                    expiryDate = ""
                                    insurer = ""
                                    registrationyear = ""
                                    vehiclebrand = ""
                                    vehiclemodel = ""
                                    fueltype = ""
                                    variant = ""
                                    selectedProductTypeName = "Select plan type"
                                    selectedProductTypeId = null
                                    selectedFileName = "Upload Document"
                                    selectedFileError = false
                                    errorMap = errorMap.mapValues { false }.toMutableMap()
                                    productTypeError = null

                                    // ✅ Finish activity
                                    (context as? Activity)?.finish()
                                } else {
                                    Toast.makeText(context, "❌ Failed: ${response.message()}", Toast.LENGTH_LONG).show()
                                }
                            } catch (e: Exception) {
                                Toast.makeText(context, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                            } finally {
                                isLoading = false
                            }
                        }
                    } else {
                        Toast.makeText(context, "Please fill all required fields", Toast.LENGTH_SHORT).show()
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

            if (message.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(message, color = Color.Red)
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormCardField(placeholder: String, value: String, isError: Boolean, onValueChange: (String) -> Unit,  keyboardType: KeyboardType = KeyboardType.Text) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(text = placeholder, color = Color.Gray) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .border(
                    width = 1.dp,
                    color = if (isError) Color.Red else Color.Transparent,
                    shape = RoundedCornerShape(8.dp)
                ),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = TextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                disabledTextColor = Color.Gray,
                errorTextColor = Color.Red,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                errorContainerColor = Color.White,
                cursorColor = Color.Black,
                errorCursorColor = Color.Red,
                selectionColors = TextSelectionColors(
                    handleColor = Color.Black,
                    backgroundColor = Color.Gray.copy(alpha = 0.4f)
                ),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Transparent,
                focusedLeadingIconColor = Color.Gray,
                unfocusedLeadingIconColor = Color.Gray,
                disabledLeadingIconColor = Color.Gray,
                errorLeadingIconColor = Color.Gray,
                focusedTrailingIconColor = Color.Gray,
                unfocusedTrailingIconColor = Color.Gray,
                disabledTrailingIconColor = Color.Gray,
                errorTrailingIconColor = Color.Gray,
                focusedLabelColor = Color.Gray,
                unfocusedLabelColor = Color.Gray,
                disabledLabelColor = Color.Gray,
                errorLabelColor = Color.Gray,
                focusedPlaceholderColor = Color.Gray,
                unfocusedPlaceholderColor = Color.Gray,
                disabledPlaceholderColor = Color.Gray,
                errorPlaceholderColor = Color.Gray,
                focusedSupportingTextColor = Color.Gray,
                unfocusedSupportingTextColor = Color.Gray,
                disabledSupportingTextColor = Color.Gray,
                errorSupportingTextColor = Color.Gray,
                focusedPrefixColor = Color.Gray,
                unfocusedPrefixColor = Color.Gray,
                disabledPrefixColor = Color.Gray,
                errorPrefixColor = Color.Gray,
                focusedSuffixColor = Color.Gray,
                unfocusedSuffixColor = Color.Gray,
                disabledSuffixColor = Color.Gray,
                errorSuffixColor = Color.Gray
            )
        )
        if (isError) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                "This field is required",
                color = Color.Red,
                style = textname,
                modifier = Modifier.background(Color.Transparent) // ✅ Transparent background
            )
        }
    }
}

@Composable
fun ExpiryDatePickerField(expiryDate: String, onDateSelected: (String) -> Unit, isError: Boolean) {
    val context = LocalContext.current
    val calendar = java.util.Calendar.getInstance()
    val year = calendar.get(java.util.Calendar.YEAR)
    val month = calendar.get(java.util.Calendar.MONTH)
    val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)

    val datePicker = android.app.DatePickerDialog(
        context,
        { _, selectedYear, selectedMonth, selectedDay ->
            val formattedDate = "%04d-%02d-%02d".format(selectedYear, selectedMonth + 1, selectedDay)
            onDateSelected(formattedDate)
        },
        year,
        month,
        day
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(8.dp))
            .border(
                width = 1.dp,
                color = if (isError) Color.Red else Color.Gray,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable { datePicker.show() }
            .padding(16.dp)
    ) {
        Text(
            text = if (expiryDate.isEmpty()) "Select Expiry Date" else expiryDate,
            color = if (expiryDate.isEmpty()) Color.Gray else Color.Black
        )
    }

    if (isError) {
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "This field is required",
            color = Color.Red,
            style = textname,
            modifier = Modifier.background(Color.Transparent)
        )
    }
}



@Preview(showBackground = true)
@Composable
fun EnterDetailsManuallyPreview() {
    InsuranceApplicationTheme {
        EnterDetailsManuallyScreen()
    }
}
