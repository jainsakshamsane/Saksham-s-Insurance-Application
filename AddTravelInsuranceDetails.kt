package com.app.insuranceapplication.screens

import android.app.Activity
import android.app.DatePickerDialog
import android.net.Uri
import kotlinx.coroutines.launch
import android.os.Bundle
import android.widget.Toast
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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.MemberData
import com.app.insuranceapplication.Models.TravelInsuranceRequest
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.Padding100
import com.app.insuranceapplication.screens.ui.theme.Padding25
import com.app.insuranceapplication.screens.ui.theme.Textthree
import com.app.insuranceapplication.screens.ui.theme.Texttwo
import com.app.insuranceapplication.screens.ui.theme.textname
import com.app.insuranceapplication.screens.ui.theme.textname1
import com.capaceedge.utils.TokenDataStore
import com.google.accompanist.flowlayout.FlowRow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Calendar

class AddTravelInsuranceDetails : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Make the status bar white and icons dark
        window.statusBarColor = android.graphics.Color.WHITE
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Greeting16(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting16(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // -----------------------
    // NOMINEE FIELDS (Dynamic)
    // -----------------------
    var nominee by remember { mutableStateOf("") }
    var nomineeRelation by remember { mutableStateOf("") }

    // -----------------------
    // MEMBERS LIST (Dynamic)
    // -----------------------
    val members = remember { mutableStateListOf<MemberData>() }

    var memberName by remember { mutableStateOf("") }
    var memberAge by remember { mutableStateOf("") }
    var memberRelation by remember { mutableStateOf("") }
    var memberEducation by remember { mutableStateOf("") }
    var memberPassport by remember { mutableStateOf("") }
    var memberNationality by remember { mutableStateOf("") }
    var memberVisa by remember { mutableStateOf("") }
    var memberPan by remember { mutableStateOf("") }
    var memberGender by remember { mutableStateOf("") }

    // -----------------------
    // DISEASES (Dynamic)
    // -----------------------
    var diabetes by remember { mutableStateOf(false) }
    var bloodPressure by remember { mutableStateOf(false) }
    var heartDisease by remember { mutableStateOf(false) }
    var surgery by remember { mutableStateOf(false) }
    var thyroid by remember { mutableStateOf(false) }
    var asthma by remember { mutableStateOf(false) }
    var otherDisease by remember { mutableStateOf(false) }
    var noneOfThese by remember { mutableStateOf(false) }

    var whatsappUpdates by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(16.dp)
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(28.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    // Back Icon (Left)
                    Icon(
                        painter = painterResource(R.drawable.back_icon),
                        contentDescription = null,
                        modifier = Modifier
                            .size(Padding25)
                            .clickable {
                                val activity = context as? Activity
                                activity?.finish()
                            }
                    )

                    Spacer(modifier = Modifier.width(15.dp)) // spacing between icon and text

                    // Title (right after back icon)
                    Text(
                        text = "Add Travel Policy",
                        color = Color.Black,
                        fontFamily = FontFamily(Font(R.font.roboto_bold)),
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                }

                // Right Icon (remains on the far right)
                Icon(
                    painter = painterResource(R.drawable.info_ins),
                    contentDescription = "Edit",
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(24.dp)
                        .clickable {
                            // handle click
                        }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {

                Column(Modifier.padding(16.dp)) {

                    // NOMINEE -------------------------------------
                    Text("Nominee", style = textname1)
                    Spacer(Modifier.height(10.dp))

                    TextInputField(
                        hint = "Nominee Name",
                        value = nominee,
                        onValueChange = { nominee = it }
                    )

                    Spacer(Modifier.height(20.dp))

                    Text("Nominee Relation", style = textname1)
                    Spacer(Modifier.height(10.dp))

                    TextInputField(
                        hint = "Nominee Relation",
                        value = nomineeRelation,
                        onValueChange = { nomineeRelation = it }
                    )

                    Spacer(Modifier.height(25.dp))


                    // MEMBER SECTION -------------------------------------
                    Text("Add Member", style = textname1)
                    Spacer(Modifier.height(10.dp))

                    TextInputField("Full Name", memberName) { memberName = it }
                    TextInputField("Age", memberAge) { memberAge = it }
                    TextInputField("Relation", memberRelation) { memberRelation = it }
                    TextInputField("Education", memberEducation) { memberEducation = it }
                    TextInputField("Passport Number", memberPassport) { memberPassport = it }
                    TextInputField("Nationality", memberNationality) { memberNationality = it }
                    TextInputField("Visa", memberVisa) { memberVisa = it }
                    TextInputField("PAN Number", memberPan) { memberPan = it }
                    TextInputField("Gender", memberGender) { memberGender = it }

                    Spacer(Modifier.height(10.dp))

                    Button(
                        onClick = {
                            if (memberName.isNotEmpty() && memberAge.isNotEmpty()) {
                                members.add(
                                    MemberData(
                                        name = memberName,
                                        age = memberAge.toInt(),
                                        relation = memberRelation,
                                        education = memberEducation,
                                        passport_number = memberPassport,
                                        nationality = memberNationality,
                                        visa = memberVisa,
                                        pan_number = memberPan,
                                        gender = memberGender
                                    )
                                )

                                memberName = ""
                                memberAge = ""
                                memberRelation = ""
                                memberEducation = ""
                                memberPassport = ""
                                memberNationality = ""
                                memberVisa = ""
                                memberPan = ""
                                memberGender = ""

                                Toast.makeText(context, "Member Added", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, "Enter member name and age", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Add Member")
                    }

                    Spacer(Modifier.height(20.dp))


                    // DISEASES ----------------------------------
                    Text("Medical History", style = textname1)

                    DiseaseCheckbox("Diabetes") { diabetes = it }
                    DiseaseCheckbox("Blood Pressure") { bloodPressure = it }
                    DiseaseCheckbox("Heart Disease") { heartDisease = it }
                    DiseaseCheckbox("Surgery in last 5 years") { surgery = it }
                    DiseaseCheckbox("Thyroid") { thyroid = it }
                    DiseaseCheckbox("Asthma") { asthma = it }
                    DiseaseCheckbox("Any Other Disease") { otherDisease = it }
                    DiseaseCheckbox("None Of These") { noneOfThese = it }


                    Spacer(Modifier.height(30.dp))

                    // SUBMIT BUTTON -----------------------------
                    Button(
                        onClick = {
                            scope.launch {
                                try {
                                    val token = TokenDataStore.getToken(context)

                                    val request = TravelInsuranceRequest(
                                        email = "john@demo.com",
                                        name = "John Doe",
                                        phone = "9876543210",
                                        agent = 3,
                                        date_of_birth = "1998-10-20",
                                        gender = "Male",

                                        insurance_product_id = 8,
                                        submission_date = "2025-11-15",

                                        nominee = nominee,
                                        nominee_relation = nomineeRelation,

                                        members = members,

                                        diabetes = diabetes,
                                        blood_pressure = bloodPressure,
                                        heart_disease = heartDisease,
                                        surgery = surgery,
                                        thyroid = thyroid,
                                        asthma = asthma,
                                        other_disease = otherDisease,
                                        none_of_these = noneOfThese,
                                        whatsappUpdates = whatsappUpdates
                                    )

                                    val response = withContext(Dispatchers.IO) {
                                        RetrofitInstance.api.createTravelPolicy(
                                            token = "Bearer $token",
                                            request = request
                                        )
                                    }

                                    if (response.isSuccessful) {
                                        Toast.makeText(context, "Submitted Successfully", Toast.LENGTH_SHORT).show()
                                    } else {
                                        Toast.makeText(context, "Failed ${response.code()}", Toast.LENGTH_SHORT).show()
                                    }

                                } catch (e: Exception) {
                                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Submit")
                    }
                }
            }
        }
    }
}

@Composable
fun TextInputField(hint: String, value: String, onValueChange: (String) -> Unit) {
    Row(
        modifier = Modifier
            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
            .clip(RoundedCornerShape(8.dp))
            .background(Color.White)
            .fillMaxWidth()
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .padding(12.dp)
                .weight(1f),
            textStyle = TextStyle(color = Color.Black),
            decorationBox = { inner ->
                if (value.isEmpty()) Text(hint, color = Color.Gray)
                inner()
            }
        )
    }
    Spacer(Modifier.height(10.dp))
}

@Composable
fun DiseaseCheckbox(label: String, onChecked: (Boolean) -> Unit) {
    var checked by remember { mutableStateOf(false) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                checked = !checked
                onChecked(checked)
            }
            .padding(vertical = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(22.dp)
                .border(1.dp, Color.DarkGray)
                .background(if (checked) Color.Blue else Color.Transparent)
        )
        Spacer(Modifier.width(10.dp))
        Text(label, fontSize = 15.sp)
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview17() {
    InsuranceApplicationTheme {
        Greeting16("Android")
    }
}