package com.app.insuranceapplication.screens

import android.app.Activity
import android.os.Bundle
import androidx.compose.foundation.layout.Row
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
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
import androidx.core.view.WindowCompat
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.MedicalHistoryItem
import com.app.insuranceapplication.Models.MemberItem
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RenewHealthPolicyActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val detailId = intent.getIntExtra("detail_id", -1)
        // Make the status bar white and icons dark
        window.statusBarColor = android.graphics.Color.WHITE
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Greeting28(
                    name = "Android",
                    detailId = detailId
                )
            }
        }
    }
}

@Composable
fun Greeting28(name: String, detailId: Int, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var isLoading by remember { mutableStateOf(true) }
    var isUpdating by remember { mutableStateOf(false) }

    // Editable fields
    var city by remember { mutableStateOf("") }
    var countryCode by remember { mutableStateOf("") }
    var mobileNumber by remember { mutableStateOf("") }
    var plantypeid by remember { mutableStateOf("") }
    var plantypename by remember { mutableStateOf("") }

    var medicalHistoryList by remember { mutableStateOf(listOf<MedicalHistoryItem>()) }
    var memberList by remember { mutableStateOf(listOf<MemberItem>()) }

    // FETCH DATA ONCE
    LaunchedEffect(Unit) {
        scope.launch(Dispatchers.IO) {
            val token = TokenDataStore.getToken(context)
            val response = RetrofitInstance.api.getHealthDetail("Bearer $token", detailId)

            response.data?.firstOrNull()?.let { data ->
                city = data.city.toString()
                countryCode = data.countryCode.toString()
                mobileNumber = data.mobileNumber.toString()
                plantypeid = data.plan_type_id.toString()
                plantypename = data.plan_type_name.toString()
                medicalHistoryList = data.medicalHistory ?: emptyList()
                memberList = data.members ?: emptyList()
            }

            isLoading = false
        }
    }

    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) { Text("Loading...") }
        return
    }

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .background(Color.White)
                    .fillMaxWidth()
                    .height(80.dp)        // ⭐ FIX
                    .padding(horizontal = 16.dp)
                    .padding(top = 10.dp)
                    .statusBarsPadding()  // optional but recommended
            ) {
                RenewHeader()
            }
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(16.dp)
            ) {
                Text(
                    text = "Submit",
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF007AFF))
                        .clickable {
                            // TODO: handle submit
                        }
                        .padding(vertical = 14.dp),
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .background(Color.White)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            item { Spacer(Modifier.height(10.dp)) }

            // CITY
            item {
                OutlinedTextField(
                    value = city,
                    onValueChange = { city = it },
                    label = { Text("City") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item { Spacer(Modifier.height(10.dp)) }

            // COUNTRY CODE
            item {
                OutlinedTextField(
                    value = countryCode,
                    onValueChange = { countryCode = it },
                    label = { Text("Country Code") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item { Spacer(Modifier.height(10.dp)) }

            // MOBILE NUMBER
            item {
                OutlinedTextField(
                    value = mobileNumber,
                    onValueChange = { mobileNumber = it.filter(Char::isDigit) },
                    label = { Text("Mobile Number") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
            }

            item { Spacer(Modifier.height(10.dp)) }

            // PLAN TYPE NAME
            item {
                OutlinedTextField(
                    value = plantypename,
                    onValueChange = { plantypename = it },
                    label = { Text("Plan Type") },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = false
                )
            }

            item { Spacer(Modifier.height(10.dp)) }

            // PLAN TYPE ID
            item {
                OutlinedTextField(
                    value = plantypeid,
                    onValueChange = { plantypeid = it },
                    label = { Text("Plan Type ID") },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = false
                )
            }

            item { Spacer(Modifier.height(20.dp)) }

            // ---------------- Members -------------------

            item { Text("Members", fontSize = 18.sp, fontWeight = FontWeight.Bold) }

            items(memberList.size) { index ->
                val item = memberList[index]

                Column(Modifier.padding(vertical = 10.dp)) {

                    OutlinedTextField(
                        value = item.name ?: "",
                        onValueChange = { newValue ->
                            memberList = memberList.toMutableList().also {
                                it[index] = item.copy(name = newValue)
                            }
                        },
                        label = { Text("Name") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = item.age ?: "",
                        onValueChange = { newValue ->
                            memberList = memberList.toMutableList().also {
                                it[index] = item.copy(age = newValue.filter(Char::isDigit))
                            }
                        },
                        label = { Text("Age") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = item.relation ?: "",
                        onValueChange = { newValue ->
                            memberList = memberList.toMutableList().also {
                                it[index] = item.copy(relation = newValue)
                            }
                        },
                        label = { Text("Relation") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = item.gender ?: "",
                        onValueChange = { newValue ->
                            memberList = memberList.toMutableList().also {
                                it[index] = item.copy(gender = newValue)
                            }
                        },
                        label = { Text("Gender") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = item.passport_number ?: "",
                        onValueChange = { newValue ->
                            memberList = memberList.toMutableList().also {
                                it[index] = item.copy(passport_number = newValue)
                            }
                        },
                        label = { Text("Passport Number") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = item.nationality ?: "",
                        onValueChange = { newValue ->
                            memberList = memberList.toMutableList().also {
                                it[index] = item.copy(nationality = newValue)
                            }
                        },
                        label = { Text("Nationality") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = item.visa ?: "",
                        onValueChange = { newValue ->
                            memberList = memberList.toMutableList().also {
                                it[index] = item.copy(visa = newValue)
                            }
                        },
                        label = { Text("Visa") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = item.education ?: "",
                        onValueChange = { newValue ->
                            memberList = memberList.toMutableList().also {
                                it[index] = item.copy(education = newValue)
                            }
                        },
                        label = { Text("Education") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            item { Spacer(Modifier.height(20.dp)) }

            // ---------------- Medical History -------------------

            item { Text("Medical History", fontSize = 18.sp, fontWeight = FontWeight.Bold) }

            items(medicalHistoryList.size) { index ->
                val item = medicalHistoryList[index]

                CheckboxRow("Diabetes", item.diabetes == true) { checked ->
                    medicalHistoryList = medicalHistoryList.toMutableList().also {
                        it[index] = item.copy(diabetes = checked)
                    }
                }

                CheckboxRow("Blood Pressure", item.bloodPressure == true) { checked ->
                    medicalHistoryList = medicalHistoryList.toMutableList().also {
                        it[index] = item.copy(bloodPressure = checked)
                    }
                }

                CheckboxRow("Heart Disease", item.heartDisease == true) { checked ->
                    medicalHistoryList = medicalHistoryList.toMutableList().also {
                        it[index] = item.copy(heartDisease = checked)
                    }
                }

                CheckboxRow("Surgery", item.surgery == true) { checked ->
                    medicalHistoryList = medicalHistoryList.toMutableList().also {
                        it[index] = item.copy(surgery = checked)
                    }
                }

                CheckboxRow("Thyroid", item.thyroid == true) { checked ->
                    medicalHistoryList = medicalHistoryList.toMutableList().also {
                        it[index] = item.copy(thyroid = checked)
                    }
                }

                CheckboxRow("Asthma", item.asthma == true) { checked ->
                    medicalHistoryList = medicalHistoryList.toMutableList().also {
                        it[index] = item.copy(asthma = checked)
                    }
                }

                CheckboxRow("Other Disease", item.otherDisease == true) { checked ->
                    medicalHistoryList = medicalHistoryList.toMutableList().also {
                        it[index] = item.copy(otherDisease = checked)
                    }
                }

                CheckboxRow("WhatsApp Updates", item.whatsappUpdates == true) { checked ->
                    medicalHistoryList = medicalHistoryList.toMutableList().also {
                        it[index] = item.copy(whatsappUpdates = checked)
                    }
                }

                CheckboxRow("None of these", item.noneOfThese == true) { checked ->
                    medicalHistoryList = medicalHistoryList.toMutableList().also {
                        it[index] = item.copy(noneOfThese = checked)
                    }
                }
            }

            item { Spacer(Modifier.height(60.dp)) } // spacing above bottom bar
        }
    }
}

@Composable
fun CheckboxRow(
    title: String,
    checked: Boolean,
    onChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onChange(!checked) }
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onChange
        )
        Text(title)
    }
}

@Composable
fun RenewHeader() {
    val context = LocalContext.current
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(R.drawable.back_icon),
            contentDescription = null,
            modifier = Modifier
                .size(24.dp)
                .clickable { (context as? Activity)?.finish() }
        )
        Spacer(modifier = Modifier.width(15.dp))
        Text(
            text = "Renew Health Policy",
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp
        )
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            painter = painterResource(R.drawable.info_ins),
            contentDescription = "Info",
            modifier = Modifier.size(24.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview29() {
    InsuranceApplicationTheme {
        Greeting28("Android", detailId = 1)
    }
}