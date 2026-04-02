package com.app.insuranceapplication.screens

import android.app.Activity
import android.content.Intent
import android.net.http.HttpException
import androidx.compose.material3.*
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.app.insuranceapplication.R
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresExtension
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.core.view.WindowCompat
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.ClaimRequest
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding10
import com.app.insuranceapplication.screens.ui.theme.Padding20
import com.app.insuranceapplication.screens.ui.theme.Padding5
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException

class FileClaimActivity : ComponentActivity() {
    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Make the status bar white and icons dark
        window.statusBarColor = android.graphics.Color.WHITE
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting21(
                        modifier = Modifier.padding(innerPadding) // ✅ consume scaffold padding
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
@Composable
fun Greeting21(modifier: Modifier = Modifier) {
    var policyApplicationid by remember { mutableStateOf("") }
    var claimstatus by remember { mutableStateOf("") }
    var claimamount by remember { mutableStateOf("") }
    var settlementdate by remember { mutableStateOf("") }

    // Claim type related states
    var claimTypes by remember { mutableStateOf<List<com.app.insuranceapplication.Models.ClaimTypeData>>(emptyList()) }
    var selectedClaimType by remember { mutableStateOf("Select Claim Type") }
    var selectedClaimTypeId by remember { mutableStateOf<Int?>(null) }

    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

    // ✅ Fetch claim types when composable starts
    LaunchedEffect(Unit) {
        coroutineScope.launch(Dispatchers.IO) {
            try {
                val token = TokenDataStore.getToken(context)
                val response = RetrofitInstance.api.getClaimTypes("Bearer $token")
                if (response.isSuccessful && response.body()?.status == "success") {
                    claimTypes = response.body()?.data ?: emptyList()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Failed to load claim types", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        painter = painterResource(R.drawable.leftarrow),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(start = Padding5)
                            .size(Padding20)
                            .clickable {
                                val activity = context as? Activity
                                activity?.finish()
                            }
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(R.drawable.call_message),
                            contentDescription = null,
                            modifier = Modifier.size(35.dp)
                        )
                    }
                }
            }

            // Heading
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp)
                ) {
                    Text(
                        text = "File a Claim",
                        color = Color.Black,
                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                        fontSize = 30.sp,
                        modifier = Modifier.padding(horizontal = 15.dp)
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    Text(
                        text = "Enter details to process your claim request",
                        color = Color.LightGray,
                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                        fontSize = 14.sp,
                        modifier = Modifier.padding(horizontal = 15.dp)
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            // Form Fields
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Policy Application ID
                    OutlinedTextField(
                        value = policyApplicationid,
                        onValueChange = { policyApplicationid = it },
                        label = { Text("Policy Application ID") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = ButtonColor,
                            unfocusedIndicatorColor = Color.Gray,
                            focusedLabelColor = ButtonColor,
                            cursorColor = ButtonColor,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        )
                    )

                    var expanded by remember { mutableStateOf(false) }

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        OutlinedTextField(
                            value = selectedClaimType,
                            onValueChange = {},
                            label = { Text("Claim Type") },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth(),
                            readOnly = true,
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                            colors = TextFieldDefaults.colors(
                                focusedIndicatorColor = ButtonColor,
                                unfocusedIndicatorColor = Color.Gray,
                                focusedLabelColor = ButtonColor,
                                cursorColor = ButtonColor,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White
                            )
                        )

                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Select Claim Type") },
                                onClick = {
                                    selectedClaimType = "Select Claim Type"
                                    selectedClaimTypeId = null
                                    expanded = false
                                }
                            )
                            claimTypes.forEach { item ->
                                DropdownMenuItem(
                                    text = { Text(item.name) },
                                    onClick = {
                                        selectedClaimType = item.name
                                        selectedClaimTypeId = item.id
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }


                    // Claim Status
                    OutlinedTextField(
                        value = claimstatus,
                        onValueChange = { claimstatus = it },
                        label = { Text("Claim Status") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = ButtonColor,
                            unfocusedIndicatorColor = Color.Gray,
                            focusedLabelColor = ButtonColor,
                            cursorColor = ButtonColor,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        )
                    )

                    // Claim Amount
                    OutlinedTextField(
                        value = claimamount,
                        onValueChange = { claimamount = it },
                        label = { Text("Claim Amount") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = ButtonColor,
                            unfocusedIndicatorColor = Color.Gray,
                            focusedLabelColor = ButtonColor,
                            cursorColor = ButtonColor,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        )
                    )

                    // ✅ Settlement Date (Date Picker)
                    val datePickerDialog = remember {
                        val calendar = java.util.Calendar.getInstance()
                        android.app.DatePickerDialog(
                            context,
                            { _, year, month, dayOfMonth ->
                                settlementdate = String.format("%04d-%02d-%02d", year, month + 1, dayOfMonth)
                            },
                            calendar.get(java.util.Calendar.YEAR),
                            calendar.get(java.util.Calendar.MONTH),
                            calendar.get(java.util.Calendar.DAY_OF_MONTH)
                        )
                    }

                    Box {
                        OutlinedTextField(
                            value = settlementdate,
                            onValueChange = {},
                            label = { Text("Settlement Date (YYYY-MM-DD)") },
                            modifier = Modifier.fillMaxWidth(),
                            readOnly = true,
                            trailingIcon = {
                                Icon(
                                    painter = painterResource(id = R.drawable.calendar_date),
                                    contentDescription = "Pick Date",
                                    tint = Color.Gray
                                )
                            },
                            colors = TextFieldDefaults.colors(
                                focusedIndicatorColor = ButtonColor,
                                unfocusedIndicatorColor = Color.Gray,
                                focusedLabelColor = ButtonColor,
                                cursorColor = ButtonColor,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White
                            )
                        )

                        // Transparent clickable overlay
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .clickable { datePickerDialog.show() }
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Submit Claim Button
                    Button(
                        onClick = {
                            if (policyApplicationid.isBlank() || selectedClaimTypeId == null ||
                                claimstatus.isBlank() || claimamount.isBlank() || settlementdate.isBlank()
                            ) {
                                Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                            } else {
                                coroutineScope.launch(Dispatchers.IO) {
                                    try {
                                        val token = TokenDataStore.getToken(context)
                                        val request = ClaimRequest(
                                            policy_application_id = policyApplicationid.toInt(),
                                            claim_type = selectedClaimTypeId!!,
                                            claim_status = claimstatus,
                                            claim_amount = claimamount.toInt(),
                                            settlement_date = settlementdate
                                        )
                                        val response = RetrofitInstance.api.submitClaim("Bearer $token", request)
                                        withContext(Dispatchers.Main) {
                                            if (response.isSuccessful && response.body()?.status == "success") {
                                                Toast.makeText(
                                                    context,
                                                    "Claim filed successfully!",
                                                    Toast.LENGTH_LONG
                                                ).show()
                                            } else {
                                                Toast.makeText(
                                                    context,
                                                    "Error: ${response.body()?.message ?: "Unknown error"}",
                                                    Toast.LENGTH_LONG
                                                ).show()
                                            }
                                        }
                                    } catch (e: Exception) {
                                        withContext(Dispatchers.Main) {
                                            Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                                        }
                                    }
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ButtonColor)
                    ) {
                        Text("Submit Claim", color = Color.White, fontSize = 16.sp)
                    }

                    val context = LocalContext.current

                    OutlinedButton(
                        onClick = {
                            val intent = Intent(context, SeeClaimsActivity::class.java)
                            context.startActivity(intent)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, ButtonColor),
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White)
                    ) {
                        Text("See your Claims", color = ButtonColor, fontSize = 16.sp)
                    }
                }
            }
        }
    }
}



@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
@Preview(showBackground = true)
@Composable
fun GreetingPreview22() {
    InsuranceApplicationTheme {
        Greeting21()
    }
}