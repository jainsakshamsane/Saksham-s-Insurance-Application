package com.app.insuranceapplication.screens

import android.app.Activity
import android.content.Context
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
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.PolicyTypeData
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.*
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

class AddInsuranceProduct : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        window.statusBarColor = android.graphics.Color.WHITE
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true

        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AddInsuranceProductScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AddInsuranceProductScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    // ---------------- States ----------------
    var productName by remember { mutableStateOf("") }
    var features by remember { mutableStateOf("") }
    var terms by remember { mutableStateOf("") }
    var premium by remember { mutableStateOf("") }
    var cover by remember { mutableStateOf("") }

    var selectedProductTypeName by remember { mutableStateOf("Select product type") }
    var selectedProductTypeId by remember { mutableStateOf<Int?>(null) }

    var policyTypeList by remember { mutableStateOf<List<PolicyTypeData>>(emptyList()) }
    var expanded by remember { mutableStateOf(false) }

    var selectedUri by remember { mutableStateOf<Uri?>(null) }
    var selectedFileName by remember { mutableStateOf("Select") }

    var message by remember { mutableStateOf("") }
    var messageColor by remember { mutableStateOf(Color.Red) }
    var isLoading by remember { mutableStateOf(false) }

    // 🔹 Error state per field
    var productNameError by remember { mutableStateOf<String?>(null) }
    var featuresError by remember { mutableStateOf<String?>(null) }
    var premiumError by remember { mutableStateOf<String?>(null) }
    var coverError by remember { mutableStateOf<String?>(null) }
    var logoError by remember { mutableStateOf<String?>(null) }
    var productTypeError by remember { mutableStateOf<String?>(null) }

    // ---------------- File Picker ----------------
    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            selectedUri = it
            selectedFileName = uri.lastPathSegment?.substringAfterLast("/") ?: "Selected Document"
            logoError = null
        }
    }

    // ---------------- Fetch Policy Types ----------------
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

    // ---------------- UI ----------------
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
                text = "Add Insurance Product",
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
        }

        Spacer(Modifier.height(20.dp))

        // Scrollable Form
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {

            // Product Logo
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        if (logoError != null) Color.Red else Color.Gray,
                        RoundedCornerShape(8.dp)
                    )
                    .clickable { filePickerLauncher.launch("image/*") },
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Upload Product Logo *", fontWeight = FontWeight.Bold, color = Color.Black)
                    Spacer(Modifier.height(10.dp))
                    Text(text = selectedFileName, color = Color.Gray)
                    if (logoError != null) Text(logoError!!, color = Color.Red, fontSize = 12.sp)
                }
            }

            Spacer(Modifier.height(16.dp))

            // Product Name
            OutlinedTextField(
                value = productName,
                onValueChange = {
                    productName = it
                    if (it.isNotBlank()) productNameError = null
                },
                label = { Text("Product Name *") },
                modifier = Modifier
                    .fillMaxWidth()
            )
            if (productNameError != null) Text(productNameError!!, color = Color.Red, fontSize = 12.sp)

            Spacer(Modifier.height(8.dp))

            // Features
            OutlinedTextField(
                value = features,
                onValueChange = {
                    features = it
                    if (it.isNotBlank()) featuresError = null
                },
                label = { Text("Features *") },
                modifier = Modifier
                    .fillMaxWidth()
            )
            if (featuresError != null) Text(featuresError!!, color = Color.Red, fontSize = 12.sp)

            Spacer(Modifier.height(8.dp))

            // Terms
            OutlinedTextField(
                value = terms,
                onValueChange = { terms = it },
                label = { Text("Terms") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            // Product Type Dropdown
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, if (productTypeError != null) Color.Red else Color.Gray, RoundedCornerShape(8.dp))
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
            if (productTypeError != null) Text(productTypeError!!, color = Color.Red, fontSize = 12.sp)

            Spacer(Modifier.height(8.dp))

            // Premium
            OutlinedTextField(
                value = premium,
                onValueChange = {
                    premium = it
                    if (it.isNotBlank()) premiumError = null
                },
                label = { Text("Premium Amount *") },
                modifier = Modifier
                    .fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            if (premiumError != null) Text(premiumError!!, color = Color.Red, fontSize = 12.sp)

            Spacer(Modifier.height(8.dp))

            // Cover
            OutlinedTextField(
                value = cover,
                onValueChange = {
                    cover = it
                    if (it.isNotBlank()) coverError = null
                },
                label = { Text("Cover Amount *") },
                modifier = Modifier
                    .fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            if (coverError != null) Text(coverError!!, color = Color.Red, fontSize = 12.sp)
        }

        // Submit Button
        Button(
            onClick = {
                // Validation
                var hasError = false
                if (productName.isBlank()) {
                    productNameError = "Please enter product name"; hasError = true
                }
                if (features.isBlank()) {
                    featuresError = "Please enter features"; hasError = true
                }
                if (premium.isBlank()) {
                    premiumError = "Please enter premium amount"; hasError = true
                }
                if (cover.isBlank()) {
                    coverError = "Please enter cover amount"; hasError = true
                }
                if (selectedUri == null) {
                    logoError = "Please upload product logo"; hasError = true
                }
                if (selectedProductTypeId == null) {
                    productTypeError = "Please select product type"; hasError = true
                }

                if (hasError) return@Button

                coroutineScope.launch {
                    isLoading = true
                    message = ""
                    try {
                        val mt = "text/plain".toMediaTypeOrNull()
                        val nameBody = productName.toRequestBody(mt)
                        val productTypeBody = selectedProductTypeId!!.toString().toRequestBody(mt)
                        val featuresBody = features.toRequestBody(mt)
                        val termsBody = terms.toRequestBody(mt)
                        val premiumBody = premium.toRequestBody(mt)
                        val coverBody = cover.toRequestBody(mt)

                        val file = uriToFile(selectedUri!!, context)
                        val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
                        val logoPart = MultipartBody.Part.createFormData("logo", file.name, requestFile)

                        val response = RetrofitInstance.api.addInsuranceProduct(
                            nameBody, productTypeBody, featuresBody, termsBody, premiumBody, coverBody, logoPart
                        )

                        if (response.isSuccessful) {
                            messageColor = Color(0xFF008000)
                            message = response.body()?.message ?: "Product added successfully"
                            delay(1500)
                            (context as? Activity)?.apply {
                                startActivity(Intent(context, InsuranceProductActivity::class.java)) // Replace with your target screen
                                finish()
                            }
                        } else {
                            messageColor = Color.Red
                            message = "POST error: ${response.code()} - ${response.errorBody()?.string()}"
                        }
                    } catch (e: Exception) {
                        messageColor = Color.Red
                        message = "Exception: ${e.localizedMessage}"
                    } finally {
                        isLoading = false
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppMain),
            enabled = !isLoading
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                Spacer(Modifier.width(8.dp))
                Text("Submitting...")
            } else {
                Text("Submit Product")
            }
        }

        if (message.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            Text(message, color = messageColor, modifier = Modifier.padding(top = 8.dp))
        }
    }
}

// Convert Uri to File
fun uriToFile(uri: Uri, context: Context): File {
    val contentResolver = context.contentResolver
    val file = File(context.cacheDir, "temp_file_${System.currentTimeMillis()}.tmp")
    val inputStream: InputStream? = contentResolver.openInputStream(uri)
    val outputStream = FileOutputStream(file)
    inputStream?.use { input -> outputStream.use { output -> input.copyTo(output) } }
    return file
}

@Preview(showBackground = true)
@Composable
fun AddInsuranceProductPreview() {
    InsuranceApplicationTheme {
        AddInsuranceProductScreen()
    }
}
