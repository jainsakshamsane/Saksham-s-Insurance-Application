package com.app.insuranceapplication.screens

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import com.app.insuranceapplication.Models.MedicalHistory
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.material3.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import android.widget.Toast
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.HealthData
import com.app.insuranceapplication.Models.Member
import com.app.insuranceapplication.Models.MemberQuantity
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.capaceedge.utils.TokenDataStore

class AddHealthPolicyDetails : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Make the status bar white and icons dark
        window.statusBarColor = android.graphics.Color.WHITE
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Scaffold( modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        androidx.compose.material3.Surface(
                            tonalElevation = 14.dp, // elevation shadow
                            shadowElevation = 14.dp, // extra shadow
                            color = Color.White
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color.White)
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Add Policy",
                                    color = Color.Black,
                                    fontFamily = FontFamily(Font(R.font.roboto_bold)),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Greeting13(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting13(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }

    // Dynamic user input fields
    var city by remember { mutableStateOf("") }
    var countryCode by remember { mutableStateOf("+91") }
    var mobileNumber by remember { mutableStateOf("") }
    var documentType by remember { mutableStateOf("") }

    // Member list
    var members by remember { mutableStateOf(listOf(MemberQuantity("", "", "", ""))) }

    // Medical conditions
    var diabetes by remember { mutableStateOf(false) }
    var bloodPressure by remember { mutableStateOf(false) }
    var heartDisease by remember { mutableStateOf(false) }
    var surgery by remember { mutableStateOf(false) }
    var thyroid by remember { mutableStateOf(false) }
    var asthma by remember { mutableStateOf(false) }
    var otherDisease by remember { mutableStateOf(false) }
    var noneOfThese by remember { mutableStateOf(false) }

    // File picker
    var selectedFileName by remember { mutableStateOf("Upload Document") }
    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val fileName = uri.lastPathSegment?.substringAfterLast("/") ?: "Selected Document"
            selectedFileName = fileName
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(16.dp)
    ) {
        HeaderSection()

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 16.dp)
        ) {
            item {
                // Document Card
                PolicyDocumentCard(selectedFileName) {
                    filePickerLauncher.launch("*/*")
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }

            // Dynamic Input Fields
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Policy Details", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(10.dp))
                        OutlinedTextField(
                            value = city,
                            onValueChange = { city = it },
                            label = { Text("City") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(10.dp))
                        OutlinedTextField(
                            value = countryCode,
                            onValueChange = { countryCode = it },
                            label = { Text("Country Code") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(10.dp))
                        OutlinedTextField(
                            value = mobileNumber,
                            onValueChange = { mobileNumber = it },
                            label = { Text("Mobile Number") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(10.dp))
                        OutlinedTextField(
                            value = documentType,
                            onValueChange = { documentType = it },
                            label = { Text("Document Type") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }

            // Dynamic Members Section
            item {
                MemberDetailsCard(members) { updatedMembers ->
                    members = updatedMembers
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }

            // Medical History Section
            item {
                MedicalHistorySection(
                    diabetes, bloodPressure, heartDisease, surgery,
                    thyroid, asthma, otherDisease, noneOfThese
                ) { label, checked ->
                    when (label) {
                        "Diabetes" -> diabetes = checked
                        "Blood Pressure" -> bloodPressure = checked
                        "Heart Disease" -> heartDisease = checked
                        "Surgery" -> surgery = checked
                        "Thyroid" -> thyroid = checked
                        "Asthma" -> asthma = checked
                        "Other Disease" -> otherDisease = checked
                        "None of These" -> noneOfThese = checked
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }

            // Submit Button
            item {
                SubmitButton(
                    isLoading = isLoading,
                    onClick = {
                        coroutineScope.launch(Dispatchers.IO) {
                            try {
                                isLoading = true
                                val token = TokenDataStore.getToken(context)
                                val bearer = "Bearer $token"

                                val request = HealthData(
                                    username = null,
                                    gender = null,
                                    insurance_product_id = 2,
                                    plan_type_name = null,
                                    city = city,
                                    countryCode = countryCode,
                                    document_type = documentType,
                                    mobileNumber = mobileNumber,
                                    medicalHistory = MedicalHistory(
                                            PolicyApplicationDetail_id = null,
                                            diabetes = diabetes,
                                            bloodPressure = bloodPressure,
                                            heartDisease = heartDisease,
                                            surgery = surgery,
                                            thyroid = thyroid,
                                            asthma = asthma,
                                            otherDisease = otherDisease,
                                            noneOfThese = noneOfThese,
                                            whatsappUpdates = false
                                    ),
                                    memberQuantities = members.map {
                                        Member(
                                            PolicyApplicationDetail_id = null,
                                            name = it.name,
                                            age = it.age,
                                            relation = it.relation,
                                            education = it.education
                                        )
                                    }
                                )

                                val response = RetrofitInstance.api.submitHealthPolicy(bearer, request)

                                withContext(Dispatchers.Main) {
                                    isLoading = false
                                    if (response.isSuccessful && response.body()?.status == "success") {
                                        Toast.makeText(context, "Policy submitted successfully!", Toast.LENGTH_LONG).show()
                                        (context as? Activity)?.finish()
                                    } else {
                                        Toast.makeText(context, "Error: ${response.body()?.message ?: "Failed"}", Toast.LENGTH_LONG).show()
                                    }
                                }
                            } catch (e: Exception) {
                                withContext(Dispatchers.Main) {
                                    isLoading = false
                                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                                }
                            }
                        }
                    }
                )
            }
        }
    }
}


@Composable
fun HeaderSection() {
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
            text = "Add Health Policy",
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

@Composable
fun PolicyDocumentCard(selectedFileName: String, onPick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        onClick = onPick
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Policy Document", fontWeight = FontWeight.Bold, color = Color.Black)
            Text("You can delete or download this at any time", color = Color.Gray, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Color.Gray, RoundedCornerShape(12.dp))
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(painter = painterResource(R.drawable.upload), contentDescription = "Upload", tint = AppMain)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Upload Policy Document", color = AppMain, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(3.dp))
                Text("PDF Format, Max size: 20MB", color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun MemberDetailsCard(
    members: List<MemberQuantity>,
    onUpdate: (List<MemberQuantity>) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Member Details", fontSize = 18.sp, fontWeight = FontWeight.Bold)

            members.forEachIndexed { index, member ->
                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    shape = RoundedCornerShape(8.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {

                        Text("Member ${index + 1}", fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(8.dp))

                        OutlinedTextField(
                            value = member.name,
                            onValueChange = { value ->
                                val updated = members.toMutableList()
                                updated[index] = updated[index].copy(name = value)
                                onUpdate(updated)
                            },
                            label = { Text("Name") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = member.age,
                            onValueChange = { value ->
                                val updated = members.toMutableList()
                                updated[index] = updated[index].copy(age = value)
                                onUpdate(updated)
                            },
                            label = { Text("Age") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = member.relation,
                            onValueChange = { value ->
                                val updated = members.toMutableList()
                                updated[index] = updated[index].copy(relation = value)
                                onUpdate(updated)
                            },
                            label = { Text("Relation") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = member.education,
                            onValueChange = { value ->
                                val updated = members.toMutableList()
                                updated[index] = updated[index].copy(education = value)
                                onUpdate(updated)
                            },
                            label = { Text("Education") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(Modifier.height(8.dp))

                        if (members.size > 1) {
                            TextButton(
                                onClick = {
                                    val updated = members.toMutableList()
                                    updated.removeAt(index)
                                    onUpdate(updated)
                                },
                                colors = ButtonDefaults.textButtonColors(contentColor = Color.Red)
                            ) {
                                Text("Remove Member")
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    onUpdate(members + MemberQuantity("", "", "", ""))
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF64B5F6))
            ) {
                Text("+ Add Member")
            }
        }
    }
}

@Composable
fun MedicalHistorySection(
    diabetes: Boolean, bloodPressure: Boolean, heartDisease: Boolean, surgery: Boolean,
    thyroid: Boolean, asthma: Boolean, otherDisease: Boolean, noneOfThese: Boolean,
    onCheckedChange: (String, Boolean) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Medical History", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            val conditions = listOf(
                "Diabetes" to diabetes,
                "Blood Pressure" to bloodPressure,
                "Heart Disease" to heartDisease,
                "Surgery" to surgery,
                "Thyroid" to thyroid,
                "Asthma" to asthma,
                "Other Disease" to otherDisease,
                "None of These" to noneOfThese
            )
            conditions.forEach { (label, checked) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = checked, onCheckedChange = { onCheckedChange(label, it) })
                    Text(label)
                }
            }
        }
    }
}

@Composable
fun SubmitButton(isLoading: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        enabled = !isLoading,
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2)),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
    ) {
        Text(
            text = if (isLoading) "Submitting..." else "Submit",
            color = Color.White,
            fontSize = 16.sp
        )
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview14() {
    InsuranceApplicationTheme {
        Greeting13("Android")
    }
}