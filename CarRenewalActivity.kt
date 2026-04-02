package com.app.insuranceapplication.screens

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.Insurer
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding10
import com.app.insuranceapplication.screens.ui.theme.Padding18
import com.app.insuranceapplication.screens.ui.theme.Padding20
import com.app.insuranceapplication.screens.ui.theme.Padding22
import com.app.insuranceapplication.screens.ui.theme.Padding25
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.text.SimpleDateFormat
import java.util.*

class CarRenewalActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting26(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting26(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var nominee by remember { mutableStateOf("") }
    var nomineeRelation by remember { mutableStateOf("") }
    var occupation by remember { mutableStateOf("") }
    var salary by remember { mutableStateOf("") }
    var members by remember { mutableStateOf("") }
    var selectedInsurerId by remember { mutableStateOf(0) }

    var membersAgesList by remember { mutableStateOf(listOf<String>()) }
    var relationsList by remember { mutableStateOf(listOf<String>()) }

    var vehicleNumber by remember { mutableStateOf("") }
    var registrationYear by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("") }
    var vehicleBrand by remember { mutableStateOf("") }
    var fuelType by remember { mutableStateOf("") }
    var variant by remember { mutableStateOf("") }
    var policyNickname by remember { mutableStateOf("") }
    var registrationNumber by remember { mutableStateOf("") }
    var insurerIdText by remember { mutableStateOf("") }
    var documentType by remember { mutableStateOf("") }

    val planTypeId = 1
    val policyApplicationId = 1
    var isLoading by remember { mutableStateOf(false) }

    // State for URI and file name
    var policyDocumentUri by remember { mutableStateOf<Uri?>(null) }
    var policyDocumentFilename by remember { mutableStateOf("") }

    // File picker
    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri == null) {
            Toast.makeText(context, "No file selected", Toast.LENGTH_SHORT).show()
        } else {
            val filename = getFileNameFromUri(context as Activity, uri)
            policyDocumentUri = uri
            policyDocumentFilename = filename ?: uri.lastPathSegment ?: ""
            Toast.makeText(context, "Selected: $policyDocumentFilename", Toast.LENGTH_SHORT).show()
        }
    }

    var shouldOpenFilePicker by remember { mutableStateOf(false) }

    LaunchedEffect(shouldOpenFilePicker) {
        if (shouldOpenFilePicker) {
            filePickerLauncher.launch("*/*")
            shouldOpenFilePicker = false
        }
    }

    fun updateDynamicListsForMembers(countStr: String) {
        val count = countStr.toIntOrNull() ?: 0
        membersAgesList = List(count) { membersAgesList.getOrNull(it) ?: "" }
        relationsList = List(count) { relationsList.getOrNull(it) ?: "" }
    }

    val calendar = Calendar.getInstance()
    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    val datePickerDialog = remember {
        DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                val cal = Calendar.getInstance()
                cal.set(year, month, dayOfMonth)
                expiryDate = dateFormat.format(cal.time)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
    }

    // Scrollable layout using LazyColumn
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(16.dp),
        contentPadding = PaddingValues(bottom = 80.dp)
    ) {

        // Header Row
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp) // standard toolbar height
                    .background(Color.White)
                    .padding(horizontal = 15.dp),
                contentAlignment = Alignment.Center
            ) {
                // Back Icon (Left)
                Icon(
                    painter = painterResource(R.drawable.leftarrow),
                    contentDescription = null,
                    modifier = Modifier
                        .align(Alignment.CenterStart) // left
                        .size(Padding25)
                        .clickable {
                            val activity = context as? Activity
                            activity?.finish()
                        }
                )

                // Title (Centered both ways)
                Text(
                    text = "Car Renewal Details",
                    color = Color.Black,
                    fontFamily = FontFamily(Font(R.font.roboto_bold)),
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier.align(Alignment.Center) // true center
                )

                // Right Icon
                Icon(
                    painter = painterResource(R.drawable.info_ins), // change icon if needed
                    contentDescription = "Edit",
                    modifier = Modifier
                        .align(Alignment.CenterEnd) // right
                        .size(24.dp)
                        .clickable {
                            // handle click
                        }
                )
            }
        }

        item{
            Spacer(Modifier.height(Padding18))
        }

        // Fields
        item { Field("Nominee", nominee, { nominee = it }) }
        item { Field("Nominee Relation", nomineeRelation, { nomineeRelation = it }) }
        item { Field("Occupation", occupation, { occupation = it }) }
        item { Field("Salary", salary, { salary = it.filter(Char::isDigit) }, keyboardType = KeyboardType.Number) }
        item {
            Field("Members (count)", members, {
                val digitsOnly = it.filter(Char::isDigit)
                members = digitsOnly
                updateDynamicListsForMembers(digitsOnly)
            }, keyboardType = KeyboardType.Number)
        }

        if (membersAgesList.isNotEmpty()) {
            item { Text("Members Ages", color = Color.Gray, fontSize = 14.sp) }
            items(membersAgesList.size) { index ->
                OutlinedTextField(
                    value = membersAgesList[index],
                    onValueChange = { newValue ->
                        membersAgesList = membersAgesList.toMutableList().also { it[index] = newValue.filter(Char::isDigit) }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                    label = { Text("Age ${index + 1}") }
                )
                Spacer(Modifier.height(10.dp))
            }
        }

        if (relationsList.isNotEmpty()) {
            item { Text("Relations", color = Color.Gray, fontSize = 14.sp) }
            items(relationsList.size) { index ->
                OutlinedTextField(
                    value = relationsList[index],
                    onValueChange = { newValue ->
                        relationsList = relationsList.toMutableList().also { it[index] = newValue }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("Relation ${index + 1}") }
                )
                Spacer(Modifier.height(10.dp))
            }
        }

        item { Field("Vehicle Number", vehicleNumber, { vehicleNumber = it }) }
        item {
            Field("Registration Year", registrationYear, { registrationYear = it.filter(Char::isDigit) },
                keyboardType = KeyboardType.Number
            )
        }
        item {
            Column(Modifier.fillMaxWidth()) {
                Text("Expiry Date (YYYY-MM-DD)", color = Color.Gray, fontSize = 14.sp)
                OutlinedTextField(
                    value = expiryDate,
                    onValueChange = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            // Open DatePickerDialog directly on single click
                            val calendar = Calendar.getInstance()
                            val datePicker = DatePickerDialog(
                                context,
                                { _, year, month, dayOfMonth ->
                                    val cal = Calendar.getInstance()
                                    cal.set(year, month, dayOfMonth)
                                    expiryDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(cal.time)
                                },
                                calendar.get(Calendar.YEAR),
                                calendar.get(Calendar.MONTH),
                                calendar.get(Calendar.DAY_OF_MONTH)
                            )
                            datePicker.show()
                        },
                    singleLine = true,
                    readOnly = true,
                    label = { Text(if (expiryDate.isBlank()) "Tap to pick date" else "Expiry Date") }
                )
                Spacer(Modifier.height(10.dp))
            }
        }

        item { Field("Vehicle Brand", vehicleBrand, { vehicleBrand = it }) }
        item { Field("Fuel Type", fuelType, { fuelType = it }) }
        item { Field("Variant", variant, { variant = it }) }
        item { Field("Policy Nickname", policyNickname, { policyNickname = it }) }
        item { Field("Registration Number", registrationNumber, { registrationNumber = it }) }
        item {
            InsurerDropdown(context = context) { id ->
                selectedInsurerId = id
            }
        }
        item { Field("Document Type", documentType, { documentType = it }) }

        // File picker
        item {
            Column {
                Text("Policy Document", color = Color.Gray, fontSize = 14.sp)
                OutlinedTextField(
                    value = policyDocumentFilename,
                    onValueChange = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            // Launch file picker directly on single click
                            filePickerLauncher.launch("*/*")
                        },
                    singleLine = true,
                    readOnly = true,
                    label = { Text(if (policyDocumentFilename.isBlank()) "Tap to choose file" else "Selected file") }
                )
                Spacer(Modifier.height(16.dp))
            }
        }

        // Submit button
        item {
            Button(
                onClick = {
                    val insurerId = selectedInsurerId
                    val agesCsv = membersAgesList.joinToString(",")
                    val relationsCsv = relationsList.joinToString(",")

                    if (insurerId == 0) {
                        Toast.makeText(context, "Please select an insurer", Toast.LENGTH_SHORT).show()
                        isLoading = false
                        return@Button
                    }

                    isLoading = true
                    coroutineScope.launch(Dispatchers.IO) {
                        try {
                            val token = TokenDataStore.getToken(context)
                            val bearer = "Bearer $token"

                            // Prepare multipart parts
                            val nomineePart = nominee.toRequestBody("text/plain".toMediaTypeOrNull())
                            val nomineeRelationPart = nomineeRelation.toRequestBody("text/plain".toMediaTypeOrNull())
                            val occupationPart = occupation.toRequestBody("text/plain".toMediaTypeOrNull())
                            val salaryPart = salary.toRequestBody("text/plain".toMediaTypeOrNull())
                            val membersPart = members.toRequestBody("text/plain".toMediaTypeOrNull())
                            val membersAgePart = agesCsv.toRequestBody("text/plain".toMediaTypeOrNull())
                            val relationsPart = relationsCsv.toRequestBody("text/plain".toMediaTypeOrNull())
                            val vehicleNumberPart = vehicleNumber.toRequestBody("text/plain".toMediaTypeOrNull())
                            val registrationYearPart = registrationYear.toRequestBody("text/plain".toMediaTypeOrNull())
                            val expiryDatePart = expiryDate.toRequestBody("text/plain".toMediaTypeOrNull())
                            val vehicleBrandPart = vehicleBrand.toRequestBody("text/plain".toMediaTypeOrNull())
                            val fuelTypePart = fuelType.toRequestBody("text/plain".toMediaTypeOrNull())
                            val variantPart = variant.toRequestBody("text/plain".toMediaTypeOrNull())
                            val policyNicknamePart = policyNickname.toRequestBody("text/plain".toMediaTypeOrNull())
                            val registrationNumberPart = registrationNumber.toRequestBody("text/plain".toMediaTypeOrNull())
                            val insurerIdPart = insurerId.toString().toRequestBody("text/plain".toMediaTypeOrNull())
                            val planTypePart = planTypeId.toString().toRequestBody("text/plain".toMediaTypeOrNull())
                            val policyApplicationPart = policyApplicationId.toString().toRequestBody("text/plain".toMediaTypeOrNull())
                            val documentTypePart = documentType.toRequestBody("text/plain".toMediaTypeOrNull())

                            // Prepare file (if selected)
                            val fileUri = policyDocumentUri
                            val filePart = if (fileUri != null) {
                                val inputStream = context.contentResolver.openInputStream(fileUri)
                                val bytes = inputStream?.readBytes()
                                inputStream?.close()
                                bytes?.let {
                                    MultipartBody.Part.createFormData(
                                        name = "policy_document",
                                        filename = getFileNameFromUri(context as Activity, fileUri) ?: "file",
                                        body = it.toRequestBody("application/octet-stream".toMediaTypeOrNull())
                                    )
                                }
                            } else null

                            // Make the multipart API call
                            val response = RetrofitInstance.api.submitCarRenewalMultipart(
                                bearer,
                                nomineePart,
                                nomineeRelationPart,
                                occupationPart,
                                salaryPart,
                                membersPart,
                                membersAgePart,
                                relationsPart,
                                vehicleNumberPart,
                                registrationYearPart,
                                expiryDatePart,
                                vehicleBrandPart,
                                fuelTypePart,
                                variantPart,
                                policyNicknamePart,
                                registrationNumberPart,
                                insurerIdPart,
                                planTypePart,
                                policyApplicationPart,
                                documentTypePart,
                                filePart
                            )

                            withContext(Dispatchers.Main) {
                                isLoading = false
                                if (response.isSuccessful && response.body()?.status == "success") {
                                    Toast.makeText(context, "Submitted Successfully!", Toast.LENGTH_LONG).show()
                                    (context as? Activity)?.finish()
                                } else {
                                    Toast.makeText(context, "Failed: ${response.body()?.message}", Toast.LENGTH_LONG).show()
                                }
                            }
                        } catch (e: Exception) {
                            withContext(Dispatchers.Main) {
                                isLoading = false
                                Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                            }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
            ) {
                Text(if (isLoading) "Submitting..." else "Submit")
            }
        }
    }
}

@Composable
fun InsurerDropdown(
    context: Context,
    onInsurerSelected: (Int) -> Unit
) {
    var insurerList by remember { mutableStateOf(listOf<Insurer>()) }
    var selectedInsurer by remember { mutableStateOf("Select") }
    var expanded by remember { mutableStateOf(false) }

    val coroutineScope = rememberCoroutineScope()

    // Fetch API when composable is first launched
    LaunchedEffect(Unit) {
        coroutineScope.launch(Dispatchers.IO) {
            try {
                val token = TokenDataStore.getToken(context)
                val bearer = "Bearer $token"
                val response = RetrofitInstance.api.getInsurers(bearer)

                if (response.isSuccessful && response.body()?.status == "success") {
                    insurerList = response.body()?.data ?: emptyList()
                } else {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Failed to fetch insurers", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    // Dropdown UI
    Box(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Column {
            Text("Select Insurer", color = Color.Gray, fontSize = 14.sp)
            OutlinedTextField(
                value = selectedInsurer,
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded },
                readOnly = true,
                label = { Text("Insurer") },
                trailingIcon = {
                    Icon(
                        imageVector = if (expanded) Icons.Default.ArrowDropDown else Icons.Default.ArrowDropDown,
                        contentDescription = null
                    )
                }
            )

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Select") },
                    onClick = {
                        selectedInsurer = "Select"
                        expanded = false
                        onInsurerSelected(0) // Default no selection
                    }
                )

                insurerList.forEach { insurer ->
                    DropdownMenuItem(
                        text = { Text(insurer.name) },
                        onClick = {
                            selectedInsurer = insurer.name
                            expanded = false
                            onInsurerSelected(insurer.id) // Pass selected insurer ID
                        }
                    )
                }
            }
        }
    }
}


@Composable
fun Field(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    readOnly: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    Column(Modifier.fillMaxWidth()) {
        Text(label, color = Color.Gray, fontSize = 14.sp)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
            singleLine = true,
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = keyboardType),
            readOnly = readOnly
        )
        Spacer(Modifier.height(10.dp))
    }
}

private fun getFileNameFromUri(activity: Activity, uri: Uri): String? {
    var result: String? = null
    if (uri.scheme == "content") {
        val cursor = activity.contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            if (it.moveToFirst()) {
                val idx = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (idx >= 0) result = it.getString(idx)
            }
        }
    }
    if (result == null) {
        result = uri.lastPathSegment
    }
    return result
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview27() {
    InsuranceApplicationTheme {
        Greeting26("Android")
    }
}