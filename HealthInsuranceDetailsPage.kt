package com.app.insuranceapplication.screens

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.app.insuranceapplication.ApiService.ApiService
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.HealthData
import com.app.insuranceapplication.Models.HealthPolicyData
import com.app.insuranceapplication.Models.MedicalHistory
import com.app.insuranceapplication.Models.Member
import com.app.insuranceapplication.Models.MemberQuantity
import com.app.insuranceapplication.Models.PlanTypeItem
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HealthInsuranceDetailsPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val id = intent.getIntExtra("detail_id", -1)
        // Make the status bar white and icons dark
        window.statusBarColor = android.graphics.Color.WHITE
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting27(
                        name = "Android",
                        detailId = id,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Greeting27(name: String, detailId: Int, modifier: Modifier = Modifier) {

    val context = LocalContext.current
    var isLoading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var data by remember { mutableStateOf<HealthPolicyData?>(null) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            Button(
                onClick = {
                    val ctx = context
                    val intent = Intent(ctx, RenewHealthPolicyActivity::class.java)
                    intent.putExtra("detail_id", detailId)   // ✅ Pass ID
                    ctx.startActivity(intent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
            ) {
                Text("Renew Health Policy", fontSize = 14.sp, color = Color.White)
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(16.dp)
        ) {

            HeaderPart()
            Spacer(Modifier.height(20.dp))
            PlanTypeDropdown()
            Spacer(Modifier.height(20.dp))

            LaunchedEffect(detailId) {
                try {
                    val token = TokenDataStore.getToken(context)
                    val bearer = "Bearer $token"
                    val response = RetrofitInstance.api.getHealthDetail(bearer, detailId)
                    if (response.code == 200) {
                        data = response.data?.firstOrNull()
                    } else {
                        error = response.message
                    }
                } catch (e: Exception) {
                    error = e.localizedMessage
                }
                isLoading = false
            }

            when {
                isLoading -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }

                error != null -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Error: $error", color = Color.Red)
                }

                data != null -> HealthDetailCard(data!!)
            }
        }
    }
}


@Composable
fun HealthDetailCard(item: HealthPolicyData) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(5.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = Color.White
        ),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text("Name: ${item.username}", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text("Gender: ${item.gender}")
            Text("City: ${item.city}")
            Text("Mobile: ${item.countryCode} ${item.mobileNumber}")

            Spacer(Modifier.height(10.dp))

            Text("Medical History:", fontWeight = FontWeight.Bold)

            // ✅ Extract FIRST medical history object
            val mh = item.medicalHistory?.firstOrNull()

            Text("• Diabetes: ${mh?.diabetes ?: "-"}")
            Text("• Asthma: ${mh?.asthma ?: "-"}")
            Text("• Thyroid: ${mh?.thyroid ?: "-"}")
            Text("• Surgery: ${mh?.surgery ?: "-"}")
            Text("• Heart Disease: ${mh?.heartDisease ?: "-"}")
            Text("• Others: ${mh?.otherDisease ?: "-"}")
            Text("• None of These: ${mh?.noneOfThese ?: "-"}")

            Spacer(Modifier.height(10.dp))

            Text("Members", fontWeight = FontWeight.Bold)

            item.members?.forEach {
                Text("• ${it.name ?: "-"} (${it.relation ?: "-"})")
            }
        }
    }
}


@Composable
fun HeaderPart() {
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
            text = "Health Policy Detail",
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
fun PlanTypeDropdown() {

    val context = LocalContext.current
    var planList by remember { mutableStateOf<List<PlanTypeItem>>(emptyList()) }
    var selectedPlan by remember { mutableStateOf("Select") }
    var expanded by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    // 🔥 API CALL
    LaunchedEffect(Unit) {
        try {
            val token = TokenDataStore.getToken(context)
            val bearer = "Bearer $token"

            val response = RetrofitInstance.api.getPlanTypes(bearer)

            if (response.code == 200) {
                planList = response.data ?: emptyList()
            } else {
                errorMsg = response.message
            }
        } catch (e: Exception) {
            errorMsg = e.localizedMessage
        }
        isLoading = false
    }

    Column(modifier = Modifier.fillMaxWidth()) {

        Text("Plan Type", fontWeight = FontWeight.Bold, fontSize = 16.sp)

        Spacer(Modifier.height(4.dp))

        // LOADING
        if (isLoading) {
            CircularProgressIndicator()
            return@Column
        }

        // ERROR
        if (errorMsg != null) {
            Text("Error: $errorMsg", color = Color.Red)
            return@Column
        }

        // DROPDOWN CARD
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
                .background(Color.White, RoundedCornerShape(8.dp))
                .padding(15.dp)
        ) {
            Text(text = selectedPlan)
        }

        androidx.compose.material3.DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {

            // DEFAULT OPTION
            androidx.compose.material3.DropdownMenuItem(
                text = { Text("Select") },
                onClick = {
                    selectedPlan = "Select"
                    expanded = false
                }
            )

            // API OPTIONS
            planList.forEach { item ->
                androidx.compose.material3.DropdownMenuItem(
                    text = { Text(item.name) },
                    onClick = {
                        selectedPlan = item.name
                        expanded = false
                    }
                )
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview28() {
    InsuranceApplicationTheme {
        Greeting27("Android", detailId = 1)
    }
}