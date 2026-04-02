package com.app.insuranceapplication.screens

import android.app.Activity
import android.app.DatePickerDialog
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.CarRenewRequest
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding18
import com.app.insuranceapplication.screens.ui.theme.Padding25
import com.capaceedge.utils.TokenDataStore
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class CarPolicyDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Get the ID coming from previous screen
        val detailId = intent.getIntExtra("detail_id", 0)
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting32(
                        name = "Android",
                        detailId = detailId,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Greeting32(name: String, detailId: Int, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var nominee by remember { mutableStateOf("") }
    var customername by remember { mutableStateOf("")}
    var nomineeRelation by remember { mutableStateOf("") }
    var vehicleNumber by remember { mutableStateOf("") }
    var vehicleBrand by remember { mutableStateOf("") }
    var fuelType by remember { mutableStateOf("") }
    var variant by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("") }
    var registrationYear by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var rto by remember { mutableStateOf("") }
    var InsuranceProductName by remember { mutableStateOf("") }
    var whatsappUpdates by remember { mutableStateOf("") }
    var mobileNo by remember { mutableStateOf("") }

    var planTypeName by remember { mutableStateOf("") }
    var planTypeList by remember { mutableStateOf(listOf<String>()) }

    var documentsList by remember { mutableStateOf(listOf<String>()) }

    var isLoading by remember { mutableStateOf(false) }

    LaunchedEffect(detailId) {
        isLoading = true
        try {
            val token = TokenDataStore.getToken(context)

            val response = withContext(Dispatchers.IO) {
                RetrofitInstance.api.getCarDetails("Bearer $token", detailId)
            }

            if (response.isSuccessful && response.body() != null) {
                val carData = response.body()!!.data?.first()

                nominee = carData?.nominee ?: ""
                nomineeRelation = carData?.nominee_relation ?: ""
                vehicleNumber = carData?.vehicle_number ?: ""
                vehicleBrand = carData?.vehicle_brand ?: ""
                fuelType = carData?.fuel_type ?: ""
                variant = carData?.variant ?: ""
                expiryDate = carData?.expiry_date ?: ""
                customername = carData?.name ?: ""
                registrationYear = carData?.registration_year ?: ""
                city = carData?.city ?: ""
                rto = carData?.rto ?: ""
                InsuranceProductName = (carData?.InsuranceProductName ?: "").toString()
                whatsappUpdates = carData?.whatsappUpdates ?: ""
                mobileNo = carData?.mobileNo ?: ""


                planTypeName = carData?.plan_type_name ?: ""
                planTypeList = listOf(carData?.plan_type_name ?: "")

                documentsList = carData?.documents?.map {
                    it.document_type + " (" + (it.file ?: "No File") + ")"
                } ?: emptyList()
            } else {
                Toast.makeText(context, "Failed to fetch data", Toast.LENGTH_SHORT).show()
            }

        } catch (e: Exception) {
            Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
        }
        isLoading = false
    }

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
                    text = "Renew Car Details",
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
        item { Field("Vehicle Number", vehicleNumber, { vehicleNumber = it }) }
        item { Field("Vehicle Brand", vehicleBrand, { vehicleBrand = it.filter(Char::isDigit) }, keyboardType = KeyboardType.Number) }
        item {
            Column {
                Text("Plan Type", color = Color.Gray, fontSize = 14.sp)
                androidx.compose.material3.ExposedDropdownMenuBox(
                    expanded = false,
                    onExpandedChange = {}
                ) {
                    OutlinedTextField(
                        value = planTypeName,
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Plan Type") }
                    )
                }
                Spacer(Modifier.height(10.dp))
            }
        }
        item { Field("Registration Year", registrationYear, { registrationYear = it.filter(Char::isDigit) },
                keyboardType = KeyboardType.Number) }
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
        item { Field("Fuel Type", fuelType, { fuelType = it }) }
        item { Field("Variant", variant, { variant = it }) }
        item { Field("Name", customername, { customername = it }) }
        item { Field("City", city, { city = it }) }
        item { Field("RTO", rto, { rto = it }) }
        item { Field("Whatsapp Updates", whatsappUpdates, { whatsappUpdates = it }) }
        item { Field("Mobile Number", mobileNo, { mobileNo = it }) }
        item {
            Column {
                Text("Uploaded Documents", fontWeight = FontWeight.Bold, fontSize = 16.sp)

                documentsList.forEach {
                    Text(
                        text = it,
                        modifier = Modifier
                            .padding(vertical = 4.dp)
                            .clickable {
                                Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                                // Later: open using browser or download
                            },
                        color = Color.Blue,
                        fontSize = 14.sp
                    )
                }
                Spacer(Modifier.height(10.dp))
            }
        }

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
                    coroutineScope.launch {
                        isLoading = true
                        try {
                            val token = TokenDataStore.getToken(context)

                            // Create request model
                            val renewRequest = CarRenewRequest(
                                nominee = nominee,
                                nominee_relation = nomineeRelation,
                                vehicle_number = vehicleNumber,
                                vehicle_brand = vehicleBrand,
                                fuel_type = fuelType,
                                variant = variant,
                                expiry_date = expiryDate,
                                insurance_type = InsuranceProductName,
                                registration_year = registrationYear,
                                city = city,
                                rto = rto,
                                whatsappUpdates = whatsappUpdates,
                                mobileNo = mobileNo
                            )

                            // API Call
                            val response = withContext(Dispatchers.IO) {
                                RetrofitInstance.api.renewCarPolicy(
                                    token = "Bearer $token",
                                    id = detailId,
                                    carRenewRequest = renewRequest
                                )
                            }

                            if (response.isSuccessful) {
                                Toast.makeText(context, "Renewed Successfully", Toast.LENGTH_SHORT).show()
                                (context as Activity).finish()
                            } else {
                                Toast.makeText(context, "Failed to Renew", Toast.LENGTH_SHORT).show()
                            }

                        } catch (e: Exception) {
                            Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                        }
                        isLoading = false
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
fun GreetingPreview33() {
    InsuranceApplicationTheme {
        Greeting32("Android", detailId = 1)
    }
}