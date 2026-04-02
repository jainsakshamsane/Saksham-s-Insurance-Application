package com.app.insuranceapplication.screens

import android.app.Activity
import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.AddBankDetailsRequest
import com.app.insuranceapplication.Models.CustomerQuoteRequest
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.launch
import java.util.Calendar

class AddBankDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting23(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting23(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var bankName by remember { mutableStateOf("") }
    var accountNumber by remember { mutableStateOf("") }
    var ifscCode by remember { mutableStateOf("") }
    var branchName by remember { mutableStateOf("") }
    var accountType by remember { mutableStateOf("Select") }
    var isLoading by remember { mutableStateOf(false) }
    var hasExistingData by remember { mutableStateOf(false) } // 🔹 To toggle between Submit / Save

    val accountTypes = listOf("Select", "Savings", "Current", "Fixed")

    // 🚀 FETCH EXISTING BANK DETAILS ON LOAD
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            try {
                val token = TokenDataStore.getToken(context)
                val response = RetrofitInstance.api.getBankDetails("Bearer $token")

                if (response.isSuccessful && response.body() != null) {
                    val data = response.body()!!.data
                    if (!data.isNullOrEmpty()) {
                        val bank = data[0]
                        bankName = bank.bank_name
                        accountNumber = bank.account_number
                        ifscCode = bank.ifsc_code
                        branchName = bank.branch_name
                        accountType = bank.account_type
                        hasExistingData = true // 🔹 Show Save button
                    } else {
                        hasExistingData = false // 🔹 Show Submit button
                    }
                } else {
                    Toast.makeText(context, "Failed to fetch data", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(context, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
            }
        }
    }

    // -------------------- UI --------------------
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        // Header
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
        Text("Enter Bank Details", style = Heading, modifier = Modifier.padding(start = 5.dp))
        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            FormCardField(
                placeholder = "Enter Bank Name",
                value = bankName,
                onValueChange = { bankName = it }
            )

            Spacer(Modifier.height(12.dp))

            FormCardField(
                placeholder = "Enter Account Number",
                value = accountNumber,
                onValueChange = { accountNumber = it.filter { ch -> ch.isDigit() } },
                keyboardType = KeyboardType.Number
            )

            Spacer(Modifier.height(12.dp))

            FormCardField(
                placeholder = "Enter IFSC Code",
                value = ifscCode,
                onValueChange = { ifscCode = it.uppercase() }
            )

            Spacer(Modifier.height(12.dp))

            // Dropdown
            var expanded by remember { mutableStateOf(false) }

            Box(modifier = Modifier.fillMaxWidth()) {
                FormCardField(
                    placeholder = "Select Account Type",
                    value = accountType,
                    onValueChange = {},
                    readOnly = true,
                    onClick = { expanded = true }
                )

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    accountTypes.forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type) },
                            onClick = {
                                accountType = type
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            FormCardField(
                placeholder = "Enter Branch Name",
                value = branchName,
                onValueChange = { branchName = it }
            )

            Spacer(Modifier.height(24.dp))

            // -------------------- Submit Button (POST) --------------------
            if (!hasExistingData) {
                Button(
                    onClick = {
                        if (bankName.isBlank() || accountNumber.isBlank() ||
                            ifscCode.isBlank() || branchName.isBlank() || accountType == "Select"
                        ) {
                            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                            return@Button
                        }

                        coroutineScope.launch {
                            try {
                                isLoading = true
                                val token = TokenDataStore.getToken(context)
                                val request = AddBankDetailsRequest(
                                    bank_name = bankName,
                                    account_number = accountNumber,
                                    ifsc_code = ifscCode,
                                    branch_name = branchName,
                                    account_type = accountType
                                )

                                val response = RetrofitInstance.api.addBankDetails("Bearer $token", request)

                                if (response.isSuccessful && response.body() != null) {
                                    Toast.makeText(context, response.body()!!.message, Toast.LENGTH_LONG).show()
                                    (context as? Activity)?.finish()
                                } else {
                                    Toast.makeText(context, "Failed: ${response.message()}", Toast.LENGTH_LONG).show()
                                }
                            } catch (e: Exception) {
                                Toast.makeText(context, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                            } finally {
                                isLoading = false
                            }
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
            }

            // -------------------- Save Button (PATCH) --------------------
            if (hasExistingData) {
                Button(
                    onClick = {
                        if (bankName.isBlank() || accountNumber.isBlank() ||
                            ifscCode.isBlank() || branchName.isBlank() || accountType == "Select"
                        ) {
                            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                            return@Button
                        }

                        coroutineScope.launch {
                            try {
                                isLoading = true
                                val token = TokenDataStore.getToken(context)
                                val request = AddBankDetailsRequest(
                                    bank_name = bankName,
                                    account_number = accountNumber,
                                    ifsc_code = ifscCode,
                                    branch_name = branchName,
                                    account_type = accountType
                                )

                                val response = RetrofitInstance.api.editBankDetails("Bearer $token", request)

                                if (response.isSuccessful && response.body() != null) {
                                    Toast.makeText(context, response.body()!!.message, Toast.LENGTH_LONG).show()
                                    (context as? Activity)?.finish()
                                } else {
                                    Toast.makeText(context, "Failed: ${response.message()}", Toast.LENGTH_LONG).show()
                                }
                            } catch (e: Exception) {
                                Toast.makeText(context, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                            } finally {
                                isLoading = false
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AppMain),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(if (isLoading) "Saving..." else "Save", color = Color.White)
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview24() {
    InsuranceApplicationTheme {
        Greeting23("Android")
    }
}